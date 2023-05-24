import { Injectable } from '@angular/core';
import { CanActivate, ActivatedRouteSnapshot, RouterStateSnapshot, UrlTree, Router } from '@angular/router';
import { Observable } from 'rxjs';
import { LoginService } from '../pages/views/login/login.service';
import { environment } from '../../environments/environment';
@Injectable({
  providedIn: 'root'
})
export class AuthGuard implements CanActivate {

  constructor(private loginService: LoginService, private router: Router) {

  }

  canActivate(
    next: ActivatedRouteSnapshot,
    state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {
    if (this.loginService.isAuthenticated()) {
      if(this.isTokenExpirado()){
        this.loginService.logout();

        this.loginService.guardarcliente();
        window.location.href= environment.host_login;
        //this.router.navigate(['login']);
        return false;
      }
      return true;
    }
    
    this.loginService.guardarcliente();
    window.location.href= environment.host_login;
    //this.router.navigate(['login']);
    console.log("guardian false");
    return false;
  }

  isTokenExpirado():boolean{
    let token = this.loginService.token;
    let payload = this.loginService.obtenerDatosToken(token);
    let now =  new Date().getTime()/1000;
    if(payload.exp < now){
      return true;
    }
    return false;
  }

}
