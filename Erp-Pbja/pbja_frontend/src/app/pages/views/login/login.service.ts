import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Usuario } from '../../../entities/usuario';
import { siglaSistema} from '../../../config/constantes';
import { environment } from '../../../../environments/environment';
import swal from 'sweetalert2';


@Injectable({
  providedIn: 'root'
})
export class LoginService {

  _usuario:Usuario;
  private _token:string;
  private _autenticado:Boolean;

  private host_login=`${environment.host_login}`;
  private host_wara=`${environment.host_wara}`;
  private sigla = `${siglaSistema}`;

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
      console.log('no es nulo ' + this._token);
      return this._token;
    }else if(this._token == null && this.leerCookie('token') != null){
      this._token = this.leerCookie('token');
      console.log('Leido ' + this._token);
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

  obtenerDatosToken(accessToken:string):any{
    if(accessToken != null){
      return JSON.parse(atob(accessToken.split(".")[1]));
    }
    return null;
  }

  isAuthenticated(): boolean{
            
      let payload = this.obtenerDatosToken(this.token);
      if (payload != null && payload.user_name && payload.user_name.length>0) {
      //  console.log(true);
        return true;
      } else {
        //console.log(false);
       // window.location.href = host_login;
        return false};  
    
  }

  clearListCookies() {
    document.cookie.split(";").forEach(function(c) {
      if(c.substr(0,7) != 'cliente'){
        document.cookie = c.replace(/^ +/, "").replace(/=.*/ , "=;expires=" + new Date().toUTCString() + ";path=/");    
      }
    });
  }

  deleteCookie(cookiename) {
      var d = new Date();
      d.setDate(d.getDate() - 1);
      var expires = ";expires=" + d;
      var name = cookiename;
      //alert(name);
      var value = "";
      document.cookie = name + "=" + value + expires + "; path=/acc/html";
  }

  logout():void{
    console.log("Ingreso a despedirse");
    
    this._token = null;
    this._usuario = null;
    sessionStorage.clear();

    if(this.leerCookie('usuarioWara') != null ){
      window.location.href= this.host_wara;
    }

    if(this.leerCookie('usuarioWara') == null ){
      window.location.href= this.host_login +"/",true;
    }
    this.clearListCookies();
    swal.fire('Login', 'Se ha cerrado la sesion', 'info');
  }

  hasrole(rol:string): boolean{
    let payload = this.obtenerDatosToken(this.token);
    
    if(payload.authorities.includes(rol)){
      return true;
    }
    return false;
  }

  guardarcliente():void{
    //sessionStorage.setItem('cliente', 'ssoadmin');    
    document.cookie = 'cliente' + "=" + this.sigla+';path=/'; 
  }

  guardarUsuarioWara(tokenwara:string):void{
    let payload = this.obtenerDatosToken(tokenwara).sub[0]
    let usuario = {usuario:payload.UserName,clave:payload.Password,departamento:payload.Departamento};


    document.cookie = 'usuarioWara' + "=" + JSON.stringify(usuario)+';path=/'; 
  }
}
