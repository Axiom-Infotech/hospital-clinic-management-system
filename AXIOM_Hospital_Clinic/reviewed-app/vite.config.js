import {defineConfig} from 'vite';import react from '@vitejs/plugin-react';
import {reviewApi} from './scripts/dev-api.mjs';
export default defineConfig({plugins:[react(),...(!process.env.VITEST?[reviewApi()]:[])],server:{host:'0.0.0.0',port:5173},test:{environment:'jsdom',setupFiles:['./tests/setup.js'],globals:true,include:['tests/*.test.jsx']}});
