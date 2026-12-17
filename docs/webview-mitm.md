# Решение для MITM-перехвата WebView

Зафиксировано 2026-12-16 как проектное исследование.

Статус: **решение спроектировано, но не реализовано и не проверено на
стенде/проводе.** Ниже зафиксированы контракты официальных API Android и
выбранная схема. До реализации и замеров по плану проверки в конце файла
считать это не работающим механизмом YLight, а принятым направлением
решения. Документ не описывает текущее поведение YLight и не описывает
поведение референса SmartTube: так оно там не делается.

## Задача

В своём приложении полностью перехватить запросы WebView внутри процесса,
ничего не пропустить и самому (своим стеком) выполнить и проверить их —
то есть прогнать весь WebView-трафик через собственный OkHttp и сделать
MITM на этом уровне.

## Исходный факт: у WebView свой сетевой стек

Android WebView — это Chromium (System WebView) в отдельном процессе с
собственным сетевым стеком на C++. Он не использует OkHttp и
HttpURLConnection приложения и игнорирует их настройки: интерсепторы,
`CookieJar`, `Dns`, `sslSocketFactory`, certificate pinning,
tricks-транспорт. По умолчанию Chromium берёт только системные
proxy-настройки. Поэтому «поставить OkHttp-клиент рядом с WebView»
ничего не перехватывает: трафик WebView идёт мимо OkHttp.

## Почему `shouldInterceptRequest` задачу не закрывает

`WebViewClient.shouldInterceptRequest(WebView, WebResourceRequest)` —
официальный колбэк уровня подмены ответа: вернули `null` — Chromium
грузит сам (OkHttp не участвует), вернули `WebResourceResponse` —
Chromium использует ваши статус/заголовки/`InputStream` и в сеть сам не
ходит. Это не «подправить запрос и отпустить», а «забрать и ответить
самому». Для GET http(s) (основной документ, subresource, GET
fetch/XHR) так можно переиздать запрос своим OkHttp. Но полностью
задачу это не решает:

- **Нет тела запроса.** В `WebResourceRequest` только `getUrl`,
  `getMethod`, `getRequestHeaders`, `isForMainFrame`, `hasGesture`,
  `isRedirect`. Тела POST/PUT/PATCH (form POST, `fetch`/XHR с
  JSON/protobuf) на этом уровне недоступны в принципе — переиграть
  такой запрос в OkHttp невозможно.
- **Куки по умолчанию не приходят** в `getRequestHeaders()`: куками
  ведает отдельный Chromium CookieManager (в новых AndroidX/WebView
  есть opt-in, не везде). Придётся вручную синхронизировать
  CookieManager ↔ OkHttp CookieJar.
- **Заголовки неполные**: колбэк вызывается до того, как сетевой стек
  добавит служебные заголовки (`Sec-Fetch-*` и т.п.), — переиздание
  через OkHttp даёт другой отпечаток запроса.
- **Редиректы**: колбэк зовётся только для начального URL, не для
  цепочки последующих.
- **Service Worker**: запросы, которые SW обработал сам
  (`respondWith`), мимо `WebViewClient` не идут. Есть отдельный
  `ServiceWorkerController.setServiceWorkerClient(...)`, но с тем же
  контрактом без тела.
- **Не перехватывается**: `javascript:`, `blob:`,
  `file:///android_asset/`, WebSocket. fetch/XHR попадают в колбэк, но
  POST — без тела.
- **Хрупкость ответа**: mime/encoding, прозрачный gzip у OkHttp
  (легко дубль), `Range`/`206` для медиа, chunked, стриминг и закрытие
  `ResponseBody` upstream-ответа при недочитанном потоке Chromium
  ложатся на вызывающего.

Вывод: `shouldInterceptRequest` + OkHttp годится для подмены GET-ресурсов
или своего транспорта для GET, но не как универсальный MITM.

## Выбранная схема: `ProxyController` + loopback MITM-прокси + OkHttp upstream

