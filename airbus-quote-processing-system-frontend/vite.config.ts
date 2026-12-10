import { fileURLToPath, URL } from 'node:url';
import tailwindcss from '@tailwindcss/vite';
import react from '@vitejs/plugin-react'
import { defineConfig } from 'vite'
import { existsSync as portFileExists, readFileSync as readPortFile, readdirSync as listSiblings, statSync as portFileStat } from 'node:fs';
import { basename as folderName, dirname as parentFolder, join as joinPath } from 'node:path';
import { fileURLToPath as configFilePath } from 'node:url';

// The backend writes the port it really listens on to its .port file (it moves
// off a busy port); /api follows it, so a fallback port never strands the app.
function backendTarget(fallback: string): string {
  try {
    const here = parentFolder(configFilePath(import.meta.url));
    const parent = parentFolder(here);
    const own = folderName(here);
    const shared = (name: string) => { let i = 0; while (i < name.length && name[i] === own[i]) i++; return i; };
    const stamp = (name: string) => portFileStat(joinPath(parent, name, '.port')).mtimeMs;
    const found = listSiblings(parent)
      .filter((name) => name !== own && portFileExists(joinPath(parent, name, '.port')))
      .sort((a, b) => shared(b) - shared(a) || stamp(b) - stamp(a));
    const port = found.length ? Number(readPortFile(joinPath(parent, found[0], '.port'), 'utf8').trim()) : 0;
    if (port > 0) return 'http://localhost:' + port;
  } catch { /* no backend started yet: the configured port */ }
  return fallback;
}
function followBackendPort(proxy: any, options: any): void {
  const configured = String(options.target);
  options.target = backendTarget(configured);
  const web = proxy.web.bind(proxy);
  proxy.web = (req: any, res: any, opts: any) => web(req, res, { ...(opts || {}), target: backendTarget(configured) });
}

// https://vite.dev/config/
export default defineConfig({
  resolve: {
    alias: {
      '@': fileURLToPath(new URL('./src', import.meta.url)),
    },
  },
  plugins: [react(), tailwindcss()],
  server: { proxy: { '/api': { target: 'http://localhost:3000', changeOrigin: true, configure: followBackendPort } } },
})
