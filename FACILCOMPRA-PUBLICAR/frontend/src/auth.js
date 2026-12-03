const API = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';
export function getToken(){return sessionStorage.getItem('facilcompra_token');}
export function authHeaders(extra={}){const token=getToken();return {...extra,...(token?{Authorization:`Bearer ${token}`}:{})};}
export async function authenticate(path,payload){
 const response=await fetch(`${API}/auth/${path}`,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(payload)});
 const data=await response.json().catch(()=>({}));
 if(!response.ok)throw new Error(data.detail||data.message||'Não foi possível autenticar.');
 sessionStorage.setItem('facilcompra_token',data.token);sessionStorage.setItem('facilcompra_user',JSON.stringify(data.user));return data.user;
}
export function getUser(){try{return JSON.parse(sessionStorage.getItem('facilcompra_user')||'null')}catch{return null}}
export function logout(){sessionStorage.removeItem('facilcompra_token');sessionStorage.removeItem('facilcompra_user');}