```
WebView ──TLS-нога 1 (loopback)──▶ локальный MITM-прокси в приложении ──plaintext──▶ OkHttp upstream ──TLS-нога 2──▶ origin
         leaf на хост назначения,          ключи/CA: приложение              │                              │
         подписан своим MITM-CA            видит и правит                     └── проверяет НАСТОЯЩИЙ серт origin
```

Chromium при явном прокси не ходит в origin напрямую: HTTP идёт ему
абсолютным URI, HTTPS — через `CONNECT host:443`. Прокси в приложении
терминирует TLS от Chromium, видит plaintext целиком и собирает запрос
заново в свой OkHttp-клиент. Назад ответ (после правок) пишется тому же
Chromium. Для WebSocket прокси видит upgrade и при MITM-режиме — фреймы.

### 1. Перенаправление WebView в локальный прокси

AndroidX WebKit, проверка фичи в рантайме обязательна:

```java
if (WebViewFeature.isFeatureSupported(WebViewFeature.PROXY_OVERRIDE)) {
    ProxyConfig cfg = new ProxyConfig.Builder()
        .addProxyRule("127.0.0.1:8899")   // без addDirect(): иначе утечка мимо при недоступности прокси
        .build();
    ProxyController.getInstance().setProxyOverride(cfg, executor,
        () -> webView.loadUrl(url));        // грузить только после listener
}
```

Правила, без которых схема теряет смысл:

- Вызывать в `Application.onCreate`, до создания любого WebView и
  первой загрузки; страницы грузить только после listener-колбэка.
  Иначе гонка и переиспользование уже открытых прямых соединений
  Chromium.
- Настройка действует на **все** WebView процесса и отменяет системный
  прокси. Если WebView может жить в отдельном процессе, override
  ставится в каждом процессе до загрузки.
- Только loopback-прокси, **без `addDirect()`, без bypass-правил** для
  перехватываемых хостов (fail-closed, см. ниже).
- Если `PROXY_OVERRIDE` не поддерживается установленным WebView —
  fail-closed: WebView в прямом режиме не грузить. Деградация в
  `shouldInterceptRequest` допустима только как явно помеченный
  режим «не всё покрытие», а не молча.
- Доступность фичи определяется не версией Android как таковой, а
  версией установленного WebView-провайдера (плюс комбинация с
  версией ОС, что и проверяет `isFeatureSupported`): `PROXY_OVERRIDE`
  поддерживается начиная с WebView 74 (2019), в приложении нужна
  библиотека `androidx.webkit` не старше 1.1.0. На практике: Android
  7+ получает обновляемый WebView отдельным APK (Android System
  WebView / Chrome) и обычно проходит проверку; Android 5–6 с
  замороженным ROM-WebView старых версий — нет, как и ТВ-боксы с
  неп обновляемым WebView < 74 даже на свежем Android. Версию ОС
  вместо проверки фичи не использовать.
- `HTTP_PROXY` как переменная окружения и Java-свойства
  `http.proxyHost`/`https.proxyHost` WebView не перенаправляют.
  Env-переменные Android/OkHttp вообще не читают; системные свойства
  читает только Java-сетевой стек с дефолтным `ProxySelector`
  (HttpURLConnection, OkHttp без явного `.proxy()`) — legacy-приём
  эпохи старых WebView, на современном Chromium не работает как
  документированный путь: Chromium читает системный прокси Android
  (ConnectivityManager) либо настройку `ProxyController`. Глобальная
  системная настройка `http_proxy` действует на всё устройство и
  приложением для себя одного надёжно не задаётся — для
  внутрипроцессного MITM не годится.
- Хост/порт прокси не должны быть внешне настраиваемы (интенты,
  deeplink, настройки от третьих лиц): иначе любой, кто их задаст,
  уведёт трафик WebView на свой прокси.

### 2. Локальный прокси

Отдельный loopback-сервер в приложении (сам OkHttp сервером быть не
умеет; нужен свой `ServerSocket`-прокси):

- Бинд только `127.0.0.1`, случайный эфемерный порт на процесс.
  Остаточная локальная угроза: loopback на устройстве общий, другой
  app может достучаться до порта (open relay). К TLS это отношения не
  имеет, но порт не публиковать и не светить.
