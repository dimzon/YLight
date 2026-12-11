import * as T from 'three';

const TAU = Math.PI * 2;
const petals = 12;
const v = (x, y, z) => new T.Vector3(x, y, z);
const mix = T.MathUtils.lerp;
const smooth = (a, b, x) => T.MathUtils.smoothstep(x, a, b);
const hash = (x, y) => { const n = Math.sin(x * 127.1 + y * 311.7) * 43758.5453; return n - Math.floor(n); };
function noise(x, y) {
  const i = Math.floor(x), j = Math.floor(y), a = x - i, b = y - j;
  const u = a * a * (3 - 2 * a), w = b * b * (3 - 2 * b);
  return mix(mix(hash(i, j), hash(i + 1, j), u), mix(hash(i, j + 1), hash(i + 1, j + 1), u), w);
}
function canvasMap(w, h, painter, color = true) {
  const c = document.createElement('canvas'); c.width = w; c.height = h;
  painter(c.getContext('2d'), w, h);
  const t = new T.CanvasTexture(c);
  if (color) t.colorSpace = T.SRGBColorSpace;
  t.anisotropy = 8;
  return t;
}
function bitmap(g, w, h, pixel) {
  const im = g.createImageData(w, h);
  for (let y = 0; y < h; y++) for (let x = 0; x < w; x++) {
    const [r, k, b] = pixel(x, y, x / (w - 1), y / (h - 1));
    const i = (y * w + x) * 4;
    im.data[i] = r; im.data[i + 1] = k; im.data[i + 2] = b; im.data[i + 3] = 255;
  }
  g.putImageData(im, 0, 0);
}
function woodMap(seed, contrast) {
  return canvasMap(640, 512, (g, w, h) => bitmap(g, w, h, (x, y, u, q) => {
    const warp = (noise(u * 4.7 + seed, q * 6) - .5) * .115 + .042 * Math.sin(u * 5.3 + seed);
    const dx = (u - .34) * .26, dy = (q - .57) * .93;
    const knot = Math.sqrt(dx * dx + dy * dy + .00012);
    const fold = Math.exp(-knot * 7.2) * (.046 * Math.sin(knot * 81 - .3));
    const ring = 26 * (q + warp + fold) + 1.6 * noise(u * 2 + seed, q * 8);
    const fine = noise(u * 24 + seed, q * 192), long = noise(u * 7, q * 130 + seed * 3);
    const ridge = Math.pow(.5 + .5 * Math.sin(TAU * ring), 9);
    const streak = (noise(u * 4.3, q * 33 + seed) - .5) * 28;
    const n = (streak + 19 * fine + 19 * long - 27 * ridge + (hash(x + seed, y) - .5) * 7) * contrast;
    return [135 + n * 1.55, 61 + n * 1.13, 22 + n * .62];
  }));
}
function metalsMap() {
  return canvasMap(768, 512, (g, w, h) => bitmap(g, w, h, (x, y, u, q) => {
    const dust = noise(u * 85, q * 113), cloud = noise(u * 18, q * 14), streak = noise(u * 330, q * 7);
    const p = 167 + (dust - .5) * 32 + (cloud - .5) * 38 + (streak - .5) * 25 + (hash(x, y) - .5) * 18;
    return [p + 3, p + 1, p - 3];
  }));
}
function lettering(kind) {
  const record = kind === 'record';
  return canvasMap(record ? 512 : 768, record ? 512 : 430, (g, w, h) => {
    const bg = g.createLinearGradient(0, 0, w, h);
    bg.addColorStop(0, record ? '#2f3027' : '#263432'); bg.addColorStop(.5, record ? '#181c18' : '#101e20'); bg.addColorStop(1, '#111717');
    g.fillStyle = bg; g.fillRect(0, 0, w, h);
    g.strokeStyle = '#a48045'; g.lineWidth = 4;
    if (record) {
      for (const r of [205, 217, 225]) { g.beginPath(); g.arc(256, 256, r, 0, TAU); g.stroke(); }
    } else {
      for (const off of [15, 25]) { g.beginPath(); g.roundRect(off, off, w - off * 2, h - off * 2, 22); g.stroke(); }
    }
    for (let i = 0; i < 6200; i++) {
      const a = hash(i, 15), b = hash(i, 3), c = hash(i, 46);
      g.fillStyle = `rgba(224,182,109,${c * c * .18})`; g.fillRect(a * w, b * h, 1 + 3 * c, .8 + c * 2);
    }
    g.textAlign = 'center'; g.textBaseline = 'middle'; g.fillStyle = record ? '#d1b479' : '#d6b98a';
    g.font = record ? 'italic 70px Georgia' : 'italic 125px Georgia';
    g.fillText('Граммофонъ', w / 2, record ? 168 : 160, record ? 383 : 668);
    g.font = record ? '19px Georgia' : '32px Georgia';
    g.fillText(record ? 'HIS MASTER’S VOICE' : 'T A L K I N G   M A C H I N E', w / 2, record ? 220 : 274);
    g.font = record ? '17px Georgia' : '23px Georgia';
    g.fillText(record ? '78 RPM   ·   SIDE A' : 'C A M D E N   N . J .', w / 2, record ? 347 : 338);
    if (record) { g.font = '28px Georgia'; g.fillText('CONCERT RECORD', 256, 306); }
  });
}
const std = (color, roughness, metalness = 0, extra = {}) => new T.MeshStandardMaterial({ color, roughness, metalness, ...extra });
const phys = (color, roughness, metalness = 0, extra = {}) => new T.MeshPhysicalMaterial({ color, roughness, metalness, ...extra });
function mesh(parent, name, geometry, material) {
  const o = new T.Mesh(geometry, material); o.name = name; o.castShadow = true; o.receiveShadow = true; parent.add(o); return o;
}
function group(parent, name) { const o = new T.Group(); o.name = name; parent.add(o); return o; }
function box(parent, name, w, h, d, x, y, z, mat) {
  const o = mesh(parent, name, new T.BoxGeometry(w, h, d), mat); o.position.set(x, y, z); return o;
}
function surface(positions, uv, indices, colors) {
  const g = new T.BufferGeometry();
  g.setAttribute('position', new T.Float32BufferAttribute(positions, 3));
  g.setAttribute('uv', new T.Float32BufferAttribute(uv, 2));
  if (colors) g.setAttribute('color', new T.Float32BufferAttribute(colors, 3));
  g.setIndex(indices); g.computeVertexNormals(); return g;
}
function weldSeam(g, rows, cols) {
  const n = g.attributes.normal;
  for (let j = 0; j <= rows; j++) {
    const a = j * (cols + 1), b = a + cols;
    const normal = v(n.getX(a) + n.getX(b), n.getY(a) + n.getY(b), n.getZ(a) + n.getZ(b)).normalize();
    n.setXYZ(a, normal.x, normal.y, normal.z); n.setXYZ(b, normal.x, normal.y, normal.z);
  }
  return g;
}
function profileRect(parent, name, w, d, layers, mat) {
  const p = [], u = [], ix = [], slices = 12, length = 4 * (slices + 1);
  for (let j = 0; j < layers.length; j++) {
    const [y, offset, corner] = layers[j];
    const hx = w / 2 + offset, hz = d / 2 + offset, r = Math.min(corner, hx, hz);
    for (let k = 0; k <= length; k++) {
      const s = k % length, c = Math.floor(s / (slices + 1)), n = s % (slices + 1);
      const start = c * Math.PI / 2, mid = start + Math.PI / 4, a = start + n * Math.PI / (2 * slices);
      const x = Math.sign(Math.cos(mid)) * (hx - r) + r * Math.cos(a);
      const z = Math.sign(Math.sin(mid)) * (hz - r) + r * Math.sin(a);
      p.push(x, y, z); u.push((k % (2 * (slices + 1))) / (2 * (slices + 1)), 0.22 + y * 1.38);
      if (j < layers.length - 1 && k < length) {
        const i = j * (length + 1) + k, b = i + length + 1;
        ix.push(i, b, i + 1, i + 1, b, b + 1);
      }
    }
  }
  return mesh(parent, name, weldSeam(surface(p, u, ix), layers.length - 1, length), mat);
}
function makePanel(parent, name, w, h, z, y, material, trim) {
  const o = group(parent, name); o.position.set(0, y, z);
  const p = [], uv = [], ix = [], loops = [[0, 0], [.015, .017], [.041, .042], [.063, .05], [.082, .048], [.101, .031], [.122, .024]];
  const nn = 64;
  for (let l = 0; l < loops.length; l++) {
    const [m, depth] = loops[l];
    for (let i = 0; i <= nn; i++) {
      const k = i % nn, side = Math.floor(k / 16), a = (side * 16 + (k % 16) * (16 / 15)) * TAU / 64;
      const inset = .09;
      const x = (w / 2 - m - inset) * (side === 0 || side === 3 ? 1 : -1) + inset * Math.cos(a);
      const y = (h / 2 - m - inset) * (side < 2 ? 1 : -1) + inset * Math.sin(a);
      p.push(x, y, depth); uv.push(x / w + .5, y / h + .5);
      const n = l * (nn + 1) + i, d = n + nn + 1;
      if (l < loops.length - 1 && i < nn) ix.push(n, n + 1, d, n + 1, d + 1, d);
    }
  }
  mesh(o, 'Carved raised surround', weldSeam(surface(p, uv, ix), loops.length - 1, nn), trim);
  box(o, 'Quarter-sawn inset', w - .241, h - .241, .031, 0, 0, .01, material);
  return o;
}
function lathe(parent, name, coords, mat, x = 0, y = 0, z = 0, facets = 80) {
  const geometry = new T.LatheGeometry(coords.map(([a, b]) => new T.Vector2(a, b)), facets);
  geometry.normalizeNormals();
  const o = mesh(parent, name, geometry, mat); o.position.set(x, y, z); return o;
}
function cylinder(parent, name, r1, r2, h, mat, x, y, z, n = 80) {
  const o = mesh(parent, name, new T.CylinderGeometry(r1, r2, h, n, 1), mat); o.position.set(x, y, z); return o;
}
function ball(parent, name, x, y, z, sx, sy, sz, mat) {
  const o = mesh(parent, name, new T.SphereGeometry(1, 24, 14), mat); o.position.set(x, y, z); o.scale.set(sx, sy, sz); return o;
}
function arcTube(parent, name, center, radius, wire, mat, segments = 96, rotation = 0) {
  const o = mesh(parent, name, new T.TorusGeometry(radius, wire, 10, segments), mat); o.position.copy(center); o.rotation.x = rotation; return o;
}
function tube(parent, name, points, radius, mat, steps = 80, sides = 20, closed = false) {
  const path = new T.CatmullRomCurve3(points, closed, 'centripetal');
  return mesh(parent, name, new T.TubeGeometry(path, steps, radius, sides, closed), mat);
}
function bar(parent, name, a, b, r, mat, n = 16) {
  const o = cylinder(parent, name, r, r, a.distanceTo(b), mat, 0, 0, 0, n);
  o.position.copy(a).lerp(b, .5); o.quaternion.setFromUnitVectors(v(0, 1, 0), b.clone().sub(a).normalize()); return o;
}
function screw(parent, pos, dir, size, head, slot, angle = .4) {
  const o = group(parent, 'Slotted mounting screw'); o.position.copy(pos); o.quaternion.setFromUnitVectors(v(0, 0, 1), dir);
  ball(o, 'Domed head', 0, 0, 0, size, size, size * .29, head);
  box(o, 'Screw slot', size * 1.39, size * .15, size * .035, 0, 0, size * .262, slot).rotation.z = angle;
}
function disc(parent, mat, x, y, z) {
  const nr = 156, nt = 240, p = [], uv = [], ix = [], colors = [];
  const starts = [.14, .19, .225, .272, .308, .354, .407, .445, .494, .547, .59, .639, .681, .737, .778, .815, .877, .922];
  for (let j = 0; j <= nr; j++) {
    const s = j / nr, r = mix(.315, .868, s);
    const groove = Math.pow(.5 + .5 * Math.cos(s * TAU * 73), 4) * -.00024;
    const bands = starts.reduce((f, a) => f + .075 * Math.exp(-Math.pow((s - a) * 177, 2)), 0);
    for (let i = 0; i <= nt; i++) {
      const a = i / nt * TAU, dx = r * Math.cos(a), dz = r * Math.sin(a);
      p.push(x + dx, y + groove, z + dz); uv.push(dx / 1.736 + .5, dz / 1.736 + .5);
      const f = .59 + bands + .12 * Math.cos(s * TAU * 36) ** 6 + .028 * noise(Math.cos(a) * 12 + 15, Math.sin(a) * 11 + 12 + s * 13);
      colors.push(f, f * 1.045, f * 1.08);
      if (j < nr && i < nt) {
        const k = j * (nt + 1) + i, l = k + nt + 1; ix.push(k, k + 1, l, k + 1, l + 1, l);
      }
    }
  }
  return mesh(parent, 'Shellac record · machined grooves', weldSeam(surface(p, uv, ix, colors), nr, nt), mat);
}

