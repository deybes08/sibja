import { Component, OnInit } from '@angular/core';
import { FormControl } from '@angular/forms';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import Swal from 'sweetalert2';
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
import {ParametrosReporteOrgGral} from '../../../parametros/ParametrosReporteOrgGral';
import {LoginService} from '../login/login.service';
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import swal from 'sweetalert2';
import { DepartamentoService } from '../departamento/departamento.service';
import { Departamento } from '../../../entities/Departamento';
import { MunicipioService } from '../municipio/municipio.service';
import { Municipio } from '../../../entities/Municipio';
import { ItemMunicipio } from '../../../entities/ItemMunicipio';

@Component({
  selector: "app-organigrama-detalle",
  templateUrl: "./organigrama-detalle.component.html",
  styleUrls: ['../../../components/paginador/paginador.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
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
  organigramaDetalle: OrganigramaDetalle = new OrganigramaDetalle();
  escalaSalariales: EscalaSalarial[];
  detalleEscalaSalariales: DetalleEscalaSalarial[];
  escalaSalarial: EscalaSalarial;
  cargos: Cargo[];
  cargo: Cargo;
  puestos: Puesto[];
  puesto: Puesto;
  departamentos: Departamento[];
  departamento: Departamento;
  municipios: Municipio[];
  municipio: Municipio = new Municipio();
  itemMunicipios: ItemMunicipio[];
  itemMunicipio: ItemMunicipio;

  modalOptions: NgbModalOptions;
  total: number;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "ORGANIGRAMA DETALLE";
  cabecera: String;
  mostrarBotonNuevo: boolean = false;
  estadoBoton: Boolean;
  startDate = new FormControl(new Date());
  endDate = new FormControl(new Date());
  nombreEntidad: String;
  estadoItem: Boolean;
  habilitarBotonReporteEspecifico: boolean;
  habilitarBotonReporteGeneral: boolean;
  parametrosReporte: ParametrosReporteOrgGral;
  reporteUrl: string;
  nombreReporte: string;
  modalOptionsReporte: NgbModalOptions;
  modalOptionsAsignacion: NgbModalOptions;
  cargando: boolean;
  tipoReporte: string;
  disabledComboDirAdm: boolean;
  disabledComboUniOrg: boolean;
  tituloModal: string;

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

  constructor(
    private ngModal: NgbModal,
    private organigramaDetService: OrganigramaDetalleService,
    private daService: DireccionAdministrativaService,
    private uoService: UnidadOrganizacionalService,
    private organigramaService: OrganigramaService,
    private cargoService: CargoService,
    private puestoService: PuestoService,
    private escalaSalarialService: EscalasalarialService,
    private destalleescalasalarialService: DestalleescalasalarialService,
    private loginService: LoginService,
    private departamentoService: DepartamentoService,
    private municipioService: MunicipioService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
    this.modalOptionsAsignacion = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.getAllCargos();
    this.getAllPuestos();
    this.getAllOrganigrama();

    this.estadoItem = false;
    this.habilitarBotonReporteEspecifico = false;
    this.habilitarBotonReporteGeneral = false;
    this.parametrosReporte = new ParametrosReporteOrgGral();
    this.nombreReporte = 'Reporte Organigrama';
    this.disabledComboDirAdm = true;
    this.disabledComboUniOrg = true;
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
    this.organigramasDetalles = [];
    this.direccionesAdministrativas = [];
    this.unidadesOrganizacionales = [];
    this.mostrarBotonNuevo = false;
    this.nombreEntidad = organigrama.entidad.descripcion;
    this.getAllDasByEntidad(organigrama.entidad);
    this.habilitarBotonReporteGeneral = true;
  }
  //Funcion que Obtiene la listas de Direcciones Administrativas por Entidad
  getAllDasByEntidad(entidad) {
    if (entidad !== undefined && entidad.length != 0) {
      this.daService.getListaDaByEntidad(entidad).subscribe((response) => {
        this.direccionesAdministrativas = response;
        this.ddireccionAdministrativa = response[0];
        this.getAllUnidadOrgByDa(this.ddireccionAdministrativa);
        this.disabledComboDirAdm = false;
        this.disabledComboUniOrg = false;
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
    this.unidadesOrganizacionales = [];
    this.organigramasDetalles = [];
    if (direccionAdministrativa !== undefined) {
      if (
        direccionAdministrativa.unidadOrganizacional !== undefined &&
        direccionAdministrativa.unidadOrganizacional.length !== 0
      ) {
        this.uoService
          .getAllUnidadOrganizacionalByDa(direccionAdministrativa.idda)
          .subscribe((response) => {
            this.dunidadOrganizacional = response[0];
            this.unidadesOrganizacionales = response;
            this.getAllOrganigramaByUnidadOrg();
            //this.mostrarBotonNuevo = true;
          });
        } else {
            this.mostrarBotonNuevo = false;
        }
      } else{
        this.mostrarBotonNuevo = false;
    }
  }

  //Funcion que Obtiene una lista de organigrama detalle por Unidad Organizacional
  getAllOrganigramaByUnidadOrg() {

    this.cabecera = this.dunidadOrganizacional.descripcion;

    if (this.organigrama.estado == 'BORRADOR'){
      this.mostrarBotonNuevo = true;
    };

    this.organigramaDetService.getAllOrganigramaDetByUnidadOrg(this.pagina, this.organigrama, this.dunidadOrganizacional)
    .subscribe((response) => {
      this.organigramasDetalles = response.content as OrganigramaDetalle[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
      this.habilitarBotonReporteEspecifico = true;
    });
  }

  //Modal para Crear nuevo Registro y para Actualizar
  amOrganigramaDet(
    dorganigramaDet,
    amorganigramaDet
  ) {
    this.ngModal.open(amorganigramaDet, this.modalOptions);
    this.escalaSalarial = null;
    this.escalaSalariales = [];

    this.getAllEscalaSalarialVigente();

    if (dorganigramaDet != undefined) {
      this.escalaSalarial = dorganigramaDet.detalleEscalaSalarial.escalaSalarial;

      this.organigramaDetalle = dorganigramaDet;
      this.getDetalleEscalaSalarialDisponible(this.escalaSalarial);

      this.titulo = "Edicion de Organigrama Detalle";
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Organigrama Detalle";
      this.organigramaDetalle = new OrganigramaDetalle();
      this.nuevo = true;
    }
  }

  //Creacion de un registro
  create(): void {
    if ( this.mostrarBotonNuevo == true){
      this.mostrarBotonNuevo = false;
      this.organigramaDetalle.estado = 'BORRADOR';
      this.organigramaDetalle.organigrama = this.organigrama;
      this.organigramaDetalle.unidadorganizacional = this.dunidadOrganizacional;
      console.log('Unidad Organizacional:', this.organigramaDetalle);
      this.organigramaDetService.createOrganigramaDetalle(this.organigramaDetalle)
      .subscribe((response) => {
        this.close();
        this.getAllOrganigramaByUnidadOrg();
        Swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.organigramaDetalle.cargos.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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
      this.getAllOrganigramaByUnidadOrg();
      Swal.fire(`Actualizacion`, `<b>${response.organigramaDetalle.idorganigramadetalle}</b> : ${response.mensaje}`, 'success');
    });
  }
  //Borrado logico de un registro
  delete(organigramaDetalle) {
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
          this.getAllOrganigramaByUnidadOrg();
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

    this.detalleEscalaSalariales = [];

    if (escalaSalarial.eventual) {
      this.estadoItem = true;
    } else {
      if(this.organigramaDetalle.item != undefined && this.organigramaDetalle.item != 'N/C'){
        this.organigramaDetalle.item = this.organigramaDetalle.item;
      } else {
        this.organigramaDetalle.item = '';
      }
      
      this.estadoItem = false;
    }

    this.destalleescalasalarialService.getDetalleEscalaSalarialDisponible(escalaSalarial.idEscalaSalarial).subscribe((response) => {
      this.detalleEscalaSalariales = response;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllOrganigramaByUnidadOrg();
  };

  openModalReporte(idOrganigrama: number, idUnidadOrganizacional: number, tipo: string, tipoReporte: string, reporteOrganigrama) {
    this.cargando = true;
    this.tipoReporte = tipoReporte;
    if (tipo === 'pdf') {
      this.ngModal.open(reporteOrganigrama, this.modalOptionsReporte);
    }
    if (tipoReporte === 'general') {
      this.parametrosReporte.idOrganigrama = idOrganigrama;
      this.getCargarReporteOrgGral(tipo);
    } else {
      this.parametrosReporte.idUnidadOrganizacional = idUnidadOrganizacional;
      this.parametrosReporte.idOrganigrama = idOrganigrama;
      this.getCargarReporteEspecifico(tipo);
    }
  }

  getCargarReporteOrgGral(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this.loginService.usuario.usuario;
    this.organigramaDetService.getReporteOrganigramaGral(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargando = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  getCargarReporteEspecifico(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this.loginService.usuario.usuario;
    this.organigramaDetService.getReporteOrganigramaEspecifico(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargando = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  // reporte excel crudo
  getCargarReporteExcel(tipo: string) {
    this.cargando = true;
    this.parametrosReporte.tipo = tipo;
    if (this.tipoReporte === 'general') {
      this.organigramaDetService.getReporteOrganigramaGralExcel(this.parametrosReporte).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    } else {
      this.organigramaDetService.getReporteOrganigramaEspecificoExcel(this.parametrosReporte).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    }
  }

  visualizarReporte() {
    if (this.parametrosReporte.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametrosReporte.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + this.parametrosReporte.tipo;
      reporte.click();
    }

  }

  //Modal para Crear nuevo Registro y para Actualizar
  asignarMununicipio(
    detalleOrganigrama,
    asignacionMunicipio
  ) {
    this.organigramaDetalle = detalleOrganigrama;
    this.ngModal.open(asignacionMunicipio, this.modalOptionsAsignacion);
    
    this.tituloModal = `Asignacion de municipios al item: ${this.organigramaDetalle.item}`;
    this.getAllDepartamentosActivos();
    this.getMunicipiosAsignados();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
      this.departamento = response[0];
      this.getMunicipiosSinAsignar();
    });
  }

  getMunicipiosSinAsignar() {
    this.municipioService.getMunicipiosSinAsignar(this.departamento.idDepartamento, this.organigramaDetalle.idorganigramadetalle)
    .subscribe((response) => {
      this.municipios = response;
      this.municipio = response[0];
    });
  }

  getMunicipiosAsignados() {
    console.log("IdOrganigramaDetalle:", this.organigramaDetalle);
    this.organigramaDetService.getItemMunicipioAsignadosByDetalleOrganigrama(this.organigramaDetalle.idorganigramadetalle)
    .subscribe((response) => {
      this.itemMunicipios = response;
    });
  }

  createItemMunicipio(): void {

    this.itemMunicipio = new ItemMunicipio();
    this.itemMunicipio.municipio = this.municipio;
    this.itemMunicipio.organigramaDetalle = this.organigramaDetalle;

    this.organigramaDetService.createItemMunicipio(this.itemMunicipio)
    .subscribe((response) => {
      Swal.fire({
        title: 'Nuevo Registro',
        html:
        `<b>${response.itemMunicipio.municipio.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      })
      .then((result) => {
        if (result.value) {
          this.getMunicipiosAsignados();
          this.getMunicipiosSinAsignar();
        }
      });
    });
  }

  deleteItemMunicipio(itemMunicipio) {
    swal.fire({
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
        this.organigramaDetService.deleteItemMunicipio(itemMunicipio.idItemMunicipio)
        .subscribe((response) => {
          swal.fire('Eliminado!', `${response.mensaje}`, 'success')
          .then((result) => {
            if(result.value){
              this.getMunicipiosAsignados();
              this.getMunicipiosSinAsignar();
            }
          });
        })
      }
    });
  }

}
