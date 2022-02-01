import { Component, OnInit } from '@angular/core';
import { Permiso } from '../../../entities/permiso';
import { PermisoService } from './permiso.service';
import swal from 'sweetalert2';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { Sistema } from '../../../entities/sistema';
import { Rol } from '../../../entities/rol';
import { RolService } from '../rol/rol.service';
import { SistemaService } from '../sistema/sistema.service';

@Component({
  selector: 'app-permiso',
  templateUrl: './permiso.component.html',
  styles: []
})
export class PermisoComponent implements OnInit {

  dpermiso: Permiso;
  dpermisos: Permiso[];
  total: number = 0;
  modalOptions:NgbModalOptions;
  modalOptionsPermisoRol:NgbModalOptions;
  titulo:String;
  subTitulo:String;
  nuevo:Boolean;
  tituloPanel: String = "PERMISOS";

  dsistemas: Sistema[];
  dsistema: Sistema;
  drolAsignado: Rol[];
  drolNoAsignado: Rol[];
  estadoBoton: boolean;

  constructor(private permisoService: PermisoService,  private ngModal: NgbModal, private rolService: RolService
               ,private sistemaService:SistemaService ) {
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'lg'
    }

    this.modalOptionsPermisoRol = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'lg'
    }
   }

  ngOnInit() {
    this.getall();
    this.getallSistemas();
    this.estadoBoton = true;
  }

  getall() {
    this.permisoService.getAllPermiso()
      .subscribe((response) => {
        this.dpermisos = response;
        this.total = response.length;
      })
  }
  getallSistemas() {
    this.sistemaService.getAllSistema()
      .subscribe((response) => {
        this.dsistemas = response;
      })
  }

  delete(permiso) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
      .then((result) => {
        if (result.value) {
          this.permisoService.deletePermiso(permiso.idpermiso)
            .subscribe((response) => {
              this.dpermisos = this.dpermisos.filter(dat => dat !== permiso);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amPermiso(permiso,am){
    this.ngModal.open(am,this.modalOptions);

    if(permiso !== undefined){
      this.titulo='Edicion de Permiso';
      this.dpermiso = permiso;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo Permiso';
      this.dpermiso = new Permiso();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true){
      this.estadoBoton = false;
      this.permisoService.createPermiso(this.dpermiso)
      .subscribe((response) => {
        this.close();
        this.getall();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.permiso.nombre}</b>: Se ha creado correctamente en la Base de Datos`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        }); 

      });
    }
    
  }

  update(): void {
    this.permisoService.updatePermiso(this.dpermiso)
    .subscribe((response) => {
      this.getall();
      this.nuevo = true;
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Permiso', `<b>${response.permiso.nombre}</b> : ${response.mensaje}`, 'success');
    });
  }

  close() {
    this.ngModal.dismissAll();
  }

  //aisgnacion de rol a permisos
  amPermisoRol(permiso, modal) {
    this.ngModal.open(modal, this.modalOptionsPermisoRol);
    this.titulo = 'Asignación de Roles a Permiso'
    this.subTitulo = ' (' + permiso.nombre + ')';
    this.dpermiso = permiso;
    this.dsistema = null;
    this.drolAsignado = [];
    this.drolNoAsignado = [];
  }

  cargarRols() {
    this.getRolSinAsignar();
    this.getRolAsignados();
  }

  getRolSinAsignar() {
    this.rolService.getRolNoAsignados(this.dpermiso.idpermiso, this.dsistema.idsistema)
    .subscribe((response) => {
      this.drolNoAsignado = response;
    });
  }

  getRolAsignados() {
    this.rolService.getRolAsignados(this.dpermiso.idpermiso, this.dsistema.idsistema)
    .subscribe((response) => {
      this.drolAsignado = response;
    });
  }

  asignarPermisoRol(rol):void{
      this.dpermiso.rols.push(rol);
      this.permisoService.updatePermiso(this.dpermiso)
      .subscribe((response)=>{
        swal.fire('Rol Asignado Correctamente:', `${response.mensaje}`, 'success');
        this.cargarRols();
      })
  }

  eliminarPermisoRol(rol):void{
    let index = 0;
    let indice = -1;

    this.dpermiso.rols.forEach(function (value) {
      if(value.idrol == rol.idrol){
        indice = index;
      }
      index++;
    });
    
    this.dpermiso.rols.splice(indice,1);
    this.permisoService.updatePermiso(this.dpermiso)
    .subscribe((response)=>{
      swal.fire('Rol Eliminado Correctamente:', `${response.mensaje}`, 'success');
      this.cargarRols();
    })
  }
}
