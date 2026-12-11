import * as T from 'three';
import { OrbitControls } from 'three/addons/controls/OrbitControls.js';
import { GLTFExporter } from 'three/addons/exporters/GLTFExporter.js';
import { createGramophone, countGramophone, setHornFinish } from './gramophone.js';

const $ = s => document.querySelector(s);
const stage = $('#stage');
const view = $('#view');
const loading = $('#loading');
const announce = $('#announce');
const num = new Intl.NumberFormat('ru-RU');
const V = (x,y,z) => new T.Vector3(x,y,z);
const palettes = {
  museum: { exposure:1.63, env:1.27, bg:0x1a1915, floor:0x252117, key:0xffead0, fill:0xe0ebff, rim:0xffb875 },
  studio: { exposure:1.51, env:1.39, bg:0x22252b, floor:0x262b32, key:0xf1f8ff, fill:0xffede0, rim:0xd7e5ff },
};

function reflections(renderer) {
  const c = document.createElement('canvas'); c.width=1408; c.height=704;
  const ctx=c.getContext('2d');
  const im=ctx.createImageData(c.width,c.height); const panels=[
    [ .225,.342,.057,.142, .99,.95,.86,.93 ],
    [ .347,.39,.023,.098, .93,.97,1,.89 ],
    [ .636,.23,.086,.12, .91,.96,1,.87 ],
    [ .83,.40,.055,.135, .99,.83,.61,.83 ],
    [ .46,.13,.18,.065, .98,.96,.92,.73 ],
    [ .025,.43,.047,.078, .78,.86,1,.56 ],
    [ .71,.612,.052,.041, 1,.89,.77,.46 ],
  ];
  for(let j=0;j<c.height;j++) for(let i=0;i<c.width;i++) {
    const x=i/c.width,y=j/c.height;
    let r=.107+.17*Math.sin(Math.PI*y)**2, g=r*.95, b=r*.85;
    if(y<.49){ const sky=.05*(1-y/.49); r+=sky; g+=sky; b+=sky*1.2; }
    for(const [px,py,w,h,pr,pg,pb,str] of panels) {
      const dx0=Math.abs(x-px), dx=Math.min(dx0,1-dx0)/w, dy=Math.abs(y-py)/h;
      const q=dx**5+dy**5;
      const n=Math.exp(-q*2.65)*str;
      if(n>.0001){r+=n*pr;g+=n*pg;b+=n*pb;}
    }
    const k=(j*c.width+i)*4;
    im.data[k]=Math.min(1,r)*255; im.data[k+1]=Math.min(1,g)*255; im.data[k+2]=Math.min(1,b)*255; im.data[k+3]=255;
  }
  ctx.putImageData(im,0,0);
  const map=new T.CanvasTexture(c); map.mapping=T.EquirectangularReflectionMapping; map.colorSpace=T.SRGBColorSpace;
  const maker = new T.PMREMGenerator(renderer); const target = maker.fromEquirectangular(map); maker.dispose(); map.dispose(); return target;
}