- HTTP: абсолютный URI, метод, заголовки и тело целиком
  (`Content-Length` и chunked) — включая POST.
- HTTPS: `CONNECT host:port`, далее либо слепой tunnel (байты как
  есть, контент не виден), либо MITM-termination (см. п.3). Для задачи
  «самому проверить» нужен именно terminating-режим.
- TLS к Chromium допустимо предлагать только с ALPN `http/1.1` —
  Chromium внутри tunnel говорит HTTP/1.1, парсер проще и полнее.
- Конкурентные `CONNECT`, keep-alive к Chromium, медиа-`Range` и
  загрузки проходят тем же путём.
- Редиректы логировать на каждом хопе; автоматический follow на
  upstream делать только осознанно на слое прокси
  (method-rewriting 301/302/303 vs сохранение тела у 307/308), а не
  терять цепочку внутри OkHttp.
- Куки: у Chromium свой CookieManager. На слое прокси после
  termination заголовок `Cookie` виден как есть. Инвариант реализации:
  ровно один источник заголовка `Cookie` upstream (либо прозрачно от
  Chromium, либо от OkHttp `CookieJar` приложения) — не оба сразу,
  иначе дубли и рассогласование сессии. Выбор фиксируется в коде
  прокси, а не «как получится».

### 3. TLS, CA и доверие: две ноги, два разных доверия

Ключевой момент схемы: нога 1 (WebView ↔ локальный прокси) и нога 2
(прокси/OkHttp ↔ origin) валидируются **разными** trust-настройками.

- WebView должен принять leaf-сертификат локального прокси на хост
 назначения. Для этого MITM-CA добавляется в trust приложения через
  `network_security_config`, например:

```xml
<network-security-config>
    <base-config>
        <trust-anchors>
            <certificates src="system"/>
            <certificates src="@raw/my_mitm_ca"/>
        </trust-anchors>
    </base-config>
</network-security-config>
```

  Leaf-сертификаты на хосты выпускать короткоживущие (порядка
  суток/дней, с запасом ниже лимитов Chromium на срок жизни),
  кэшировать per-host. Подпись leaf — приватным ключом CA, который
  живёт только в локальном прокси.
- OkHttp upstream при этом **не должен** доверять собственному
  MITM-CA. По умолчанию это не гарантировано: платформенный
  TrustManager в ряде конфигураций/прошивок honour-ит
  `network_security_config`, то есть CA из NSC может начать доверяться
  и OkHttp. Разделение надо сконструировать явно — следующим пунктом.

Приватный ключ CA вшит в приложение на этапе сборки, значит, извлекаем
из APK. Это приемлемо **только** при соблюдении обоих условий: (а)
единственная нога, верящая этому CA, — loopback внутри устройства;
(б) OkHttp-нога CA не принимает (п.4), а прямого пути WebView в сеть
нет (fail-closed). Тогда сетевой атакующий между устройством и origin
видит только ногу 2, и извлечённый ключ ему бесполезен: поддельный
leaf OkHttp отклонит. Если же хоть один запрос WebView уйдёт напрямую
мимо прокси, тот же ключ становится готовым MITM против прямого
подключения. Наивное добавление «своего CA в NSC для всех» без п.4 и
без fail-closed — дыра, а не решение.

Альтернатива через `onReceivedSslError(...).proceed()` только для
leaf своего issuer не выбрана: часть cert-ошибок в Chromium —
non-recoverable и handler туда не зовётся, поведение зависит от
версии WebView. Штатный путь разделения — NSC для WebView + явный
запрет в OkHttp (п.4).

### 4. Upstream OkHttp никогда не принимает цепочку своего MITM-CA

В билдер именно того OkHttp-клиента, который ходит upstream из прокси,
ставится обёртка над обычным trust manager: она отклоняет любую
цепочку, **выданную** известным публичным ключом собственного MITM-CA,
ещё до решения платформенного делегата. Публичный ключ берётся из того
же CA-сертификата, что лежит в `@raw` для NSC (публичная часть не
секретна).

