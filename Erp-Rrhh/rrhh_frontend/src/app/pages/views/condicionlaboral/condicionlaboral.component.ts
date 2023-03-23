import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import {delay, finalize, tap} from 'rxjs/operators';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { Contrato } from '../../../entities/contrato';
import { DireccionAdministrativa } from '../../../entities/direccionadministrativa';
import { Empleado } from '../../../entities/empleado';
import { Entidad } from '../../../entities/entidad';
import { FilePersonal } from '../../../entities/filepersonal';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { TipoContrato } from '../../../entities/tipocontrato';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';
import { EmpleadoService } from '../empleado/empleado.service';
import { FuentefinanciamientoService } from '../fuentefinanciamiento/fuentefinanciamiento.service';
import { TipocontratoService } from '../tipocontrato/tipocontrato.service';
import { CondicionlaboralService } from './condicionlaboral.service';
import swal from 'sweetalert2';
import { RecindirCondicionLaboral } from '../../../entities/recindircondicionlaboral';
import { Planta } from '../../../entities/planta';

import { environment } from '../../../../environments/environment';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { Infraestructura } from '../../../entities/infraestructura';
import { PisoService } from '../piso/piso.service';
import { Piso } from '../../../entities/piso';
import { OficinaService } from '../oficina/oficina.service';
import { Oficina } from '../../../entities/oficina';
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo} from '../experiencia-laboral/CalculosUploadFile';
import {HttpEventType} from '@angular/common/http';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';
import { Adenda } from '../../../entities/Adenda';
import { TipoAdenda } from '../../../entities/TipoAdenda';
import { TipoAdendaService } from '../tipo-adenda/tipo-adenda.service';
import { AdendaService } from '../adenda/adenda.service';

@Component({
  selector: 'app-condicionlaboral',
  templateUrl: './condicionlaboral.component.html',
  styleUrls: ['condicionlaboral.component.css']
})
export class CondicionlaboralComponent implements OnInit {

  empleado: Empleado = new Empleado;
  filePersonal: FilePersonal;
  condicionLaboral: CondicionLaboral;
  contratos: Contrato[];
  plantas: Planta[];
  planta: Planta;
  entidades: Entidad[];
  direccionAdministrativas: DireccionAdministrativa[];
  unidadesOrganizacionales: UnidadOrganizacional[];
  unidadOrganizacional: UnidadOrganizacional;
  organigramaDetalles: OrganigramaDetalle[];
  organigramaDetalleInformacion: OrganigramaDetalle;
  organigramaDetalle: OrganigramaDetalle;
  fuenteFinanciamiento: FuenteFinanciamiento;
  recindirCondicionLaboral: RecindirCondicionLaboral = new RecindirCondicionLaboral();
  tipoContrato: TipoContrato;
  contrato: Contrato;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;
  infraestructuras: Infraestructura[];
  infraestructura: Infraestructura;
  pisos: Piso[];
  piso: Piso;
  oficinas: Oficina[];
  adenda: Adenda;
  adendas: Adenda[];
  tipoAdenda: TipoAdenda;
  tipoAdendas: TipoAdenda[];

  modalOptions: NgbModalOptions;

  ruta: string;
  tituloPanel: string = "CONDICION LABORAL";
  botonNuevoPlanta: boolean;
  botonNuevoContrato: boolean;
  combosNuevoRegistro: boolean;
  fuenteFinanciamientos: FuenteFinanciamiento[];
  tipoContratos: TipoContrato[];
  btnRecindirContrato: boolean;
  btnRecindirPlanta: boolean;
  nuevo: boolean;
  titulo: string;
  total: number;
  tipo: string;
  verDetalle: Boolean = false;
  verDetalleEditar: Boolean = false;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  detalleOrg; OrganigramaDetalle;

  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  tipoEmpleado: string;
  rutaCondicionLaboral = '/condicionlaboral';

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

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idCondicionLaboral: number;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  rutaArchivoscondicionLaboral = '/gestorarchivoscondicion';
  cargando: boolean;

  opciones: Opciones[];

  verLista: Boolean = true;
  verRegistro: Boolean = false;
  verBaja: Boolean = false;

