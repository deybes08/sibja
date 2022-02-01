import { Component, OnInit } from '@angular/core';
import { Persona } from '../../../entities/persona';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { PersonaService } from './persona.service';
import {recurso} from '../../../config/constantes';
import swal from 'sweetalert2';
import { Usuario } from '../../../entities/usuario';
import { RolService } from '../rol/rol.service';
import { Rol } from '../../../entities/rol';
import { Permiso } from '../../../entities/permiso';
import { PermisoService } from '../permiso/permiso.service';
import { ActivatedRoute, CanLoad } from '@angular/router';
import { tap } from 'rxjs/operators';
import { host } from '../../../config/constantes';
import { ThrowStmt } from '@angular/compiler';

@Component({
  selector: 'app-persona',
  templateUrl: './persona.component.html'
})
export class PersonaComponent implements OnInit  {

  datos: Persona[];
  dato: Persona = new Persona();
  total: number;
  modalOptions: NgbModalOptions;
  modalOptionsUsuario: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  us: Usuario = new Usuario();
  roles: Rol[];
  tituloPanel: String = "PERSONAS";
  existe: boolean = true;
  confirmar: string;

  dpermisoAsignados: Permiso[];
  dpermisoNoAsignados: Permiso[];

  paginador: any;
  progreso: number = 0;
  b: any;
  ruta: any;


  generos: Object[];
  extension: Object[];
  buscar;
  constructor(private personaService: PersonaService, private ngModal: NgbModal, private rolService: RolService,
    private permisoService: PermisoService, private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      size: 'xl',
      keyboard: false
    };

    this.modalOptionsUsuario = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.ruta = '/persona/page';
    this.getBuscarPersona(this.b);
  }

  getAllPersona() {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = +params.get('page');

      if (this.b != null && this.b != '' ){
        page = 0;
      }
      let nombre = '*';
      this.b = nombre;

      this.personaService.getAllPersonas(page, nombre)
      .pipe(
        tap(response => {
          (response.content as Persona[]).forEach(persona => {});
        })
      ).subscribe(response => {
        this.datos = response.content as Persona[];
        this.total = this.datos.length;
        this.paginador = response;
      });
    });
  }

  getBuscarPersona(nombre) {

    this.activateRoute.paramMap.subscribe ( params => {
      let page = +params.get('page');
      if (nombre!='*'&& this.b!=nombre) {
        page = 0;
      }

      if (nombre == null || nombre === '' || nombre === undefined) {
        nombre = '*';
      }
      this.b = nombre;
      this.personaService.getAllPersonas(page, nombre)
      .pipe(
        tap(response => {
          (response.content as Persona[]).forEach(persona => {});
        })
      ).subscribe(response => {
        this.datos = response.content as Persona[];
        this.total = this.datos.length;
        this.paginador = response;

      });
    });
  }

   amPersona(persona, am) {
    this.ngModal.open(am, this.modalOptions);
    this.generos = [{id: 'M', desc: 'Masculino'}, {id: 'F', desc: 'Femenino'}];
    this.extension = [{id: 'OR', desc: 'Oruro'}, {id: 'LP', desc: 'La Paz'}, {id: 'CBBA', desc: 'Cochabamba'},
    {id: 'SC', desc: 'Santa Cruz'}, {id: 'P', desc: 'Potosi'}, {id: 'CHQ', desc: 'Chuquisaca'},
    {id: 'TJ', desc: 'Tarija'}, {id: 'PD', desc: 'Pando'}, {id: 'BN', desc: 'Beni'}];


    if (persona !== undefined) {
      this.titulo = 'Edicion de Registro';
      this.dato = persona;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo de Registro';
      this.dato = new Persona();
      this.nuevo = true;
    }
  }

  create(form): void {
    this.personaService.createPersona(this.dato)
    .subscribe((response) => {
        this.getAllPersona();
        this.ngModal.dismissAll();
        swal.fire('Creado', `<b>${response.persona.nombres}</b> : ${response.mensaje}`, 'success');
    });

  }

  update(): void {
    this.personaService.updatePersona(this.dato)
    .subscribe((response) => {
        this.getAllPersona();
        this.ngModal.dismissAll();
        swal.fire('Actualización', `<b>${response.persona.nombres}</b> : ${response.mensaje}`, 'success');
    });
  }

  /*creacion de usuarios*/

  amUsuario (persona, amusuario) {
    this.ngModal.open(amusuario, this.modalOptionsUsuario);
    if (persona.usuario != null) {
      this.us = persona.usuario;
      this.titulo = persona.nombres + ' ' + persona.primerApellido;
      this.nuevo = false;
      this.cargarPermisos();
      this.existe=true;
    } else {
      this.dato = persona;
      this.titulo = persona.nombres + ' ' + persona.primerApellido;
      this.nuevo = true;
      this.us = new Usuario();
      this.us.usuario = (persona.nombres.split(' ')[0]+'.'+persona.primerApellido+persona.idpersona).toLowerCase();
      this.us.clave = (persona.nombres.split(' ')[0]+'.'+persona.primerApellido+persona.idpersona).toLowerCase();
      this.existe=false;
    }
  }

  cargarPermisos() {
    this.getPermisosSinAsignar();
    this.getPermisosAsignados();
  }

  getPermisosSinAsignar() {
    this.permisoService.getPermisosNoAsignados(this.us.idusuario)
    .subscribe((response) => {
      this.dpermisoNoAsignados = response;
    });
  }

  getPermisosAsignados() {
    this.permisoService.getPermisosAsignados(this.us.idusuario)
    .subscribe((response) => {
      this.dpermisoAsignados = response;
    });
  }

  asignarUsuarioPermiso(permiso):void{
    this.us.permisos.push(permiso);
    this.updateUsuarioPermiso();

  }

  eliminarUsuarioPermiso(permiso):void{
    let indice = this.us.permisos.indexOf(permiso);
    this.us.permisos.splice(indice,1);
    this.updateUsuarioPermiso();
  }

