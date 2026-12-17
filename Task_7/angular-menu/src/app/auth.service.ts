import { Injectable, signal } from '@angular/core';
declare const google: {accounts:{id:{initialize(config:{client_id:string;callback:(response:{credential:string})=>void}):void;renderButton(element:HTMLElement,options:{theme:string;size:string}):void;disableAutoSelect():void}}};
@Injectable({providedIn:'root'})
export class AuthService {
  readonly token = signal('');
  login(clientId: string, element: HTMLElement) {
    if (!clientId.trim()) throw new Error('Укажите Google Client ID');
    if (typeof google === 'undefined') throw new Error('Google Identity Services не загрузился');
    google.accounts.id.initialize({client_id:clientId.trim(), callback: r => this.token.set(r.credential)});
    google.accounts.id.renderButton(element,{theme:'outline',size:'large'});
  }
  logout(){this.token.set('');if(typeof google!=='undefined')google.accounts.id.disableAutoSelect();}
}
