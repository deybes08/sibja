import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { siglaSistema } from '../../../config/constantes';
import { Usuario } from '../../../entities/usuario';


@Injectable({
  providedIn: 'root'
})
export class LoginService {

  _usuario:Usuario;
  private _token:string;

  private sigla = `${siglaSistema}`;

  constructor(private http: HttpClient) { }
  
  public get usuario():Usuario{
    if(this.leerCookie('usuario') != null){
      this._usuario = JSON.parse(this.leerCookie('usuario')) as Usuario;
      return this._usuario;
    }
    this._usuario = new Usuario();
    return null;
  }

  public get token():string{    
    if(this.leerCookie('token') != null){
      this._token = this.leerCookie('token');
      return this._token;
    }
    this._token = null;
    return null;
  }

  leerCookie(nombre:string) {
    let micookie = null;
    var lista = document.cookie.split(";");
    for (let i in lista) {
      var busca = lista[i].search(nombre);
      if (busca > -1) { micookie=lista[i]  }
    }
    if(micookie != null){
      var igual = micookie.indexOf("=");
      var valor = micookie.substring(igual+1);
      return valor;
    }
      return null;
  }

  obtenerDatosToken(accessToken:string):any{
    if(accessToken != null){
      return JSON.parse(atob(accessToken.split(".")[1]));
    }
    return null;
  }

  isAuthenticated(): boolean{           
      this.guardarcliente();
      let payload = this.obtenerDatosToken(this.token);
      if (payload != null && payload.user_name && payload.user_name.length>0) {
        return true;
      }
      this.logout();
      return false;
  }

  clearListCookies() {
    document.cookie.split(";").forEach(function(c) {
      if(c.substring(0,7) != 'cliente'){
        document.cookie = c.replace(/^ +/, "").replace(/=.*/ , "=;expires=" + new Date().toUTCString() + ";path=/");    
      }
    });
  }

  deleteCookie(cookiename) {
      var d = new Date();
      d.setDate(d.getDate() - 1);
      var expires = ";expires=" + d;
      var name = cookiename;
      var value = "";
      document.cookie = name + "=" + value + expires + "; path=/acc/html";
  }

  logout():void{    
    this._token = null;
    this._usuario = null;
    sessionStorage.clear();

    this.clearListCookies();
    window.location.href= environment.host_login +"/",true;
  }

  hasrole(rol:string): boolean{
    let payload = this.obtenerDatosToken(this.token);
    
    if(payload.authorities.includes(rol)){
      return true;
    }
    return false;
  }

  guardarcliente():void{ 
    document.cookie = 'cliente' + "=" + this.sigla+';path=/;SameSite=None; Secure=true'; 
  }

}