Тонкость: проверять надо подпись, а не ключ leaf. Поддельный leaf
подписан приватным ключом CA, но его собственный публичный ключ —
другой, и корневой сертификат в предъявленной цепочке может
отсутствовать. Проверка «SPKI сертификата == SPKI CA» такое пропустит.
Правильная проверка — верифицировать подпись каждого сертификата
цепочки публичным ключом CA:

```java
X509TrustManager guarding = new X509TrustManager() {
    @Override
    public void checkServerTrusted(X509Certificate[] chain, String authType)
            throws CertificateException {
        for (X509Certificate cert : chain) {
            if (isIssuedByMitmCa(cert)) {
                throw new CertificateException("upstream cert issued by own MITM CA");
            }
        }
        delegate.checkServerTrusted(chain, authType); // обычная платформенная проверка + hostname verify дальше в OkHttp
    }

    private boolean isIssuedByMitmCa(X509Certificate cert) {
        try {
            Signature sig = Signature.getInstance(cert.getSigAlgName());
            sig.initVerify(mitmCaCert.getPublicKey());
            sig.update(cert.getTBSCertificate());
            return sig.verify(cert.getSignature());
        } catch (Exception e) {
            return false;
        }
    }
};
```

Свойства решения:

- Ложных срабатываний нет: публичный сертификат origin никогда не
  подписан вашим ключом, дальше работает штатная валидация.
- Работает независимо от того, honour-ит ли платформенный TM
  `network_security_config` на данной прошивке, и при предъявленной
  цепочке из одного только leaf.
- При желании добавляется вторым слоем явный system-only delegate
  (defense in depth), но уже не обязателен.
- Инвариант проверяем: «OkHttp приложения никогда не принимает цепочку,
  выданную собственным MITM-CA» — тест на leaf-only цепочку это доказывает.

Интеграция в YLight при реализации: upstream вызовы — только через
единую точку сетевого стека проекта (`YouTubeHttp`), без создания
клиентов по месту (правило из `AGENTS.md`); guard ставится именно там,
в конфигурацию клиентов, чтобы инвариант действовал на весь
upstream-трафик приложения, а не только на проксированный.

### 5. Fail-closed как условие безопасности схемы

- Прокси недоступен / не поднялся / фича не поддерживается → WebView
  не грузится, прямого соединения нет. Никаких `addDirect()`,
  bypass-исключений и «временных» прямых fallback в этом режиме.
- Override применён до первого WebView; загрузка — только после
  listener. Существующие до override соединения Chromium не должны
  пережить этот момент, потому что WebView ещё не создавался.
- Любой новый путь создания WebView (свои экраны, будущие SDK в
  процессе) автоматически попадает под процессный override — это
  одновременно и покрытие, и побочный эффект, который надо учитывать.

## Покрытие

| Трафик | `shouldInterceptRequest`+OkHttp | ProxyController + MITM-прокси + OkHttp |
|---|---|---|
| GET http(s), main frame/subresource | да* | да |
| POST/PUT/PATCH с телом | нет (тела нет в API) | да |
| fetch/XHR | GET да*, POST без тела | да, с телами |
| `navigator.sendBeacon` | без тела | да |
| Service Worker fetch | нет (нужен отдельный SW-client, тоже без тела) | да, идёт тем же сетевым стеком |
| WebSocket/WSS | нет | да (upgrade виден; при MITM — и фреймы) |
| Медиа `Range`, загрузки | хрупко | да, тем же путём |
| Редиректы | только начальный URL | каждый хоп виден прокси |
| QUIC/HTTP3 | вне контроля | при явном прокси Chromium откатывается на TCP (проверить на целевом WebView) |
| WebRTC-медиа (UDP/SRTP) | нет | нет (сигналинг HTTP/S — да, медиа — нет) |
| `blob:`, `data:`, `file:` | не сетевые запросы | не сетевые запросы |

\* с оговорками про куки, служебные заголовки и редиректы из раздела
про `shouldInterceptRequest`.

## Остаточные риски и честные ограничения

- Извлечённый ключ MITM-CA опасен ровно при нарушении fail-closed или
  при отсутствии guard из п.4. При обоих выполненных условиях —
  практического пути у удалённого сетевого атакующего нет.
