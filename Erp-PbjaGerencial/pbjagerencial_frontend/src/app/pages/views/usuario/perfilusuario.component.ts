import { Component, OnInit } from '@angular/core';
import { Persona } from '../../../entities/persona';
import { UsuarioService } from './usuario.service';
import swal from 'sweetalert2';
import { Usuario } from '../../../entities/usuario';
import { Router } from '@angular/router';
import { UploadService } from '../services/upload/upload.service';
import { environment } from '../../../../environments/environment';
import { HttpEventType } from '@angular/common/http';
import { LoginService } from '../login/login.service';
import { EmpleadoService } from '../services/empleado/empleado.service';
import { Empleado } from '../../../entities/empleado'; 

@Component({
  selector: 'app-perfilusuario',
  templateUrl: './perfilusuario.component.html',
  styles: []
})
export class PerfilusuarioComponent implements OnInit {

  dpersona: Persona = new Persona();
  dusuario: Usuario = new Usuario();
  empleado: Empleado;
  confirmarclave: String;
  fotoSeleccionada: File;
  host=`${environment.host_rrhh}/api/upload/mostrarimagen/`;
  progreso:number=0;
  tituloPanel: String =  "PERFIL DE USUARIO";
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host_rrhh}/image/user.png`;
  password: string;
  clave: string;
  estado: boolean;
  

  constructor(private usuarioService: UsuarioService, private router: Router, private uploadService: UploadService,
      private loginService :LoginService, private empleadoService: EmpleadoService) { }

  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getEmpleado();
    this.rutaImagen = `${environment.host_rrhh}/api/uploads/img/`;
    this.estado = true;
  }

  getEmpleado() {
    this.empleadoService.getEmpleado(this.dusuario.persona.idpersona).subscribe((response) => {
      this.empleado = response;
      this.getPersona();
    });
  }

  getPersona() {
    this.usuarioService.getUsuario(this.dusuario.idusuario)
    .subscribe((response) => {
      this.dusuario = response;
    });
  }

  update(): void {
    if(this.validar_clave(this.clave)){
      if(this.clave == this.password){
        this.updateUsuario();
      }else{
        this.clave = null;
        this.password = null;
        swal.fire('Atencion!', 'Las claves ingresadas no son iguales ', 'warning');
      }
    }else{
      this.clave = null;
      this.password = null;
      swal.fire('Atencion!', 'La Contraseña debe tener 8 caracteres ademas debe contener: mayusculas, minusculas, números y caracteres especiales ', 'warning');
    }
  }

  updateUsuario(): void {
    this.dusuario.clave = this.password;
    this.usuarioService.updateUsuario(this.dusuario)
    .subscribe((response)=> {
      swal.fire('Password Actualizado',`<b>Para el Usuario ${response.usuario.usuario}</b> : ${response.mensaje}`,'success');
      this.estado = false;
    });
  }

  seleccionarFoto(event){
    this.fotoSeleccionada = event.target.files[0];
    this.progreso = 0;
    if(this.fotoSeleccionada.type.indexOf('image')<0){
      swal.fire('Error al selecionar la imagen','El archivo debe ser del tipo imagen','error');
      this.fotoSeleccionada = null;
    }
  }

  subirFoto() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFoto(this.fotoSeleccionada, this.empleado.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.empleado = response.empleado as Empleado;

            this.empleadoService.notificarUpload.emit(this.empleado);
            swal.fire("La foto se ha subido completamente!",response.mensaje,"success");
            this.progreso = 0;
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  validar_clave(contrasenna)
  {
    if(contrasenna.length >= 8)
    {		
      var mayuscula = false;
      var minuscula = false;
      var numero = false;
      var caracter_raro = false;
      
      for(var i = 0;i<contrasenna.length;i++)
      {
        if(contrasenna.charCodeAt(i) >= 65 && contrasenna.charCodeAt(i) <= 90)
        {
          mayuscula = true;
        }
        else if(contrasenna.charCodeAt(i) >= 97 && contrasenna.charCodeAt(i) <= 122)
        {
          minuscula = true;
        }
        else if(contrasenna.charCodeAt(i) >= 48 && contrasenna.charCodeAt(i) <= 57)
        {
          numero = true;
        }
        else
        {
          caracter_raro = true;
        }
      }
      if(mayuscula == true && minuscula == true && caracter_raro == true && numero == true)
      {
        return true;
      }
    }
    return false;
  }
}