const hornFinishes = {
  silver: { label: 'Серебристый никель', bell: 0xffffff, rim: 0xbeb5a5, folds: 0xa49f94, roughness: 0 },
  gold: { label: 'Золото', bell: 0xffcf62, rim: 0xffdc85, folds: 0xcc963b, roughness: -.055 },
  bronze: { label: 'Бронза', bell: 0xbe895c, rim: 0xcfa277, folds: 0x8d5c3b, roughness: .09 },
  copper: { label: 'Медь', bell: 0xf59a75, rim: 0xffb18f, folds: 0xb96d4a, roughness: -.02 },
  brass: { label: 'Латунь', bell: 0xcaab65, rim: 0xe1c17e, folds: 0xa88b4d, roughness: .035 },
};

export function setHornFinish(root, id) {
  if (!Object.hasOwn(hornFinishes, id)) return false;
  const finish = hornFinishes[id];
  const horn = root.children.find(part => part.userData.hornFinish);
  if (!horn) return false;
  const materials = new Set(horn.children.map(part => part.material));
  for (const material of materials) {
    const { finishRole, baseRoughness, partName } = material.userData;
    material.color.setHex(finish[finishRole]);
    material.roughness = baseRoughness + finish.roughness;
    material.name = `${finish.label} · ${partName}`;
  }
  horn.userData.hornFinish = id;
  return true;
}

