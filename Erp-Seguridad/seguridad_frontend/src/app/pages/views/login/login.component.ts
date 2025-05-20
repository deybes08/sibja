import { Component, OnInit } from '@angular/core';
import { Usuario } from '../../../entities/usuario';
import swal from 'sweetalert2';
import {Router} from '@angular/router';
import { LoginService } from './login.service';

import pageSettings from '../../../config/page-settings';
import { Sistema } from '../../../entities/sistema';
import { environment } from '../../../../environments/environment';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements OnInit {

    siteKey =environment.recaptchaSiteKey
  recaptchaToken: string | null = null;
  recaptchaError: string | null = null;

  usuario:Usuario

  bg;
  bgList;
  app;
  pageSettings = pageSettings;
  recurso = environment.recurso;
  dsistema: Sistema;
  usuarioWara;
  logo;

  constructor(private loginService: LoginService, private router: Router) { 
    this.pageSettings.pageEmpty = true;
  }

  ngOnDestroy() {
    this.pageSettings.pageEmpty = false;
  }

  ngOnInit() {
    this.usuario=new Usuario();
    this.bg = this.recurso+'img/login-bg/login-bg-16.jpg';
    this.logo = this.recurso+'img/logo/logo.png';
    this.bgList = [
      { 'bg': this.recurso+'img/login-bg/login-bg-23.jpg', active: true },
      { 'bg': this.recurso+'img/login-bg/login-bg-13.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-14.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-15.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-16.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-19.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-20.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-21.jpg' },
      { 'bg': this.recurso+'img/login-bg/login-bg-22.jpg' },
    ];

    if(this.loginService.isAuthenticated()){
      swal.fire('Login', `Hola! ${this.loginService.usuario.usuario} ya estas autenticado!`, 'info');
      this.router.navigate(['home']);
    }
    this.getSistema();
    this.bucleChangeBg(this.bgList);
  }

  bucleChangeBg(listaBg){
    let indiceFondos = 0;
    var temporizador = setInterval(function(){
      document.getElementById("fondo").style.backgroundImage = 'url(' + listaBg[indiceFondos].bg + ')';
      indiceFondos = indiceFondos + 1;
      if(indiceFondos == listaBg.length){
        indiceFondos = 0;
      }
    }, 4000);
  }

  changeBg(list){
    this.bg = list.bg;
    list.active = true;

    for (let bList of this.bgList) {
			if (bList != list) {
				bList.active = false;
			}
		}
  }

  getSistema() {
    this.loginService.getSistema()
      .subscribe((response) => {
        this.dsistema = response.sistema;
      })
  }


  login():void {
    if(this.usuario.usuario == null || this.usuario.clave == null){
      swal.fire('Error Login', 'Usuario y Contraseñas Vacias', 'error')
      return;
    }

    this.loginService.login(this.usuario,this.dsistema)
    .subscribe((response)=>{

      this.loginService.guardarUsuario(response.access_token);
      this.loginService.guardarToken(response.access_token);

      let usuario = this.loginService.usuario;

     // window.location.href= "http://"+ this.dsistema.registeredRedirectUri+"/",true;
     
   if (this.recaptchaToken) {
     
      
          window.location.href= "http://"+ this.dsistema.registeredRedirectUri+"/",true;
      window.location.href= "http://"+ this.dsistema.registeredRedirectUri+"/",true;

      swal.fire('Ingreso!',`Hola! ${usuario.usuario}, has iniciado sesión con éxito! `, 'success');
    } else {
     // alert('Por favor completa todos los campos y el reCAPTCHA.');
     this.recaptchaError = 'Por favor, completa el reCAPTCHA antes de continuar.';
    return;
    }

      swal.fire('Ingreso!',`Hola! ${usuario.usuario}, has iniciado sesión con éxito! `, 'success');
    },error =>{
      if(error.status == 400){
        swal.fire('Error Login', 'Usuario o Clave incorrectas!', 'error');
      }
    });
  }

  onRecaptchaResolved(token: string) {
   // this.recaptchaToken = token;
    //console.log('Token reCAPTCHA:', token);
      if (token) {
    this.recaptchaToken = token;
    this.recaptchaError = null; // Limpiar error si se resolvió bien
  } else {
    this.recaptchaToken = null;
    this.recaptchaError = 'Verificación reCAPTCHA fallida. Inténtalo de nuevo.';
  }
  }
}