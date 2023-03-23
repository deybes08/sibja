import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router, RouterStateSnapshot, UrlTree } from '@angular/router';
import { Observable } from 'rxjs';
import swal from 'sweetalert2';
import { environment } from '../../environments/environment';
import { LoginService } from '../pages/views/login/login.service';
@Injectable({
  providedIn: 'root'
})
export class RolGuard implements CanActivate {

  constructor(private loginService: LoginService, private router: Router) {

  }
  
  canActivate(
    next: ActivatedRouteSnapshot,
    state: RouterStateSnapshot): Observable<boolean | UrlTree> | Promise<boolean | UrlTree> | boolean | UrlTree {

    if (!this.loginService.isAuthenticated()) {

      this.loginService.guardarcliente();
      window.location.href= environment.host_login;
      //this.router.navigate(['login']);
      return false;
    }

    let rol = next.data['rol'] as string;
    if(this.loginService.hasrole(rol)){
      return true;
    }

    swal.fire('Acceso denegado!', `Hola ${this.loginService.usuario.usuario} no tienes acceso a este recurso!`, 'warning')
    this.router.navigate(['home']);
    return false;
  }
  
}
