import { build } from 'esbuild';
import { readFile, writeFile } from 'node:fs/promises';
import { fileURLToPath } from 'node:url';
const here = fileURLToPath(new URL('.', import.meta.url));
const { outputFiles } = await build({ absWorkingDir: here, entryPoints: ['viewer.js'], bundle: true, minify: true, write: false, legalComments: 'inline', target: 'es2022', format: 'iife' });
const template = await readFile(new URL('viewer-template.html', import.meta.url), 'utf8');
const program = outputFiles[0].text.replace(/<\/script/gi, '<\\/script');
await writeFile(new URL('index.html', import.meta.url), template.replace('/* BUNDLED_VIEWER */', () => program));
console.log(`Built offline index.html (${Buffer.byteLength(program).toLocaleString('en-US')} bytes of bundled JavaScript)`);