  constructor(
      private empleadoService: EmpleadoService,
      private condicionLaboralService: CondicionlaboralService,
      private activateRoute: ActivatedRoute,
      private ngModal: NgbModal,
      private tipoContratoService: TipocontratoService,
      private fuenteFinanciamientoService: FuentefinanciamientoService,
      private infraestructuraService: InfraestructuraService,
      private pisoService: PisoService,
      private oficinaService: OficinaService,
      private tipoAdendaService: TipoAdendaService,
      private adendaService: AdendaService
    ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg',
      centered: true
    };
    this.modalUploadOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
        this.tipoEmpleado = params.tipo;
      }
    );

    this.ruta = '/filepersonal';

    this.getAllEntidad();
    this.getInfraestrurasActivos();
    this.opciones = [
      {nombre: 'CONDICION LABORAL', ruta: this.rutaCondicionLaboral, activo: true},
      {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivoscondicionLaboral, activo: false}
    ];

  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getCondicionLaboral();
      });
    });
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if( this.condicionLaboral !== null ) {
        if( this.condicionLaboral.tipo == 'CONTRATO') {

          this.tipo = 'contrato';

          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
          .subscribe((response) => {
            this.contratoInformacion = response;
            this.verContrato = true;
            this.verItem = false;
            this.verInactivo = false;
          });
        } else {
          this.tipo = 'planta';

          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
          .subscribe((response) => {
            this.plantaInformacion = response;

            this.condicionLaboralService.getDetalleOrganigramaById(this.plantaInformacion.organigramaDetalle.idorganigramadetalle)
            .subscribe((response) => {
              this.itemInformacion = response;
              this.verContrato = false;
              this.verItem = true;
              this.verInactivo = false;
            });
          });
        }
      } else {
        this.verContrato = false;
        this.verItem = false;
        this.verInactivo = true;
      }

      this.opcionCombos(this.tipo);

    });
  }

  opcionCombos(tipo) {
    this.entidades = [];
    this.contratos = [];
    this.plantas = [];
    this.botonNuevoPlanta = false;
    this.botonNuevoContrato = false;
    this.combosNuevoRegistro = false;
    this.direccionAdministrativas = [];
    this.unidadesOrganizacionales = [];
    this.getAllEntidad();
    if (tipo === 'planta') {
      this.getCondicionLaboralPlantas();
      this.mostrarCombos();
    } else {
      this.tipoContratos = [];
      this.getAllTipoContrato();
    }
  }

  getAllTipoContrato() {
    this.tipoContratoService.getAllTipoContrato()
    .subscribe((response) => {
      this.tipoContratos = response;
      this.tipoContrato = this.tipoContratos[0];
      this.getContratos();
    });
  }

  getAllFuenteFinanciamiento() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamiento()
    .subscribe((response) => {
      this.fuenteFinanciamientos = response;
    });
  }

  getContratos() {
    this.mostrarCombos();

    this.condicionLaboralService.getContratoByTipoContratoAndFilePersonal(
      this.tipoContrato,
      this.filePersonal,
      this.pagina)
      .pipe(
        tap(response => {
          (response.content as Contrato[]).forEach(contrato => {});
        })
      ).subscribe(response => {
        this.contratos = response.content as Contrato[];

        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
    });
  }

  getCondicionLaboralPlantas() {
    this.mostrarCombos();
    this.condicionLaboralService.getPlantaByFilePersonal(this.pagina, this.filePersonal)
      .pipe(
        tap(response => {
          (response.content as Planta[]).forEach(planta => {});
        })
      ).subscribe(response => {

        this.plantas = response.content as Planta[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  getAllEntidad() {
    this.condicionLaboralService.getAllEntidad()
    .subscribe((response) => {
      this.entidades = response;
    });
  }

  getAllDasByEntidad(entidad){
    this.direccionAdministrativas = [];
    this.unidadesOrganizacionales = [];
    this.botonNuevoPlanta = false;
    this.botonNuevoContrato = false;
    this.condicionLaboralService.getListaDaByEntidad(entidad)
    .subscribe((response) => {
      this.direccionAdministrativas = response;
    })
  }

  getAllUnidadOrganizacionalByDa(direcAdministrativa){
    this.unidadesOrganizacionales = [];
    this.botonNuevoPlanta = false;
    this.botonNuevoContrato = false;
    this.condicionLaboralService.getAllUnidadOrganizacionalByDa(direcAdministrativa.idda)
    .subscribe((response) => {
      this.unidadesOrganizacionales = response;
    })
  }

  mostrarCombos() {
    if (this.condicionLaboral === null) {
      this.combosNuevoRegistro = true;
    } else {
      this.combosNuevoRegistro = false;
    }
  }

  validarBotones (tipo, unidadOrganizacional) {
    if(tipo=="planta"){
      this.botonNuevoPlanta = true;
      this.botonNuevoContrato = false;
    }else{
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = true;
    }

    this.unidadOrganizacional = unidadOrganizacional;
    this.tipo = tipo;
  }

  amPlanta (planta, amplanta) {
    this.ngModal.open(amplanta, this.modalOptions);
    this.titulo = 'Nuevo Registro';
    this.planta = new Planta();
    this.nuevo = true;

    this.getDetalleOrganigrama();
  }

  amContrato (contrato, tipoContrato, am) {

    console.log('esta..');

    if(contrato==undefined){

      this.infraestructura = this.unidadOrganizacional.infraestructura;
      this.piso = undefined;

      this.tipoContrato = tipoContrato;
      this.ngModal.open(am, this.modalOptions);
      this.titulo = 'Nuevo Contrato';
      this.contrato = new Contrato();
      this.contrato.organigramaDetalle = undefined;
      this.nuevo = true;

      this.getDetalleOrganigrama();
      this.getAllPiso();
    }else{

      this.tipoContrato = tipoContrato;
      this.ngModal.open(am, this.modalOptions);
      this.titulo = 'Editar Contrato';
      this.nuevo = false;

      this.unidadOrganizacional = contrato.organigramaDetalle.unidadorganizacional;
      this.getDetalleOrganigrama();

      this.contrato = contrato;
      this.infraestructura = contrato.oficina.piso.infraestructura;
      this.piso = contrato.oficina.piso;

      this.getAllPiso();

      this.condicionLaboralService.getDetalleOrganigramaById(contrato.organigramaDetalle.idorganigramadetalle)
        .subscribe((response) => {
          this.detalleOrg = response;
          this.verDetalleEditar = true;
        });

    }

  }


  getDetalleOrganigrama() {

    if ( this.tipo === 'planta' ) {
      this.condicionLaboralService.getDetalleOrganigramaItem(this.unidadOrganizacional)
      .subscribe((response) => {
        this.organigramaDetalles = response;
      })
    } else {
      this.condicionLaboralService.getDetalleOrganigramaEventual(this.unidadOrganizacional)
      .subscribe((response) => {
        this.organigramaDetalles = response;
      })
    }

  }

  createContrato(): void {
    this.contrato.tipoContrato = this.tipoContrato;
    this.contrato.filePersonal = this.filePersonal;
    this.contrato.tipo = 'CONTRATO';
    this.contrato.estado = true;

    this.condicionLaboralService.createContrato(this.contrato)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getCondicionLaboral();
      this.getContratos();
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = false;
      swal.fire('Nuevo Registro', `<b>${response.contrato.tipo}</b> : ${response.mensaje}`, 'success');
      this.getCondicionLaboral();
    });
  }

  editContrato(): void {
    this.contrato.tipoContrato = this.tipoContrato;
    this.contrato.filePersonal = this.filePersonal;
    this.contrato.tipo = 'CONTRATO';
    this.contrato.estado = true;

    this.condicionLaboralService.editContrato(this.contrato)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getCondicionLaboral();
      this.getContratos();
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = false;
      swal.fire('Registro Editado', `<b>${response.contrato.tipo}</b> : ${response.mensaje}`, 'success');
      this.getCondicionLaboral();
    });
  }

  createPlanta(): void {
    this.planta.filePersonal = this.filePersonal;
    this.planta.tipo = 'PLANTA';
    this.planta.estado = true;

    this.condicionLaboralService.createPlanta(this.planta)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getCondicionLaboral();
      this.getCondicionLaboralPlantas();
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = false;
      swal.fire('Nuevo Registro', `<b>${response.planta.tipo}</b> : ${response.mensaje}`, 'success');
      this.getCondicionLaboral();
    });
  }

  amRecindir (amrecindir, tipo) {
    this.ngModal.open(amrecindir, this.modalOptions);
    this.titulo = 'Recindir Condicion Laboral';
    if (tipo === 'contrato') {
      this.btnRecindirContrato = true;
      this.btnRecindirPlanta = false;
    } else {
      this.btnRecindirContrato = false;
      this.btnRecindirPlanta = true;
    }

    this.getCondicionLaboral();
  }

  createRecindirCondicionLaboralContrato(): void {
    this.recindirCondicionLaboral.condicionlaboral = this.condicionLaboral;
    this.condicionLaboralService.createRecindirCondicionLaboral(this.recindirCondicionLaboral)
    .subscribe((response) => {
      if(response.status == 201) {
        this.ngModal.dismissAll();
        this.getCondicionLaboral();
        this.getContratos();
        this.botonNuevoPlanta = false;
        this.botonNuevoContrato = true;
        swal.fire('Se registro la', `<b>Adenda</b> : ${response.mensaje}`, 'success');
      } else if( response.status == 406) {
        swal.fire('Alerta', response.mensaje, 'warning');
      } else {
        swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
      }
    });
  }

  createRecindirCondicionLaboralPlanta(): void {
    this.recindirCondicionLaboral.condicionlaboral = this.condicionLaboral;
    this.condicionLaboralService.createRecindirCondicionLaboralPlanta(this.recindirCondicionLaboral)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getCondicionLaboral();
      this.getCondicionLaboralPlantas();
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = true;
      swal.fire('Nuevo Registro', `<b>Contrato</b> : ${response.mensaje}`, 'success');
    });
  }

  getInfraestrurasActivos() {
    this.infraestructuraService.getAllInfraestructuraActivos()
    .subscribe((response) => {
      this.infraestructuras = response;

    })
  }

  getAllPiso() {
    this.pisoService.getAllPiso(this.infraestructura)
    .subscribe((response) => {
      this.pisos = response;
      this.piso = this.pisos[0];
      this.getAllOficina();
    });
  }

  getAllOficina() {
    this.oficinaService.getAllOficinasByPiso(this.piso)
    .subscribe((response) => {
      this.oficinas = response;
    });
  }

  cargarDatos(contrato) {
    this.organigramaDetalleInformacion = contrato;
    this.verDetalle = true;
  }

  cambioPaginaContrato(event) {
    this.pagina = event-1;
    this.getAllTipoContrato();
  };

  cambioPaginaPlanta(event) {
    this.pagina = event-1;
    this.getCondicionLaboralPlantas();
  };

  close(): void {
    this.ngModal.dismissAll();
  }

  compararInfraestructura(o1: Infraestructura, o2: Infraestructura): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInfraestructura === o2.idInfraestructura;
  }

  compararPiso(o1: Piso, o2: Piso): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPiso === o2.idPiso;
  }

  compararOficina(o1: Oficina, o2: Oficina): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idOficina === o2.idOficina;
  }

  compararItem(o1: OrganigramaDetalle, o2: OrganigramaDetalle): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idorganigramadetalle === o2.idorganigramadetalle;
  }

  /****** METODOS PARA CARGA DE ARCHIVOS ******/
  modalUpload (condicionLaboral: CondicionLaboral, subirArchivo) {
    console.log('Condicion', condicionLaboral);
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.idCondicionLaboral =  condicionLaboral.idCondicionLaboral;
    this.archivos = [];
    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
  }

  seleccionarArchivo(event) {
    this.smsArchivoNoValido = '';
    const reader = new FileReader();
    if (event.target.files && event.target.files.length) {
      if (!validarTipoArchivo(event.target.files[0])) {
        this.smsArchivoNoValido = 'El tipo de archivo no esta permitido';
        // return;
      }
      const { name, size, type } = event.target.files[0];
      const [file] = event.target.files;
      reader.readAsDataURL(file);
      reader.onload = () => {
        this.archivos.push({
          nombre: name,
          tamanio: getTamanioArchivo(size) + ' ' + getArchivoTamanioUnidad(size),
          tipo: type,
          progreso: 0,
          img: this.smsArchivoNoValido.length > 0 ? '' :  reader.result as string,
          archivo: event.target.files[0],
          error: this.smsArchivoNoValido
        });
      };
    }
  }

  iniciarCarga() {
    this.cargando = true;
    this.estaDesabilitado = true;
    this.condicionLaboralService.subirRespaldo(this.archivos[0].archivo, this.idCondicionLaboral).pipe(
      delay(2000),
      finalize(() => {
        // Do some work after complete...
        this.cargando = false;
        // this.archivos = [];
        // this.idExperienciaLaboral = null;
        // this.progreso = 0;
        // this.getBuscarExperienciaLaboral();
      })
    )
      .subscribe((event) => {
        if (event.type === HttpEventType.UploadProgress) {
          this.progreso = Math.round((event.loaded / event.total) * 100);
        } else if (event.type === HttpEventType.Response) {
          const response: any = event.body;
          // this.ngModal.dismissAll();
          swal.fire(
            'El archivo se subio correctamente',
            `<b>mensaje</b> : ${response.mensaje}`,
            'success'
          ).then(() => this.ngModal.dismissAll());
        }
      });
  }
  cancelarCarga(index: number) {
    this.archivos.splice(index, 1);
    this.progreso = 0;
    this.smsArchivoNoValido = '';
  }

  cancelarTodasLasCargas() {
    this.archivos.splice(0, this.archivos.length);
    this.smsArchivoNoValido = '';
  }

  obtenerCoordinacion(){
    this.infraestructura = this.unidadOrganizacional.infraestructura;
  }

  addAdenda (contrato, addAdendaM) {
    this.contrato = contrato;
    this.adenda = new Adenda();
    this.nuevo = true;
    this.ngModal.open(addAdendaM, this.modalOptions);
    this.titulo = 'Nuevo Registro';
    this.getAllTipoAdendasActivos();
    this.getAllAdendas();
  }

  amAdenda(adenda) {
    this.adendaService.getAllAdendasActivosByContrato(this.contrato)
    .subscribe((response) => {
      if(response.length > 0) {
        swal.fire('Alerta', 'no es posible realizar un nuevo registro, por que tiene una adenda activa', 'warning');
      } else {
        this.verRegistro = true;
        this.verLista = false;
        this.verBaja = false;
        if( adenda === undefined ) {
          this.adenda = new Adenda();
        } else {
          this.adenda = adenda;
        }
      }
    });
  }

  getAllTipoAdendasActivos() {
    this.tipoAdendas = [];
    this.tipoAdendaService.getAllTipoAdendaActivos()
    .subscribe((response) => {
      this.tipoAdendas = response;
    })
  }

  compararTipoAdenda(o1: TipoAdenda, o2: TipoAdenda): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  createAdenda(): void {
    this.adenda.contrato = this.contrato;
    this.adendaService.createAdenda(this.adenda)
    .subscribe((response) => {
      this.getContratos();
      this.getAllAdendas();
      this.volver();
      if(response.status == 201) {
        swal.fire('Se registro la', `<b>Adenda</b> : ${response.mensaje}`, 'success');
      } else if( response.status == 406) {
        swal.fire('Alerta', response.mensaje, 'warning');
      } else {
        swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
      }
    });
  }

  getAllAdendas() {
    this.adendaService.getAllAdendasByContrato(this.contrato).subscribe((response) => {
      this.adendas = response;
    });
  }

  volver() {
    this.verLista = true;
    this.verRegistro = false;
    this.verBaja = false;
  }

  volverDeBaja() {
    this.verLista = true;
    this.verRegistro = false;
    this.verBaja = false;
  }

  mBajaAdenda(adenda) {
    this.adenda = adenda;
    this.titulo = 'Rescindir adenda';
    this.verLista = false;
    this.verRegistro = false;
    this.verBaja = true;
  }

  bajaAdenda(): void {
    this.adendaService.bajaAdenda(this.adenda)
    .subscribe((response) => {
      this.volverDeBaja();
      this.getAllAdendas();
      this.getContratos();
      swal.fire('Baja adenda', `<b>${response.adenda.nroContratoAdenda}</b> : ${response.mensaje}`, 'success');
    });
  }
}