createUsuario(): void {
  this.us.persona = this.dato;
  this.us.activo = true;
  this.personaService.createUsuario(this.us)
  .subscribe((response) => {
    //this.ngModal.dismissAll();
    this.us = response.usuario;
    this.nuevo = false;
    swal.fire('Usuario Creado', `<b>${response.usuario.usuario}</b> : <b> Proceda a Asignar premisos al usuario</b>`, 'success');
    this.cargarPermisos();
  });
    
}

  updateUsuarioPermiso(): void {
    this.personaService.updateUsuarioPermiso(this.us)
    .subscribe((response) => {
      //this.ngModal.dismissAll();
      swal.fire('Actualizacion', `<b>${response.usuario.usuario}</b> : ${response.mensaje}`, 'success');
      this.cargarPermisos();
    });
  }

  updateUsuarioActivo() {
    let mensaje, mensaje1;
    if(this.us.activo===true){
      mensaje = "El Usuario sera dado de Alta!!"
      mensaje1 = "fue dado de Alta!!"
    }else{
      mensaje = "El Usuario sera dado de Baja!!"
      mensaje1 = "fue dado de Baja!!"
    }
    swal.fire({
      title: 'Estás seguro?',
      text: mensaje,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      cancelButtonText: 'No',
      confirmButtonText: 'Si!'
    })
    .then((result) => {
        if (result.value) {
          this.personaService.updateUsuarioActivo(this.us)
        .subscribe((response) => {
          //this.ngModal.dismissAll();
          swal.fire('Usuario', `<b>${this.us.usuario}</b> : ${mensaje1}`, 'warning');
          this.cargarPermisos();
        });
      }else{
        if(this.us.activo===true){
          this.us.activo = false;
        }else{
          this.us.activo = true;
        }
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  reporteRelojesBiometricos(){
    this.personaService.reporteRelojesBiometricos("pdf")
      .subscribe((response)=> {
        const file = new Blob([response],{type:'application/pdf'});
        const fileUrl = URL.createObjectURL(file);
        console.log(fileUrl);
        window.open(fileUrl);
      })
  }

}
