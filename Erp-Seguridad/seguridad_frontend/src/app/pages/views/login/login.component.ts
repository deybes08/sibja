import { Component, OnInit } from '@angular/core';
import { Usuario } from '../../../entities/usuario';
import swal from 'sweetalert2';
import {Router} from '@angular/router';
import { LoginService } from './login.service';

import pageSettings from '../../../config/page-settings';
import { Sistema } from '../../../entities/sistema';
import { environment } from '../../../../environments/environment';
import { Persona } from '../../../entities/persona';
import { EmpleadoService } from '../services/empleado/empleado.service';
import { SistemaService } from '../services/sistema/sistema.service';
import { CondicionlaboralService } from '../services/condicionlaboral/condicionlaboral.service';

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
  usuarioWara;
  logo;

  constructor(private loginService: LoginService, private router: Router, private empleadoService: EmpleadoService, private sistemaService: SistemaService,
    private condicionlaboralService : CondicionlaboralService) { 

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

      this.guardarUsuario(response.access_token);
      this.loginService.guardarToken(response.access_token);

     let usuario = this.loginService.usuario;
   // window.location.href= "http://"+ this.dsistema.registeredRedirectUri+"/",true;

      swal.fire('Ingreso!',`Hola! ${usuario.usuario}, has iniciado sesión con éxito! `, 'success');
    },error =>{
      if(error.status == 400){
        swal.fire('Error Login', 'Usuario o Clave incorrectas!', 'error');
      }
    });
  }

  guardarUsuario(accessToken:string):void{
    let payload = this.loginService.obtenerDatosToken(accessToken)

    this.usuario=new Usuario();
    this.usuario = new Usuario();
    this.usuario.idusuario = payload.idu;
    this.usuario.usuario = payload.Usuario;
    this.usuario.persona = new Persona();
    this.usuario.persona.idpersona = payload.idp;
    this.usuario.persona.foto = payload.foto;
    this.usuario.persona.nombres = payload.Nombres;
    this.usuario.persona.primerApellido = payload.PrimerApellido;
    this.usuario.persona.segundoApellido = payload.SegundoApellido;

    this.getEmpleado();
    document.cookie = 'usuario' + "=" + JSON.stringify(this.usuario)+';path=/';
  }

  getEmpleado(){
    this.empleadoService.getEmpleado(this.usuario.persona.idpersona).subscribe((response) => {
      this.getCondicionLaboral(response.filePersonal.idFilePersonal);
    })
  }

  getCondicionLaboral(idFilePersonal) {
    this.condicionlaboralService.getCondicionLaboral(idFilePersonal).subscribe((response) => {
      if(response.organigramaDetalle.cargos == undefined){
        this.usuario.tipoPersonal = 'Administrativo';
        this.usuario.oficina = response.oficina.descripcion;
        this.usuario.infraestructura = response.oficina.piso.infraestructura.descripcion;
      }else{
        this.usuario.tipoPersonal = 'Medico';
        this.usuario.oficina = response.organigramaDetalle.cargos.descripcion;
        this.usuario.infraestructura = response.organigramaDetalle.unidadorganizacional.descripcion;
      }
      this.getSistemasUsuario();
    })
  }

  getSistemasUsuario(){
    this.sistemaService.getAllSistemaByUsuario(this.usuario.idusuario).subscribe((response) => {

      for (const [i, sist] of response.entries()) {
        this.usuario.sistemas.push({idsistema:sist.idsistema,
          icono:sist.icono,
          nombre:sist.nombre.substring(7,sist.nombre.length),
          registeredRedirectUri:sist.registeredRedirectUri,
          sigla:sist.sigla})        

          console.log(i)
          if(i == response.length - 1){
            console.log('ingreso',i)
          }
      }
    })
  }
}
