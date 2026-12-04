import axios from 'axios';
export const api=axios.create({baseURL:'/api',withCredentials:true,headers:{'X-Requested-With':'XMLHttpRequest'}});
let accessToken=null,refreshing=null;
export function setToken(t){accessToken=t;}
api.interceptors.request.use(config=>{if(accessToken)config.headers.Authorization=`Bearer ${accessToken}`;return config});
api.interceptors.response.use(r=>r,async error=>{const c=error.config;if(error.response?.status===401&&c&&!c._retry&&!c.url.startsWith('/auth/')){c._retry=true;try{refreshing ||=api.post('/auth/refresh').then(r=>{setToken(r.data.accessToken);return r.data}).finally(()=>{refreshing=null});await refreshing;return api(c)}catch{setToken(null);window.dispatchEvent(new Event('session-expired'))}}throw error});
export const message=e=>e.response?.data?.message||'Connection failed. Check that the server is running and try again.';
export const today=()=>new Intl.DateTimeFormat('en-CA',{timeZone:'Asia/Kolkata',year:'numeric',month:'2-digit',day:'2-digit'}).format(new Date());
