import { Injectable, inject, signal } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { firstValueFrom } from 'rxjs';
import { Menu } from '../menu';
import { AuthService } from '../../auth.service';
@Injectable({providedIn:'root'})
export class MenuService {
 private readonly http=inject(HttpClient);
 private readonly auth=inject(AuthService);
 private readonly items=signal<Menu[]>([]);
 readonly dishes=this.items.asReadonly();
 private readonly baseUrl='http://localhost:8082/DemoSpring/api/menu';
 private headers(){return new HttpHeaders({Authorization:'Bearer '+this.auth.token()});}
 find(id:string){return this.dishes().find(d=>d.id===id);}
 clear(){this.items.set([]);}
 async load(){const token=this.auth.token(); const data=await firstValueFrom(this.http.get<Menu[]>(this.baseUrl,{headers:this.headers()}));if(token===this.auth.token())this.items.set(data);}
 async save(id:string,fields:Omit<Menu,'id'>){
  const options={headers:this.headers()};
  await firstValueFrom(id?this.http.put<Menu>(this.baseUrl+'/'+id,fields,options):this.http.post<Menu>(this.baseUrl,fields,options));await this.load();
 }
 async remove(id:string){await firstValueFrom(this.http.delete(this.baseUrl+'/'+id,{headers:this.headers()}));await this.load();}
}
