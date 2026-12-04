import {handleApi} from '../../worker/api.js';
import {D1} from './d1.mjs';
export {today} from '../../worker/seed.js';
let env,token,cookie='';
export function reset(){env?.DB.db.close();env={DB:new D1()};token=null;cookie=''}
export function setToken(t){token=t}
async function call(method,path,body,options){const query=options?.params?'?'+new URLSearchParams(options.params):'';const req=new Request('https://review.example/api'+path+query,{method,headers:{'X-Requested-With':'XMLHttpRequest',...(token?{Authorization:'Bearer '+token}:{}),...(cookie?{Cookie:cookie}:{})},...(body!==undefined?{body:JSON.stringify(body)}:{})});try{const r=await handleApi(req,env);if(r.headers?.['Set-Cookie'])cookie=r.headers['Set-Cookie'].split(';')[0];return {data:r.data}}catch(e){throw {response:{status:e.status,data:{message:e.message}}}}}
export const api={get:(p,o)=>call('GET',p,undefined,o),post:(p,b)=>call('POST',p,b),put:(p,b)=>call('PUT',p,b),delete:p=>call('DELETE',p)};
export const message=e=>e.response?.data?.message||e.message;
