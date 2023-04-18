import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent, HttpResponse } from '@angular/common/http';
import { LoginService } from '../pages/views/login/login.service';
import { Observable ,throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import { Router } from '@angular/router';
import { environment } from '../../environments/environment';

@Injectable()
export class AuthInterceptor implements HttpInterceptor {

    constructor(private loginService:LoginService, private router: Router){}
    intercept(req:HttpRequest<any>,next:HttpHandler):
    Observable<HttpEvent<any>>{
        return next.handle(req).pipe(
            
            catchError(e=>{
                if(e.status == 401){
                    console.log("auth interceptor 401");
                    if(!this.loginService.isAuthenticated()){
                        this.loginService.logout();
                        this.loginService.guardarcliente();
                    } 
                     window.location.href = environment.host_login;
                    
                    //this.router.navigate(['login']);
                }

                if(e.status == 403){
                    swal.fire('Acceso denegado!', `Hola ${this.loginService.usuario.usuario} no tienes acceso a este recurso!`, 'warning')
                    this.router.navigate(['home']);
                }
                return throwError(e);

            })
        );
    }
}
