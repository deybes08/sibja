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

  usuario:Usuario

  bg;
  bgList;
  app;
  pageSettings = pageSettings;
  recurso = environment.recurso;
  dsistema: Sistema;
  logo;

  constructor(private loginService: LoginService, private router: Router) { 

    this.pageSettings.pageEmpty = true;
  }

  ngOnDestroy() {
    this.pageSettings.pageEmpty = false;
  }

  ngOnInit() {
    this.usuario=new Usuario();
    this.getSistema();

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

    this.bucleChangeBg(this.bgList);

  }

  bucleChangeBg(listaBg):void{
    let indiceFondos = 0;
    var temporizador = setInterval(function(){
      document.getElementById("fondo").style.backgroundImage = 'url(' + listaBg[indiceFondos].bg + ')';
      indiceFondos = indiceFondos + 1;
      if(indiceFondos == listaBg.length){
        indiceFondos = 0;
      }
    }, 4000);
  }

  changeBg(list):void{
    this.bg = list.bg;
    list.active = true;

    for (let bList of this.bgList) {
			if (bList != list) {
				bList.active = false;
			}
		}
  }

  getSistema():void {
    this.loginService.getSistema()
      .subscribe((response) => {
        this.dsistema = response.sistema;

        if(this.loginService.isAuthenticated()){
          swal.fire({
            title: 'Login',
            text: `Hola! ${this.loginService.usuario.usuario} ya estas autenticado(a) en el \n\n Sistema SIBJA!`,
            icon: 'info',
            showCancelButton: false,
            confirmButtonColor: '#00acac',
            cancelButtonColor: '#d33',
            confirmButtonText: 'Ingresar al sistema',
            allowOutsideClick: false
          })
          .then((result) => {
            if (result.value) {
              window.location.href= "http://"+ this.dsistema.registeredRedirectUri+"/",true;
            }
          });          
        }else{
          console.info('info','Se ha cerrado la sesion');
          //swal.fire('Login', 'Se ha cerrado la sesion', 'info');
        }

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
      window.location.href= "http://"+ this.dsistema.registeredRedirectUri+"/",true;

      //swal.fire('Ingreso!',`Hola! ${usuario.usuario}, has iniciado sesión con éxito! `, 'success');
    },error =>{
      if(error.status == 400){
        swal.fire('Error Login', 'Usuario o Clave incorrectas!', 'error');
      }
    });
  }
}
