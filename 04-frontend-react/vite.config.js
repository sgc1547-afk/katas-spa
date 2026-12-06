import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// Configuracion de Vite: el servidor de desarrollo corre en http://localhost:5173
export default defineConfig({
  plugins: [react()],
  server: { port: 5173 }
});
