#!/usr/bin/env node
/**
 * Render the 768×768 transparent icon master from the procedural model.
 *
 *   npm run render:icon
 *   npm run render:icon -- --finish bronze --out ../../icons/src/gramophone_render_768.png
 *
 * The script starts a tiny static server (the page uses ES modules and
 * node_modules), opens it in Playwright, calls window.draw() and writes the
 * PNG returned by the canvas. Chrome is used when installed; otherwise the
 * Playwright Chromium build is used.
 */
import { createServer } from 'node:http';
import { mkdir, readFile, writeFile } from 'node:fs/promises';
import path from 'node:path';
import { fileURLToPath } from 'node:url';

const here = path.dirname(fileURLToPath(import.meta.url));
const args = process.argv.slice(2);
const option = (name, fallback) => {
  const index = args.indexOf(`--${name}`);
  return index >= 0 && args[index + 1] ? args[index + 1] : fallback;
};

const FINISHES = ['silver', 'gold', 'bronze', 'copper', 'brass'];
const finish = option('finish', 'gold');
const output = path.resolve(option('out', path.join(here, '..', '..', 'icons', 'src', 'gramophone_render_768.png')));

if (!FINISHES.includes(finish)) {
  console.error(`Unknown finish "${finish}". Use one of: ${FINISHES.join(', ')}`);
  process.exit(1);
}

const MIME = {
  '.html': 'text/html; charset=utf-8',
  '.js': 'text/javascript; charset=utf-8',
  '.mjs': 'text/javascript; charset=utf-8',
  '.json': 'application/json; charset=utf-8',
  '.css': 'text/css; charset=utf-8',
  '.svg': 'image/svg+xml',
  '.png': 'image/png',
  '.wasm': 'application/wasm',
};

function startServer() {
  return new Promise((resolve, reject) => {
    const server = createServer(async (request, response) => {
      try {
        const url = new URL(request.url, 'http://127.0.0.1');
        let relative = decodeURIComponent(url.pathname);
        if (relative === '/') relative = '/render-icon-master.html';
        const file = path.resolve(here, '.' + relative);
        if (file !== here && !file.startsWith(here + path.sep)) {
          response.writeHead(403);
          response.end('forbidden');
          return;
        }
        const data = await readFile(file);
        response.writeHead(200, { 'Content-Type': MIME[path.extname(file).toLowerCase()] ?? 'application/octet-stream' });
        response.end(data);
      } catch {
        response.writeHead(404);
        response.end('not found');
      }
    });
    server.on('error', reject);
    server.listen(0, '127.0.0.1', () => resolve(server));
  });
}

async function launchBrowser(chromium) {
  try {
    return await chromium.launch({ channel: 'chrome', headless: true });
  } catch {
    try {
      return await chromium.launch({ headless: true });
    } catch {
      throw new Error('No Chromium available. Run: npx playwright install chromium');
    }
  }
}

let server;
let browser;
try {
  let chromium;
  try {
    ({ chromium } = await import('playwright'));
  } catch {
    throw new Error('Playwright is not installed. Run: npm install');
  }

  server = await startServer();
  const port = server.address().port;
  browser = await launchBrowser(chromium);

  const context = await browser.newContext({ viewport: { width: 800, height: 800 }, deviceScaleFactor: 1 });
  const page = await context.newPage();
  const pageErrors = [];
  page.on('pageerror', (error) => pageErrors.push(error.message));

  await page.goto(`http://127.0.0.1:${port}/render-icon-master.html`, {
    waitUntil: 'networkidle',
    timeout: 120_000,
  });
  await page.waitForFunction(() => window.__ready === true && typeof window.draw === 'function', {
    timeout: 120_000,
  });

  const dataUrl = await page.evaluate(({ finish }) => window.draw({ finish }), { finish });
  const counts = await page.evaluate(() => window.counts);
  if (!dataUrl?.startsWith('data:image/png;base64,')) {
    throw new Error('The renderer did not return a PNG data URL');
  }

  await mkdir(path.dirname(output), { recursive: true });
  await writeFile(output, Buffer.from(dataUrl.split(',')[1], 'base64'));

  if (pageErrors.length) console.warn('Page errors:', pageErrors);
  console.log(
    `Rendered ${counts.triangles.toLocaleString('en-US')} triangles ` +
      `(${counts.meshes} meshes, ${counts.petals} horn petals, finish: ${finish})`,
  );
  console.log(`Saved ${output}`);
} catch (error) {
  console.error(error.message);
  process.exitCode = 1;
} finally {
  await browser?.close();
  if (server) await new Promise((resolve) => server.close(resolve));
}