export function createGramophone() {
  const root = new T.Group(); root.name = 'Граммофонъ · реконструкция по фотографии';
  const woodBase = woodMap(1.1, 1), woodPanel = woodMap(6.4, 1.24), woodTop = woodMap(2.7, .98);
  woodTop.wrapS = woodTop.wrapT = T.RepeatWrapping; woodTop.repeat.set(1.22, 1.45);
  const wood = phys(0xffe2b4, .38, 0, { map: woodBase, bumpMap: woodBase, bumpScale: .021, clearcoat: .32, clearcoatRoughness: .32 });
  const panel = phys(0xffdca8, .4, 0, { map: woodPanel, bumpMap: woodPanel, bumpScale: .025, clearcoat: .25, clearcoatRoughness: .34 });
  const darkWood = phys(0xd6a273, .41, 0, { map: woodBase, bumpMap: woodBase, bumpScale: .017, clearcoat: .27 });
  const varnish = phys(0xffe0aa, .33, 0, { map: woodTop, bumpMap: woodTop, bumpScale: .018, clearcoat: .39, clearcoatRoughness: .3 });
  const steel = phys(0xa49f94, .28, .9, { clearcoat: .22 });
  const bright = std(0xbeb5a5, .26, .88);
  const steelDark = std(0x4b463c, .38, .79);
  const slot = std(0x23221c, .73, .23);
  const brass = phys(0xa88246, .41, .77, { clearcoat: .16 });
  const brassLight = std(0xc2a166, .33, .74);
  const felt = std(0x1b2922, .98, .015);
  const rubber = std(0x161919, .61, .14);
  const shellac = phys(0x151b19, .34, .51, { vertexColors: true, clearcoat: .16, clearcoatRoughness: .27, envMapIntensity: .6 });
  const cabinet = group(root, '01 · Carved oak cabinet');
  box(cabinet, 'Oak plinth underside', 2.86, .064, 2.12, 0, .037, 0, darkWood);
  box(cabinet, 'Solid cabinet core', 2.574, .89, 1.85, 0, .635, 0, panel);
  profileRect(cabinet, 'Stepped ogee plinth', 2.74, 2.03, [[.025,.225,.075],[.039,.244,.079],[.082,.244,.079],[.098,.221,.079],[.11,.189,.073],[.136,.171,.071],[.15,.147,.069],[.163,.151,.069],[.19,.137,.067],[.205,.092,.066],[.223,.077,.064],[.246,.079,.063],[.264,.054,.06],[.287,.016,.058],[.305,.005,.058],[.326,-.023,.054],[.34,-.059,.051],[.354,-.064,.049]], darkWood);
  profileRect(cabinet, 'Lower bead and fillet', 2.64, 1.91, [[.319,-.018,.058],[.33,.001,.059],[.346,.026,.059],[.364,.025,.059],[.376,.01,.058],[.392,-.007,.054],[.403,-.035,.05]], wood);
  profileRect(cabinet, 'Upper crown with rolled apron', 2.72, 1.992, [[1.005,-.074,.056],[1.026,-.045,.058],[1.044,-.006,.059],[1.062,.029,.06],[1.084,.05,.063],[1.108,.059,.068],[1.121,.102,.073],[1.136,.122,.08],[1.161,.126,.085],[1.186,.102,.086],[1.206,.077,.085],[1.216,.043,.079],[1.221,.021,.074],[1.221,.003,.072]], wood);
  const deckShape = new T.Shape(), w = 1.385, d = 1.013, rr = .077;
  deckShape.moveTo(-w + rr, -d); deckShape.lineTo(w - rr, -d); deckShape.quadraticCurveTo(w, -d, w, -d + rr); deckShape.lineTo(w, d - rr); deckShape.quadraticCurveTo(w, d, w - rr, d); deckShape.lineTo(-w + rr, d); deckShape.quadraticCurveTo(-w, d, -w, d - rr); deckShape.lineTo(-w, -d + rr); deckShape.quadraticCurveTo(-w, -d, -w + rr, -d);
  const dg = new T.ShapeGeometry(deckShape, 20), uv = dg.attributes.uv;
  for (let i = 0; i < uv.count; i++) uv.setXY(i, uv.getY(i) / 2.03 + .5, uv.getX(i) / 2.77 + .5);
  const deck = mesh(cabinet, 'Varnished motorboard', dg, varnish); deck.rotation.x = -Math.PI / 2; deck.position.y = 1.222;
  makePanel(cabinet, 'Front oak panel', 2.34, .641, .928, .698, panel, wood);
  const back = makePanel(cabinet, 'Rear oak panel', 2.37, .641, -.928, .698, panel, wood); back.rotation.y = Math.PI;
  for (const side of [-1, 1]) {
    const o = makePanel(cabinet, side < 0 ? 'Left oak panel' : 'Right oak panel', 1.64, .641, 0, .698, panel, wood);
    o.position.x = side * 1.29; o.rotation.y = side * Math.PI / 2;
  }
  for (const x of [-1.19, 1.19]) for (const z of [-.815, .815]) {
    const post = group(cabinet, 'Fluted corner pilaster'); post.position.set(x, 0, z);
    for (const [y, a, h] of [[.381,.267,.043],[.421,.237,.043],[.455,.217,.029],[.949,.221,.043],[.989,.255,.042],[1.022,.276,.038]]) box(post, 'Pilaster carved block', a, h, a, 0, y, 0, wood);
    box(post, 'Pilaster shaft', .178, .481, .178, 0, .705, 0, darkWood);
    for (const s of [-1, 1]) for (let j = -2; j <= 2; j++) {
      const pos = j * .031;
      const seq = [.462, .482, .5, .62, .78, .906, .931, .946];
      tube(post, 'Oak reed carving', seq.map((yy, i) => v(pos, yy, s * (.088 + .006 * Math.sin(i / 7 * Math.PI)))), .011, wood, 18, 7);
      tube(post, 'Oak reed carving', seq.map((yy, i) => v(s * (.088 + .006 * Math.sin(i / 7 * Math.PI)), yy, pos)), .011, wood, 18, 7);
    }
  }
  const plate = group(cabinet, 'Эмалевая табличка «Граммофонъ»'); plate.position.set(.03, .674, .98);
  box(plate, 'Thin oxidized brass backing', .636, .341, .019, 0, 0, 0, brass);
  mesh(plate, 'Printed enamel face', new T.PlaneGeometry(.621, .325), phys(0xffffff, .51, .27, { map: lettering('plaque'), clearcoat: .2 })).position.z = .0105;
  for (const x of [-.283,.283]) for (const y of [-.128,.128]) screw(plate, v(x,y,.014), v(0,0,1), .014, brassLight, slot);
  ball(cabinet, 'Front lid catch', .026, .954, .992, .075, .039, .026, brass);
  screw(cabinet, v(.026,.955,1.016), v(0,0,1), .023, brassLight, slot);

  const player = group(root, '02 · Turntable and hand crank');
  const tx = .064, tz = .067;
  lathe(player, 'Nickel turntable rim', [[0,1.226],[.877,1.226],[.9,1.23],[.936,1.25],[.949,1.273],[.948,1.306],[.936,1.326],[.911,1.34],[.88,1.342],[.872,1.328],[0,1.328]], steel, tx, 0, tz, 224);
  for (const y of [1.251,1.303,1.328]) arcTube(player, 'Machined platter edge', v(tx,y,tz), y === 1.328 ? .923 : .944, .0048, bright, 180, Math.PI / 2);
  cylinder(player, 'Forest-green felt mat', .905, .908, .012, felt, tx, 1.339, tz, 192);
  cylinder(player, 'Shellac record edge', .869, .87, .017, rubber, tx, 1.351, tz, 224);
  disc(player, shellac, tx, 1.36, tz);
  cylinder(player, 'Paper record label', .316, .316, .002, std(0xffffff, .76, .035, { map: lettering('record') }), tx, 1.3604, tz, 144);
  lathe(player, 'Turntable spindle', [[0,1.357],[.041,1.357],[.041,1.366],[.027,1.373],[.026,1.413],[.021,1.432],[.01,1.439],[0,1.44]], bright, tx, 0, tz, 48);
  for (let j = 0; j < 2; j++) {
    const xx = j ? -.81 : -.97, zz = j ? .64 : .55;
    cylinder(player, 'Brake escutcheon', .044, .059, .023, brass, xx, 1.235, zz, 42);
    bar(player, 'Brake control lever', v(xx,1.243,zz),v(xx-.069,1.272,zz+.077), .011, bright);
    ball(player, 'Brake lever knob', xx-.072,1.275,zz+.081,.025,.015,.023, darkWood);
  }
  const crank = group(player, 'Side winding crank');
  const knob = cylinder(crank, 'Crank escutcheon', .104,.106,.029, brass, 1.311,.747,.206, 64); knob.rotation.z = Math.PI/2;
  const spindle = cylinder(crank, 'Crank square drive', .06,.065,.08,steelDark,1.35,.747,.206,42); spindle.rotation.z = Math.PI/2;
  tube(crank, 'Bent crank shaft', [v(1.33,.747,.206),v(1.51,.747,.206),v(1.61,.72,.23),v(1.66,.59,.32),v(1.68,.50,.41),v(1.83,.486,.446)], .028, steel, 70);
  const handle = lathe(crank, 'Turned wooden winding handle', [[0,-.12],[.035,-.12],[.054,-.105],[.071,-.065],[.074,0],[.067,.071],[.055,.121],[.032,.135],[0,.135]], darkWood,1.849,.486,.446,64); handle.rotation.z = -Math.PI/2;
  screw(crank, v(1.984,.486,.446), v(1,0,0), .025, bright, slot);

  const mech = group(root, '03 · Acoustic gooseneck and reproducer');
  const nx = -1.023, nz = -.7;
  lathe(mech, 'Cast horn pedestal', [[0,1.222],[.211,1.222],[.228,1.231],[.229,1.254],[.199,1.273],[.167,1.274],[.159,1.289],[.122,1.31],[.108,1.368],[.103,1.401],[0,1.408]], steelDark,nx,0,nz,104);
  for (let i = 0; i < 4; i++) { const a = Math.PI/4 + i * Math.PI/2; screw(mech, v(nx+.18*Math.cos(a),1.268,nz+.18*Math.sin(a)),v(0,1,0),.022,bright,slot); }
  const hp = [v(nx,1.348,nz),v(-1.118,1.53,-.774),v(-1.193,1.716,-.82),v(-1.187,1.905,-.838),v(-1.132,2.004,-.812),v(-1.02,2.075,-.765),v(-.893,2.143,-.696)];
  tube(mech, 'Taper entrance gooseneck', hp, .106, steel, 92, 32);
  const nc = v(-1.183,1.887,-.834);
  for (const d of [-.044,-.027,.029,.045]) arcTube(mech, 'Collar roll', nc.clone().add(v(0,d,0)), .109,.008,bright, 72, Math.PI/2);
  cylinder(mech, 'Black bakelite union', .124,.124,.047,slot,nc.x,nc.y,nc.z,72);
  const ap = [v(-1.155,1.79,-.809),v(-1.183,1.696,-.686),v(-1.149,1.628,-.509),v(-1.011,1.591,-.334),v(-.798,1.584,-.278),v(-.687,1.573,-.258)];
  tube(mech, 'Curved nickel sound arm', ap, .069, steel, 80, 28);
  const reproducer = group(mech, 'Sound box with mica diaphragm'); reproducer.position.copy(v(-.747,1.615,-.218)); reproducer.rotation.set(-.17, -.61, -.23);
  const repMat = std(0x696055, .43, .51);
  const ring = lathe(reproducer, 'Knurled sound-box housing', [[0,-.056],[.108,-.056],[.128,-.043],[.14,-.027],[.14,.019],[.129,.039],[.108,.046],[.102,.033],[0,.033]], bright,0,0,0,104); ring.rotation.x = Math.PI/2;
  const mica = cylinder(reproducer, 'Smoky mica diaphragm', .101,.102,.005,repMat,0,0,.036,80); mica.rotation.x = Math.PI/2;
  for (const r of [.031, .103, .125]) arcTube(reproducer, 'Diaphragm retaining wire', v(0,0,.042),r,.0036,r===.103?slot:steel,84);
  for (let i=0;i<36;i++) { const a = i/36*TAU; bar(reproducer,'Sound-box edge knurl',v(.138*Math.cos(a),.138*Math.sin(a),-.016),v(.138*Math.cos(a+.03),.138*Math.sin(a+.03),.023),.0026,steelDark,6); }
  bar(reproducer,'Needle holder',v(0,-.068,.059),v(.021,-.143,.079),.015,steelDark,14);
  bar(reproducer,'Steel stylus',v(.021,-.136,.079),v(.041,-.204,.086),.0037,bright,12);
  screw(reproducer,v(.02,-.137,.092),v(0,0,1),.017,brassLight,slot);

  const horn = group(root, '04 · Twelve-petal spun metal horn');
  const path = new T.CubicBezierCurve3(v(-.93,2.12,-.724),v(-.59,2.31,-.535),v(-.066,2.623,-.095),v(.62,3.113,1.53));
  const worldUp = v(0,1,0);
  function hornPoint(t, a, depth) {
    const p = path.getPoint(t), axis = path.getTangent(t).normalize(), right = worldUp.clone().cross(axis).normalize(), up = axis.clone().cross(right).normalize();
    const flutes = (.5 - .5 * Math.cos(petals * (a - .035)));
    const lobe = Math.pow(flutes, .86);
    const late = Math.pow(t, 3.55), edge = Math.pow(t, 10);
    const radius = .117 + .112*t + .293*t*t + 1.26*t**5 + .135*t**11 + (.024*late + .075*edge)*lobe;
    const irregularity = late * (.011*Math.sin(3*a+1.1) + .006*Math.sin(7*a-2)) + edge*.009*Math.sin(13*a+1.3);
    const r = radius + irregularity + depth;
    p.addScaledVector(axis, edge * (.088*lobe + .014*Math.cos(4*a+.9)) - depth * .24);
    return p.addScaledVector(right, r*Math.cos(a)).addScaledVector(up, r*Math.sin(a)*(1+.045*late));
  }
  const tarnish = metalsMap();
  const colorSilver = new T.Color(0xc2bdb1), colorEdge = new T.Color(0x8a8172), colorBase = new T.Color(0x796c5c);
  const insideMat = phys(0xffffff,.33,.89,{ vertexColors:true, map:tarnish, bumpMap:tarnish, bumpScale:.008, clearcoat:.29, clearcoatRoughness:.235, envMapIntensity:1.41 });
  const outsideMat = phys(0xffffff,.392,.88,{ vertexColors:true, map:tarnish, bumpMap:tarnish, bumpScale:.01, clearcoat:.19, clearcoatRoughness:.28, envMapIntensity:1.30 });
  const hornRim = bright.clone();
  const hornFolds = steel.clone();
  for (const [material, finishRole, partName] of [
    [insideMat, 'bell', 'внутренняя поверхность'],
    [outsideMat, 'bell', 'наружная поверхность'],
    [hornRim, 'rim', 'ободок и швы'],
    [hornFolds, 'folds', 'фальцы и муфта'],
  ]) {
    material.userData = { finishRole, partName, baseRoughness: material.roughness };
  }
  const sides = 432, rows = 144;
  function hornSurface(inside) {
    const p = [], uv = [], ix = [], colors = [], rgb = new T.Color();
    for (let j=0;j<=rows;j++) {
      const t=j/rows;
      for (let i=0;i<=sides;i++) {
        const a=i/sides*TAU, sine=Math.sin(a), cosine=Math.cos(a);
        const flutes = .5-.5*Math.cos(petals*(a-.035));
        const pt=hornPoint(t,a,inside ? -.0108 : .0115); p.push(pt.x,pt.y,pt.z); uv.push(i/sides,t);
        const indexed = Math.floor(((a-.035+TAU)%TAU)/TAU*petals);
        const tone = hash(indexed,61);
        const streak = noise(8*cosine + 12 + 3*t,8*sine + 12);
        const patch = noise(17*cosine + 40 + 14*t,17*sine + 40 + 5*t);
        rgb.copy(colorSilver).lerp(colorBase,(1-smooth(.03,.53,t))*(inside ? .65 : .28));
        rgb.lerp(colorEdge,(1-flutes)*.105 + tone*.16 + patch*patch*.18 + (1-streak)*smooth(.72,.99,t)*.24);
        if (!inside) rgb.multiplyScalar(.86);
        colors.push(rgb.r,rgb.g,rgb.b);
        if(j<rows&&i<sides){const k=j*(sides+1)+i,l=k+sides+1; if(inside) ix.push(k,l,k+1,k+1,l,l+1); else ix.push(k,k+1,l,k+1,l+1,l);}
      }
    }
    const o = mesh(horn, inside ? 'Inner bell' : 'Outer bell', weldSeam(surface(p,uv,ix,colors),rows,sides), inside ? insideMat : outsideMat);
    if (inside) o.castShadow = false;
  }
  hornSurface(false); hornSurface(true);
  const hem = Array.from({length:288},(_,i)=>hornPoint(1,i/288*TAU,0));
  tube(horn,'Hand-rolled scalloped rim',hem,.0143,hornRim,576,9,true);
  tube(horn,'Rolled throat ferrule',Array.from({length:72},(_,i)=>hornPoint(.029,i/72*TAU,.015)),.012,hornFolds,104,10,true);
  for(let k=0;k<petals;k++) {
    const a=.035+TAU*k/petals;
    const pts = Array.from({length:42},(_,i)=>hornPoint(.13 + .87*i/41,a,-.0134));
    tube(horn,`Soldered petal seam ${k+1}`,pts,.0046,hornRim,94,7);
    const rearPts = Array.from({length:32},(_,i)=>hornPoint(.15 + .85*i/31,a,.0132));
    tube(horn,'Outer seam fold',rearPts,.0039,hornFolds,63,6);
  }
  horn.userData.hornFinish = 'silver';
  setHornFinish(root, 'silver');
  root.traverse(o => { if (o.isMesh) { o.material.name ||= o.name; } });
  return root;
}

export function countGramophone(root) {
  let triangles=0, vertices=0, meshes=0;
  root.traverse(o=>{if(!o.isMesh)return; meshes++; const g=o.geometry; vertices += g.attributes.position.count; triangles += (g.index?.count ?? g.attributes.position.count)/3;});
  return {triangles, vertices, meshes, petals};
}