async function init() {
  const renderer = new T.WebGLRenderer({ antialias:true, alpha:false, powerPreference:'high-performance' });
  renderer.setPixelRatio(Math.min(window.devicePixelRatio,1.65));
  renderer.toneMapping=T.ACESFilmicToneMapping; renderer.outputColorSpace=T.SRGBColorSpace;
  renderer.shadowMap.enabled=true; renderer.shadowMap.type=T.PCFShadowMap;
  renderer.domElement.setAttribute('aria-label','Интерактивная трёхмерная модель граммофона');
  view.append(renderer.domElement);
  const scene=new T.Scene(); scene.background=new T.Color(); scene.fog=new T.FogExp2(0x1a1915,.045);
  const camera=new T.PerspectiveCamera(34,1,.06,100);
  const controls=new OrbitControls(camera,renderer.domElement);
  controls.enableDamping=true; controls.dampingFactor=.09; controls.autoRotateSpeed=.68;
  controls.enablePan=true; controls.minDistance=3; controls.maxDistance=23; controls.maxPolarAngle=1.72;
  const floor=new T.Mesh(new T.CircleGeometry(40,96),new T.MeshStandardMaterial({ color:0x252117,roughness:.89 }));
  floor.rotation.x=-Math.PI/2; floor.position.y=-.015; floor.receiveShadow=true; scene.add(floor);
  const gradient=document.createElement('canvas'); gradient.width=256; gradient.height=256;
  const context=gradient.getContext('2d'), gr=context.createRadialGradient(128,128,6,128,128,127);
  gr.addColorStop(0,'rgba(0,0,0,0.84)');gr.addColorStop(.36,'rgba(0,0,0,0.55)');gr.addColorStop(.73,'rgba(0,0,0,0.17)');gr.addColorStop(1,'rgba(0,0,0,0)');
  context.fillStyle=gr;context.fillRect(0,0,256,256);
  const contact=new T.Mesh(new T.PlaneGeometry(5.8,4.7),new T.MeshBasicMaterial({map:new T.CanvasTexture(gradient),transparent:true,depthWrite:false}));
  contact.rotation.x=-Math.PI/2; contact.position.set(.23,-.009,.19); scene.add(contact);
  function keyLight(color,power,x,y,z){const light=new T.DirectionalLight(color,power);light.position.set(x,y,z);light.target.position.set(0,2,0);scene.add(light,light.target);return light;}
  const key=keyLight(0xffead0,2.65,-4.2,7.1,6.6);
  key.castShadow=true; key.shadow.mapSize.set(1536,1536); key.shadow.camera.left=-4.5;key.shadow.camera.right=4.5;key.shadow.camera.top=4.3;key.shadow.camera.bottom=-4.3;
  key.shadow.camera.far=22; key.shadow.normalBias=.018; key.shadow.bias=-.00012;
  const fill=keyLight(0xe0ebff,1.19,5,5,3), rim=keyLight(0xffb875,2.31,2,6.5,-4.5);
  scene.add(new T.HemisphereLight(0xe1e4ea,0x775b42,1.26));
  scene.environment=reflections(renderer).texture;
  scene.environmentRotation.y=.42;
  const model=createGramophone(); scene.add(model);
  const counts=countGramophone(model);
  $('#triangles').textContent=num.format(counts.triangles);
  $('#meshes').textContent=num.format(counts.meshes);
  const previews={
    hero:{ p:V(-2.86,4.39,11.07), target:V(.17,2.52,.48) },
    horn:{ p:V(2.68,4.40,8.82), target:V(.59,3.02,1.03) },
    cabinet:{ p:V(-4.7,3.22,6.6), target:V(-.03,1.10,.13) },
    back:{ p:V(5.4,4.14,-8.8), target:V(.05,2.45,.36) },
  };
  let mode='hero', motion=null, freeRotate=false, needsDraw=true, reducing=false;
  const screenMotion=matchMedia('(prefers-reduced-motion: reduce)'); reducing=screenMotion.matches;
  screenMotion.addEventListener?.('change',e=>{reducing=e.matches;});
  function resize(){
    const w=Math.max(1,view.clientWidth),h=Math.max(1,view.clientHeight);
    renderer.setSize(w,h,false);camera.aspect=w/h;
    camera.fov=T.MathUtils.radToDeg(2*Math.atan(Math.tan(T.MathUtils.degToRad(34/2))*Math.max(1,.99/camera.aspect)));
    camera.updateProjectionMatrix(); needsDraw=true;
  }
  new ResizeObserver(resize).observe(view); resize();
  function setAngle(id,instant=false){
    mode=id;
    for(const b of document.querySelectorAll('[data-angle]')) b.setAttribute('aria-pressed',String(b.dataset.angle===id));
    const {p,target}=previews[id];
    if(instant||reducing){camera.position.copy(p);controls.target.copy(target); controls.update(); motion=null;}
    else {
      const from = new T.Spherical().setFromVector3(camera.position.clone().sub(controls.target));
      const to = new T.Spherical().setFromVector3(p.clone().sub(target));
      if(to.theta-from.theta>Math.PI)to.theta-=Math.PI*2;
      if(to.theta-from.theta< -Math.PI)to.theta+=Math.PI*2;
      motion={from,to,a:controls.target.clone(),b:target,start:performance.now()};
    }
    needsDraw=true;
  }
  function setLighting(id){
    const p=palettes[id]; if(!p)return;
    scene.background.setHex(p.bg); scene.fog.color.setHex(p.bg); floor.material.color.setHex(p.floor);
    key.color.setHex(p.key);fill.color.setHex(p.fill);rim.color.setHex(p.rim);
    scene.environmentIntensity=p.env;renderer.toneMappingExposure=p.exposure;needsDraw=true;
    for(const b of document.querySelectorAll('[data-light]')) b.setAttribute('aria-pressed',String(b.dataset.light===id));
  }
  const finishButtons = [...document.querySelectorAll('[data-finish]')];
  let finish = 'silver';
  function selectFinish(id) {
    if (!setHornFinish(model, id)) return;
    finish = id;
    for (const button of finishButtons) button.setAttribute('aria-pressed', String(button.dataset.finish === id));
    needsDraw = true;
  }
  for (const button of finishButtons) button.onclick = () => selectFinish(button.dataset.finish);
  function setWire(on){
    model.traverse(o=>{if(o.isMesh)o.material.wireframe=on;});
    $('#wire').setAttribute('aria-pressed', String(on)); needsDraw=true;
  }
  function setSpin(on){freeRotate=on;controls.autoRotate=on;$('#rotate').setAttribute('aria-pressed',String(on));needsDraw=true;}
  for(const b of document.querySelectorAll('[data-angle]')) b.onclick=()=>{setSpin(false);setAngle(b.dataset.angle);};
  for(const b of document.querySelectorAll('[data-light]')) b.onclick=()=>setLighting(b.dataset.light);
  $('#wire').onclick=()=>setWire($('#wire').getAttribute('aria-pressed')!=='true');
  $('#rotate').onclick=()=>setSpin(!freeRotate);
  $('#reset').onclick=()=>{setSpin(false);setAngle('hero');};
  $('#zoom-in').onclick=()=>zoom(.83); $('#zoom-out').onclick=()=>zoom(1.2);
  function zoom(factor){ const d=camera.position.clone().sub(controls.target); d.setLength(T.MathUtils.clamp(d.length()*factor,3,23)); camera.position.copy(controls.target).add(d); controls.update(); needsDraw=true; }
  function orbitKey(az,el){
    motion=null; setSpin(false); const sph=new T.Spherical().setFromVector3(camera.position.clone().sub(controls.target));
    sph.theta+=az; sph.phi=T.MathUtils.clamp(sph.phi+el,.12,1.69); camera.position.copy(controls.target).add(V(0,0,0).setFromSpherical(sph)); controls.update(); needsDraw=true;
  }
  stage.addEventListener('keydown', e=>{
    if(e.target!==stage) return;
    const keys={ArrowLeft:()=>orbitKey(-.13,0),ArrowRight:()=>orbitKey(.13,0),ArrowUp:()=>orbitKey(0,-.09),ArrowDown:()=>orbitKey(0,.09),'+':()=>zoom(.83),'=':()=>zoom(.83),'-':()=>zoom(1.2),'0':()=>setAngle('hero')};
    if(keys[e.key]){e.preventDefault();keys[e.key]();}
  });
  controls.addEventListener('start',()=>{ motion=null; if(freeRotate)setSpin(false); stage.classList.add('dragging'); });
  controls.addEventListener('end',()=>stage.classList.remove('dragging'));
  controls.addEventListener('change',()=>{needsDraw=true;});
  async function exportModel(){
    const snapshot = model.clone();
    const materials = new Map();
    snapshot.traverse(part => {
      if (!part.isMesh) return;
      const source = part.material;
      if (!materials.has(source)) {
        const material = source.clone();
        material.wireframe = false;
        materials.set(source, material);
      }
      part.material = materials.get(source);
    });
    try { return await new GLTFExporter().parseAsync(snapshot,{binary:true,maxTextureSize:1024,includeCustomExtensions:false}); }
    finally { for (const material of materials.values()) material.dispose(); }
  }
  $('#export').onclick=async()=>{
    const btn=$('#export'); btn.disabled=true; $('#export-status').textContent='Подготовка файла…';
    const fileName = `gramophone-${finish}.glb`;
    try {
      const glb=await exportModel(); const url=URL.createObjectURL(new Blob([glb],{type:'model/gltf-binary'}));
      const a=document.createElement('a');a.href=url;a.download=fileName;a.click();setTimeout(()=>URL.revokeObjectURL(url),12000);
      $('#export-status').textContent='Файл GLB готов.';
    }catch(e){console.error(e);$('#export-status').textContent='Не удалось экспортировать модель.';}
    finally{btn.disabled=false;}
  };
  setLighting('museum'); setAngle('hero',true);
  function tick(t){
    if(motion){
      const f=Math.min(1,(t-motion.start)/520), q=1-Math.pow(1-Math.max(0,f),3);
      const s=new T.Spherical(T.MathUtils.lerp(motion.from.radius,motion.to.radius,q),T.MathUtils.lerp(motion.from.phi,motion.to.phi,q),T.MathUtils.lerp(motion.from.theta,motion.to.theta,q));
      controls.target.copy(motion.a).lerp(motion.b,q); camera.position.copy(controls.target).add(V(0,0,0).setFromSpherical(s)); needsDraw=true;
      if(f>=1) motion=null;
    }
    controls.update();
    if(needsDraw){renderer.render(scene,camera);needsDraw=false;}
    requestAnimationFrame(tick);
  }
  requestAnimationFrame(tick);
  loading.hidden=true; announce.textContent='Модель загружена. Используйте мышь или клавиши со стрелками.';
  window.gramophone={model,counts,exportModel,setAngle,setLighting,selectFinish, get angle(){return mode;}, get finish(){return finish;} };
}
requestAnimationFrame(()=>setTimeout(()=>init().catch(e=>{
  console.error(e); loading.dataset.error='true'; loading.textContent='Не удалось открыть 3D-просмотр. Проверьте поддержку WebGL 2 в браузере или откройте файл GLB в 3D-редакторе.';
}), 30));
