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
  _token:string;

  constructor(private http: HttpClient) { }

  public get usuario():Usuario{
    if(this._usuario != null){
      return this._usuario;
    }else if(this._usuario == null && this.leerCookie('usuario') != null){
      this._usuario = JSON.parse(this.leerCookie('usuario')) as Usuario;
      return this._usuario;
    }
    return new Usuario();
  }

  public get token():string{
    this._token = this.leerCookie('token');
    /*if(this._token != null){
      return this._token;
    }else if(this._token == null && this.leerCookie('token') != null){
      this._token = this.leerCookie('token');
      return this._token;
    }*/
    return this._token;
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
        return this.http.get<any>(`${this.host_recurso}/${this.leerCookie('cliente')}`);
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


    document.cookie = 'usuario' + "=" + JSON.stringify(this._usuario)+';path=/';
    //sessionStorage.setItem('usuario',JSON.stringify(this._usuario));
  }

  guardarToken(accessToken:string):void{
    this._token = accessToken;
    //sessionStorage.setItem('token', accessToken);
    document.cookie = 'token' + "=" + accessToken+';path=/';
  }

  obtenerDatosToken(accessToken:string):any{
    if(accessToken != null){
      return JSON.parse(atob(accessToken.split(".")[1]));
    }
    return null;
  }

  isAuthenticated(): boolean{
    if (this._token!=null) {
     let payload = this.obtenerDatosToken(this.token);
      if (payload != null && payload.user_name && payload.user_name.length>0) {
        return true;
      }  return false;
    }
    else return false;
  }

  logout():void{
    this._token = null;
    this._usuario = null;
    sessionStorage.clear();
    document.cookie.split(";").forEach(function(c) {
      if(c.substr(0,7) != 'cliente'){
        document.cookie = c.replace(/^ +/, "").replace(/=.*/, "=;expires=" + new Date().toUTCString() + ";path=/");    
      }
      });

      window.location.href= this.host +"/",true;
      swal.fire('Login', 'Se ha cerrado la sesion', 'info');
  }

  hasrole(rol:string): boolean{
    let payload = this.obtenerDatosToken(this.token);

    if(payload.authorities.includes(rol)){
      return true;
    }
    return false;
  }
}
