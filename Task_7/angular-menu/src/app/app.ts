import { Component, inject, signal, effect } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from './auth.service';
import { MenuService } from './Menu/services/menu.service';
@Component({selector:'app-root',imports:[RouterOutlet,FormsModule],templateUrl:'./app.html'})
export class App {
 readonly auth=inject(AuthService);
 readonly menu=inject(MenuService);
 clientId='';
 readonly error=signal('');
 constructor(){effect(()=>{if(this.auth.token()){this.menu.load().catch(()=>this.error.set('Не удалось получить меню. Проверьте вход и сервер.'));}else{this.menu.clear();}});}
 login(element:HTMLElement){try{this.error.set('');this.auth.login(this.clientId,element);}catch(e){this.error.set(String(e));}}
 logout(){this.auth.logout();this.error.set('');}
}