- Локальный loopback-порт доступен другим приложениям устройства
  (open relay). Смягчение: bind на 127.0.0.1, случайный порт;
  порт/хост не настраиваются извне.
- mTLS (клиентские сертификаты Chromium) через MITM-прокси не
  работает: у прокси нет клиентского ключа — для таких хостов нужен
  отдельный слепой tunnel или bypass, что осознанно сужает покрытие.
- Отпечаток upstream-соединений становится OkHttp, а не Chromium
  (TLS/JA3, ALPN, порядок заголовков; если upstream-клиент проекта
  форсит HTTP/1.1 — то и протокол). Для прозрачности это надо знать,
  для перехвата — приемлемо.
- Сгенерированный на устройстве ключ в AndroidKeyStore не решает
  регистрацию доверия: `network_security_config` статичен
  (`@raw`/`system`/`user`), а `src="user"` требует ручной установки
  пользователем. Поэтому в релизной схеме CA вшит в приложение, и
  безопасность держится на п.4 + fail-closed, а не на секретности
  ключа.
- В debug-сборках `debug-overrides` с `src="user"` — только для
  отладки, в релизную схему не тащить.

## Альтернативы вне выбранной схемы

- **`VpnService` (TUN)**: единственный способ перехвата буквально
  всего IP-трафика устройства/приложения, включая UDP. Но это
  userspace TCP/IP-стек (reassemble, бридж в прокси, `protect()` от
  петель), диалог согласия VPN, только один VPN на устройство. Для
  задачи «только свой WebView» избыточно.
- **JS-патч `fetch`/XHR/WebSocket** через
  `WebViewCompat.addDocumentStartJavaScript` до скриптов страницы:
  даёт тела POST для cooperating-страниц, но чужая страница может
  восстановить оригиналы или обойтись. Дополнение, не замена.
- **Внешний/системный прокси (mitmproxy и т.п.)**: не внутри
  приложения, влияет на всё устройство и требует установки CA
  пользователем. Для внутрипроцессного решения не подходит.

## План проверки (обязателен, до заявления «работает»)

По правилам проекта утверждение доказано только по проводу/логу с
обеих сторон. Минимум:

1. Юнит-тесты guard-TM: цепочка `[leaf]` от MITM-CA отклоняется;
   цепочка через промежуточный, подписанный MITM-CA, отклоняется;
   настоящая публичная цепочка проходит дальше в делегат.
2. Негативный тест на устройстве: upstream OkHttp на тестовый сервер
   с MITM-leaf падает с SSL-ошибкой; WebView при этом тот же leaf
   принимает через локальный прокси.
3. Fail-closed тест: прокси остановлен (или фича «не поддерживается»)
   → загрузка WebView не уходит напрямую и завершается ошибкой.
4. Внешний захват (mitmproxy/tcpdump снаружи): виден только egress
   OkHttp к origin; прямых соединений Chromium к origin нет, DNS
   origin-хостов только со стороны OkHttp.
5. Контрольный прогон страницы, упражняющей GET, form POST,
   `fetch` POST, XHR, `sendBeacon`, WebSocket, Service Worker,
   медиа-`Range` и загрузку: всё присутствует в логе прокси, тела
   POST совпадают с отправленными, редиректы видны по хопам.
6. Отдельно зафиксировать поведение QUIC на целевом WebView из
   стенда при включённом proxy-override.

## Источники

- WebViewClient.shouldInterceptRequest —
  <https://developer.android.com/reference/android/webkit/WebViewClient#shouldInterceptRequest(android.webkit.WebView,%20android.webkit.WebResourceRequest)>
- WebResourceRequest —
  <https://developer.android.com/reference/android/webkit/WebResourceRequest>
- ServiceWorkerController —
  <https://developer.android.com/reference/android/webkit/ServiceWorkerController>
- ProxyController —
  <https://developer.android.com/reference/androidx/webkit/ProxyController>
- ProxyConfig —
  <https://developer.android.com/reference/androidx/webkit/ProxyConfig>
- Network Security Configuration —
  <https://developer.android.com/privacy-and-security/security-config>
