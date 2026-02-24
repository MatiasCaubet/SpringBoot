import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'

export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      '/notas': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
      '/tags': {
        target: 'http://localhost:8080',
        changeOrigin: true,
      },
    },
  },
})