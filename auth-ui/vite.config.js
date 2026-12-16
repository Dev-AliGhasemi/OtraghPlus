import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

const backend = process.env.VITE_API_BASE_URL || 'http://localhost:8080';
const contextPath = (process.env.VITE_API_CONTEXT_PATH || '/otragh').replace(/\/$/, '');

const proxyToBackend = {
  target: backend,
  changeOrigin: true,
  rewrite: (path) => `${contextPath}${path}`,
};

export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/public': proxyToBackend,
      '/login': proxyToBackend,
    },
  },
});
