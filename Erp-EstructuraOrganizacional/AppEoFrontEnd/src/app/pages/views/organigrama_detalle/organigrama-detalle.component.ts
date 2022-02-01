import { Component, OnInit } from '@angular/core';
import { FormControl } from '@angular/forms';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import Swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Cargo } from '../../../entities/cargo';
import { DetalleEscalaSalarial } from '../../../entities/detalleescalasalarial';
import { DireccionAdministrativa } from '../../../entities/direccionadministrativa';
import { Entidad } from '../../../entities/entidad';
import { EscalaSalarial } from '../../../entities/escalasalarial';
import { Organigrama } from '../../../entities/organigrama';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { Puesto } from '../../../entities/puesto';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';
import { CargoService } from '../cargo/cargo.service';
import { DestalleescalasalarialService } from '../detalleescalasalarial/destalleescalasalarial.service';
import { DireccionAdministrativaService } from '../direcciones_administrativas/direccion-administrativa.service';
import { EscalasalarialService } from '../escalasalarial/escalasalarial.service';
import { OrganigramaService } from '../organigrama/organigrama.service';
import { PuestoService } from '../puesto/puesto.service';
import { UnidadOrganizacionalService } from '../unidad_organizacional/unidadorganizacional.service';
import { OrganigramaDetalleService } from './organigrama-detalle.service';

