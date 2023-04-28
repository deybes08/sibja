import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Persona } from '../../../entities/persona';
import { Sistema } from '../../../entities/sistema';
import { Usuario } from '../../../entities/usuario';

@Injectable({
  providedIn: 'root'
})
export class LoginService {

  private host=`${environment.host}/oauth/token`;
  private host_recurso=`${environment.host}/api/sistema`;

  _usuario:Usuario;
  private _token:string;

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

  getSistema():Observable<any>{
    if(this.leerCookie('cliente') == null && environment.entorno != 'dev'){
      document.cookie = 'cliente' + "=" + 'app-registrarSistema'+';path=/;SameSite=None; Secure=true';  
      return this.http.get<any>(`${this.host_recurso}/${this.leerCookie('cliente')}`);
    }else{
      return this.http.get<any>(`${this.host_recurso}/${this.leerCookie('cliente')}`);
    }
  }

  login(usuario:Usuario,sistema:Sistema):Observable<any>{
    let params = new URLSearchParams();
    params.set('grant_type','password');
    params.set('username',usuario.usuario);
    params.set('password',usuario.clave);

    let httpHeaders = new HttpHeaders({
      'Content-Type':'application/x-www-form-urlencoded',
      'Authorization':'Basic ' + btoa("ssoadmin" +':'+"n48oS94CbEt5cLdzjK3Bv52K")});


    return this.http.post<any>(this.host, params.toString(), {headers: httpHeaders}).pipe(
      catchError(e=>{
        console.log(e.error.mensaje);

        swal.fire('Error al Ingresar al sistema',e.error.mensaje,'error');
        return throwError(e);
      })
    );
  }

  guardarUsuario(accessToken:string):void{
    let payload = this.obtenerDatosToken(accessToken)
    this._usuario = new Usuario();
    this._usuario.idusuario = payload.idu;
    this._usuario.usuario = payload.Usuario;
    this._usuario.persona = new Persona();
    this._usuario.persona.idpersona = payload.idp;
    this._usuario.persona.foto = payload.foto;
    this._usuario.persona.nombres = payload.Nombres;
    this._usuario.persona.primerApellido = payload.PrimerApellido;
    this._usuario.persona.segundoApellido = payload.SegundoApellido;


    document.cookie = 'usuario' + "=" + JSON.stringify(this._usuario)+';path=/;SameSite=None; Secure=true'; 
  }

  guardarToken(accessToken:string):void{
    this._token = accessToken;
    document.cookie = 'token' + "=" + this._token+';path=/;SameSite=None; Secure=true'; 
  }

  obtenerDatosToken(accessToken:string):any{
    if(accessToken != null){
      return JSON.parse(atob(accessToken.split(".")[1]));
    }
    return null;
  }

  isAuthenticated(): boolean{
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

  logout():void{
    this._token = null;
    this._usuario = null;
    sessionStorage.clear();

    this.clearListCookies();
  }

  hasrole(rol:string): boolean{
    let payload = this.obtenerDatosToken(this.token);

    if(payload.authorities.includes(rol)){
      return true;
    }
    return false;
  }
}
