import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';

import { Departamento } from '../../../entities/deparatmento';
import { Permiso } from '../../../entities/permiso';
import { Persona } from '../../../entities/persona';
import { Usuario } from '../../../entities/usuario';
import { UsuarioDepartamento } from '../../../entities/usuarioDepartamento';
import { DepartamentoService } from '../departamento/departamento.service';
import { PermisoService } from '../permiso/permiso.service';
import { UsuarioDepartamentoService } from '../usuario-departamento/usuario-departamento.service';
import { UsuarioService } from '../usuario/usuario.service';

import { ReportesUsuarioService } from '../reportes/reporte-usuario.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

import { PersonaService } from './persona.service';

@Component({
  selector: 'app-persona',
  templateUrl: './persona.component.html'
})
export class PersonaComponent implements OnInit  {

  datos: Persona[];
  dato: Persona = new Persona();
  dpermisoAsignados: Permiso[];
  dpermisoNoAsignados: Permiso[];
  departamentosAsignados: UsuarioDepartamento[];
  departamentosNoAsignados: Departamento[];
  usuarioDepartamento: UsuarioDepartamento = new UsuarioDepartamento();
  us: Usuario = new Usuario();
  usuario: Usuario = new Usuario();

  total: number;
  modalOptions: NgbModalOptions;
  modalOptionsUsuario: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "USUARIOS";
  existe: boolean = true;
  confirmar: string;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

  generos: Object[];
  extension: Object[];

  cargandoReporte: boolean = false;
  reporteUrl: string;
  tituloReporte: string = 'Acta de Compromiso de Usuario';

  constructor(
    private personaService: PersonaService,
    private ngModal: NgbModal,
    private permisoService: PermisoService,
    private usuarioDepartamentoService: UsuarioDepartamentoService,
    private departamentoService: DepartamentoService,
    private reportesUsuarioService: ReportesUsuarioService,
    private usuarioService: UsuarioService
    ) {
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
    this.buscar = '';
    this.getBuscarPersona();
  }

  getBuscarPersona() {

    this.personaService.getAllPersonas(
    this.buscar == '' ? '*' : this.buscar,
    this.pagina)
    .pipe(
      tap(response => {
        (response.content as Persona[]).forEach(personas => {});
      })
    ).subscribe(response => {
      this.datos = response.content as Persona[];
      console.log('Datos:', this.datos);
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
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
      this.us.usuario = (persona.nombres.split(' ')[0]+'.'+persona.primerApellido.replace(/ /g, "")+persona.idpersona).toLowerCase();
      this.us.clave = (persona.nombres.split(' ')[0]+'.'+persona.primerApellido+persona.idpersona).toLowerCase();
      this.existe=false;
    }
  }

  asignacionDepartamento (persona, mDepartamento) {
    this.ngModal.open(mDepartamento, this.modalOptionsUsuario);

    this.us = persona.usuario;
    this.titulo = persona.nombres + ' ' + persona.primerApellido;
    this.cargarDepartamentos();
  }

  cargarDepartamentos() {
    this.getDepartamentosAsignados();
    this.getDepartamentosSinAsignar();
  }

  cargarPermisos() {
    this.getPermisosSinAsignar();
    this.getPermisosAsignados();
  }

  getDepartamentosSinAsignar() {
    this.departamentoService.getDepartamentosNoAsignados(this.us.idusuario)
    .subscribe((response) => {
      this.departamentosNoAsignados = response;
    });
  }

  getDepartamentosAsignados() {
    this.usuarioDepartamentoService.getDepartamentosAsignados(this.us.idusuario)
    .subscribe((response) => {
      this.departamentosAsignados = response;
    });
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

  asignarUsuarioDepartamento(departamento):void{

    this.usuarioDepartamento.departamento = departamento;
    this.usuarioDepartamento.usuario = this.us;
    this.usuarioDepartamento.baseTrabajo = false;

    this.usuarioDepartamentoService.createUsuarioDepartamento(this.usuarioDepartamento)
    .subscribe((response) => {
      swal.fire('Asignación', `<b>${departamento.descripcion}</b> : ${response.mensaje}`, 'success');
      this.cargarDepartamentos();
    });
  }

  eliminarUsuarioDepartamento(usuarioDepartamento):void{
    this.usuarioDepartamentoService.deleteUsuarioDepartamento(usuarioDepartamento.idUsuarioDepartamento)
    .subscribe((response) => {
      swal.fire('Se quito las asignación', `<b>${usuarioDepartamento.departamento.descripcion}</b> : ${response.mensaje}`, 'success');
      this.cargarDepartamentos();
    });
  }

createUsuario(): void {
  this.us.persona = this.dato;
  this.us.activo = true;
  this.personaService.createUsuario(this.us)
  .subscribe((response) => {
    this.us = response.usuario;
    this.nuevo = false;
    swal.fire('Usuario Creado', `<b>${response.usuario.usuario}</b> : <b> Proceda a Asignar premisos al usuario</b>`, 'success');
    this.cargarPermisos();
  this.getBuscarPersona();
  });
}

  updateUsuarioPermiso(): void {
    this.personaService.updateUsuarioPermiso(this.us)
    .subscribe((response) => {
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

  asignarDepartamentoTrabajo(usuarioDepartamento) {
    this.usuarioDepartamentoService.getUsuarioDepartamentoBaseTrabajoTrue(this.us.idusuario)
    .subscribe((response) => {
      if( response ) {
        swal.fire('Alerta!!', `Ya existe un registro activo del lugar de trabajo.`, 'warning');
      } else {
        usuarioDepartamento.baseTrabajo = true;
        this.usuarioDepartamentoService.updateUsuarioDepartamento(usuarioDepartamento)
        .subscribe((response) => {
          swal.fire('Exito!!', `Se asigno correctamente`, 'success');
          this.cargarDepartamentos();
        });
      }
    });

  }

  desasiginarDepartamentoTrabajo(usuarioDepartamento) {
    usuarioDepartamento.baseTrabajo = false;
    this.usuarioDepartamentoService.updateUsuarioDepartamento(usuarioDepartamento)
    .subscribe((response) => {
      swal.fire('Exito!!', `Se desasigno correctamente`, 'success');
      this.cargarDepartamentos();
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarPersona();
  };

  close(): void {
    this.ngModal.dismissAll();
  }

  restablecerPasswordUsuario(persona): void {
    this.usuario = persona.usuario;
    swal.fire({
      title: "Estás seguro?",
      text: `¡Desea restablecer el password del usuario: ${this.usuario.usuario}!`,
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: `Si!`,
    }).then((result) => {
      if (result.value) {
        this.usuarioService.restablecerPasswordUsuario(this.usuario)
        .subscribe((response) => {
          this.us = response.usuario;
          swal.fire('Password restablecido:', `<b>Su password es ${this.usuario.usuario}</b>`, 'success');
        });
      }
    });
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

   //-- Reportes de Acta Compromiso Usuario --//

  cargarActaReporte(persona, mPersona) {
    this.dato =persona;
    this.ngModal.open(mPersona, this.modalOptions);
    this.cargandoReporte = true;
    this.deletehijo();
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getImpresionActaUsuario();
  }

  getImpresionActaUsuario() {
    this.reportesUsuarioService.getReporteUsuarioPdf(this.dato.usuario.usuario).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }

}
