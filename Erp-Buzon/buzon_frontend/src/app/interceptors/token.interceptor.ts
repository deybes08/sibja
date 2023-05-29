import { Injectable } from '@angular/core';
import { HttpInterceptor, HttpRequest, HttpHandler, HttpEvent } from '@angular/common/http';
import { LoginService } from '../pages/views/login/login.service';
import { Observable } from 'rxjs';

@Injectable()
export class TokenInterceptor implements HttpInterceptor {
    
    constructor(private loginService:LoginService){}

    intercept(req:HttpRequest<any>,next:HttpHandler):
    Observable<HttpEvent<any>>{
      // console.log("token interceptor")
        let token = this.loginService.token;
        if(token != null){
            const authReq = req.clone({
                headers: req.headers.set('Authorization','Bearer ' + token)
            });
            return next.handle(authReq);
        }

        return next.handle(req);
    }
}