@Component({
  selector: "app-organigrama-detalle",
  templateUrl: "./organigrama-detalle.component.html",
  styleUrls: ['../../../components/paginador/paginador.component.css']
})
export class OrganigramaDetalleComponent implements OnInit {  
  entidad: Entidad;
  direccionesAdministrativas: DireccionAdministrativa[];
  direccionAdministrativa: DireccionAdministrativa;
  ddireccionAdministrativa: DireccionAdministrativa;
  unidadesOrganizacionales: UnidadOrganizacional[];
  unidadOrganizacional: UnidadOrganizacional;
  dunidadOrganizacional: UnidadOrganizacional;
  organigramas: Organigrama[];
  organigrama: Organigrama;
  organigramasDetalles: OrganigramaDetalle[];
  organigramaDetalle: OrganigramaDetalle;
  modalOptions: NgbModalOptions;
  total: number;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "ORGANIGRAMA DETALLE";
  cabecera: String;
  cargos: Cargo[];
  cargo: Cargo;
  puestos: Puesto[];
  puesto: Puesto;
  mostrarBotonNuevo: boolean = false;      
  estadoBoton: Boolean;
  startDate = new FormControl(new Date());
  endDate = new FormControl(new Date());
  nombreEntidad: String;
  escalaSalariales: EscalaSalarial[];
  detalleEscalaSalariales: DetalleEscalaSalarial[];
  escalaSalarial: EscalaSalarial;
  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(
    private ngModal: NgbModal,
    private organigramaDetService: OrganigramaDetalleService,    
    private daService: DireccionAdministrativaService,
    private uoService: UnidadOrganizacionalService,
    private organigramaService: OrganigramaService,    
    private cargoService: CargoService,
    private puestoService: PuestoService,
    private paginadorService: PaginadorService,
    private escalaSalarialService: EscalasalarialService,
    private destalleescalasalarialService: DestalleescalasalarialService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {    
    this.getAllCargos();
    this.getAllPuestos();
    this.getAllOrganigrama();
  }

  getAllOrganigrama() {
    this.organigramaService.getAllOrganigrama().subscribe((response) => {      
      this.organigramasDetalles = null;      
      this.organigramas = response;
    });
  }
  //Funcion que Obtiene la lista de Cargos
  getAllCargos() {
    this.cargoService.getAllCargos().subscribe((response) => {
      this.cargos = response;
    });
  }
  //Funcion que Obtiene la lista de Puestos
  getAllPuestos() {
    this.puestoService.getAllPuestos().subscribe((response) => {
      this.puestos = response;
    });
  }
  //Funcion que Obtiene el nombre de la Entidad
  getNombreEntidad(organigrama) {    
    this.organigramasDetalles = null;
    this.direccionesAdministrativas = null;
    this.unidadesOrganizacionales = null;
    this.mostrarBotonNuevo = false;
    this.nombreEntidad = organigrama.entidad.descripcion;    
    this.getAllDasByEntidad(organigrama.entidad);
  }
  //Funcion que Obtiene la listas de Direcciones Administrativas por Entidad
  getAllDasByEntidad(entidad) {
    if (entidad !== undefined && entidad.length != 0) {
      this.daService.getListaDaByEntidad(entidad).subscribe((response) => {
        this.direccionesAdministrativas = response;
        if (this.direccionesAdministrativas.length == 0) {
          this.direccionesAdministrativas = undefined;
          this.unidadesOrganizacionales = undefined;
          this.getAllUnidadOrgByDa(undefined);
        }
      });
    } else {
      this.direccionesAdministrativas = undefined;
      this.getAllUnidadOrgByDa(undefined);
    }
  }
  //Funcion que Obtiene la lista de Unidades Organizacionales por Direccion Administrativa
  getAllUnidadOrgByDa(direccionAdministrativa) {
    this.unidadesOrganizacionales = null;
    this.organigramasDetalles = null;
    if (direccionAdministrativa !== undefined) {
      if (
        direccionAdministrativa.unidadOrganizacional !== undefined &&
        direccionAdministrativa.unidadOrganizacional.length !== 0
      ) {
        this.uoService
          .getAllUnidadOrganizacionalByDa(direccionAdministrativa.idda)
          .subscribe((response) => {            
            this.unidadesOrganizacionales = response;
            //this.mostrarBotonNuevo = true;
          });
         } else {
            this.getAllOrganigramaByUnidadOrg(0, undefined, undefined);            
            this.mostrarBotonNuevo = false;
      }
       } else{
          this.getAllOrganigramaByUnidadOrg(0, undefined, undefined);          
          this.mostrarBotonNuevo = false;
    }
  }
  //Funcion que Obtiene una lista de organigrama detalle por Unidad Organizacional
  getAllOrganigramaByUnidadOrg(pagina,organigrama, unidadOrganizacional) {  
    if (unidadOrganizacional !== undefined && unidadOrganizacional !== null) {
      this.cabecera = unidadOrganizacional.descripcion;
      this.organigramaDetService.getAllOrganigramaDetByUnidadOrg(pagina, organigrama, unidadOrganizacional)
        .subscribe((response) => {
          this.organigramasDetalles = response.content as OrganigramaDetalle[];
          this.total = this.organigramasDetalles.length;
          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(
            pagina,
            response.totalPages
          );
          this.paginas.reverse();
          if (organigrama.estado == 'BORRADOR'){
            this.mostrarBotonNuevo = true;
          };
        });
    } else {
      this.organigramasDetalles = undefined;
      this.total = 0;
      this.mostrarBotonNuevo = false;
      this.unidadesOrganizacionales = null;
    }
  }
  //Modal para Crear nuevo Registro y para Actualizar
  amOrganigramaDet(
    dorganigramaDet,
    amorganigramaDet,
    cargos,
    puestos,
    unidadorganizacional
  ) {
    this.ngModal.open(amorganigramaDet, this.modalOptions);
    this.escalaSalarial = null;
    this.escalaSalariales = [];
    this.getAllEscalaSalarialVigente();
    if (dorganigramaDet !== undefined) {
      this.escalaSalarial = dorganigramaDet.detalleEscalaSalarial.escalaSalarial;
      this.getDetalleEscalaSalarialDisponible(this.escalaSalarial);
      this.organigramaDetalle = dorganigramaDet;
      console.log(this.organigramaDetalle);
      this.titulo = "Edicion de Organigrama Detalle";
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Organigrama Detalle";
      this.organigramaDetalle = new OrganigramaDetalle();
      this.nuevo = true;
      this.cargos = cargos;
      this.puestos = puestos;
      this.unidadOrganizacional = unidadorganizacional;
    }
  }
  //Creacion de un registro
  create(): void {    
    if ( this.mostrarBotonNuevo == true){
      this.mostrarBotonNuevo = false;      
      this.organigramaDetalle.estado = 'BORRADOR';
      this.organigramaDetalle.organigrama = this.organigrama;
      this.organigramaDetalle.unidadorganizacional = this.unidadOrganizacional as UnidadOrganizacional;            
      this.organigramaDetService.createOrganigramaDetalle(this.organigramaDetalle)
      .subscribe((response) => {
        this.close();
        this.getAllOrganigramaByUnidadOrg(0,this.organigrama,this.unidadOrganizacional);        
        Swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.organigramaDetalle.puestos.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.mostrarBotonNuevo = true;
          }
        });
      });
    }
  }
  //Actualizacion de un registro
  update(): void {
    this.organigramaDetService.updateOrganigramaDetalle(this.organigramaDetalle)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getAllOrganigramaByUnidadOrg(0,this.organigrama,this.organigramaDetalle.unidadorganizacional);
      Swal.fire(`Actualizacion`, `<b>${response.organigramaDetalle.idorganigramadetalle}</b> : ${response.mensaje}`, 'success');
    });
  }
  //Borrado logico de un registro
  delete(organigramaDetalle) {
    console.log(organigramaDetalle.idorganigramadetalle);
    Swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
    .then((result) => {
      if (result.value) {
        organigramaDetalle.estadoRegistro = false;
        this.organigramaDetService.updateOrganigramaDetalle(organigramaDetalle)
        .subscribe((response) => {
          this.getAllOrganigramaByUnidadOrg(0,this.organigramaDetalle.organigrama,organigramaDetalle.unidadorganizacional);
          Swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  compararCargo(o1: Cargo, o2: Cargo): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idcargo === o2.idcargo;
  }

  compararPuesto(o1: Puesto, o2: Puesto): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idpuesto === o2.idpuesto;
  }

  compararEscalaSalarial(o1: EscalaSalarial, o2: EscalaSalarial): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idEscalaSalarial === o2.idEscalaSalarial;
  }

  compararDetalleEscalaSalarial(o1: DetalleEscalaSalarial, o2: DetalleEscalaSalarial): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idDetalleEscalaSalarial === o2.idDetalleEscalaSalarial;
  }

  getAllEscalaSalarialVigente() {
    this.detalleEscalaSalariales = [];
    this.escalaSalarialService.getAllEscalaSalarialVigente().subscribe((response) => {
      this.escalaSalariales = response;
    });
  }

  getDetalleEscalaSalarialDisponible(escalaSalarial) {
    this.destalleescalasalarialService.getDetalleEscalaSalarialDisponible(escalaSalarial.idEscalaSalarial).subscribe((response) => {
      this.detalleEscalaSalariales = response;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
