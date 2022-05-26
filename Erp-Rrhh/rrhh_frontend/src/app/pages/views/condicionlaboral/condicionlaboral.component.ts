import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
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


import { PaginadorService } from '../../../components/paginador/paginador.service';
import { environment } from '../../../../environments/environment';

@Component({
  selector: 'app-condicionlaboral',
  templateUrl: './condicionlaboral.component.html',
  styleUrls: ['../../../components/paginador/paginador.component.css']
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
  fuenteFinanciamiento: FuenteFinanciamiento;
  recindirCondicionLaboral: RecindirCondicionLaboral = new RecindirCondicionLaboral();
  tipoContrato: TipoContrato;
  contrato: Contrato;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;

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
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;

  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  
  /*******Para paginador*******/
	buscar:any;
	paginas: number[];
	botonActivoPaginador:number = 0;
	parametrosBusqueda:object = {};
	/****************************/

  constructor(
    private empleadoService: EmpleadoService, 
    private condicionLaboralService: CondicionlaboralService, 
    private activateRoute: ActivatedRoute, 
    private ngModal: NgbModal, 
    private tipoContratoService: TipocontratoService,
    private fuenteFinanciamientoService: FuentefinanciamientoService, 
    private paginadorService:PaginadorService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
      }
    );

    this.ruta = '/filepersonal';

    this.getAllEntidad();
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      
      this.empleado = response;

      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.agregarParametrosBusquedaPaginador('filePersonal', this.filePersonal, 'getEmpleado', 0, false);
        this.getCondicionLaboral();
      });
    });
  }

  agregarParametrosBusquedaPaginador(clave, valor, disparador, pagina, ejecutarBusqueda){
    if(disparador == "paginador"){
			if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
			  valor = '*';
			}else{
		    valor = this.buscar;
			}
		}else{
			if (valor == null || valor === '' || valor === undefined) {
			  valor = '*';
			}
		}

		if(disparador != "disparador"){	
      this.parametrosBusqueda[clave] = valor;
		}
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if( this.condicionLaboral !== null ) {
        if( this.condicionLaboral.tipo == 'CONTRATO') {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
          .subscribe((response) => {
            this.contratoInformacion = response;
            this.verContrato = true;
            this.verItem = false;
            this.verInactivo = false; 
          });
        } else {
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
    });
  }

  opcionCombos(tipo) {
    this.contratos = [];
    this.plantas = [];
    this.botonNuevoPlanta = false;
    this.botonNuevoContrato = false;
    this.combosNuevoRegistro = false;
    this.direccionAdministrativas = [];
    this.unidadesOrganizacionales = [];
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
    });
  }

  getAllFuenteFinanciamiento() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamiento()
    .subscribe((response) => {
      this.fuenteFinanciamientos = response;
    });
  }

  getContratos(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if(disparador == "paginador"){
			if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
			  valor = '*';
			}else{
			  	valor = this.buscar;
			}
		}else{
			if (valor == null || valor === '' || valor === undefined) {
			  valor = '*';
			}
		}

		if(disparador != "disparador"){	
			this.parametrosBusqueda[clave] = valor;
		}

		if(ejecutarBusqueda == true){
      this.mostrarCombos();
      this.condicionLaboralService.getContratoByTipoContratoAndFilePersonal(pagina, this.parametrosBusqueda)
        .pipe(
          tap(response => {
            (response.content as Contrato[]).forEach(contrato => {});
          })
        ).subscribe(response => {
          this.contratos = response.content as Contrato[];

          this.total = this.contratos.length;

          this.botonActivoPaginador = pagina + 1;
          this.paginas = this.paginadorService.ordenarPaginador(pagina, response.totalPages);
          this.paginas.reverse();
      });
		}
  }

  getCondicionLaboralPlantas() {
    this.mostrarCombos();
    this.condicionLaboralService.getPlantaByFilePersonal(0, this.filePersonal)
      .pipe(
        tap(response => {
          (response.content as Planta[]).forEach(planta => {});
        })
      ).subscribe(response => {
        this.plantas = response.content as Planta[];
        this.total = this.plantas.length;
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

    this.tipoContrato = tipoContrato;
    this.ngModal.open(am, this.modalOptions);
    this.titulo = 'Nuevo Registro';
    this.contrato = new Contrato();
    this.nuevo = true;

    this.getDetalleOrganigrama();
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
      this.getContratos("tipoContrato", this.tipoContrato, "busqueda", 0, true);
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = false;
      swal.fire('Nuevo Registro', `<b>${response.contrato.tipo}</b> : ${response.mensaje}`, 'success');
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
      this.ngModal.dismissAll();
      this.getCondicionLaboral();
      this.getContratos("tipoContrato", this.tipoContrato, "busqueda", 0, true);
      this.botonNuevoPlanta = false;
      this.botonNuevoContrato = true;
      swal.fire('Nuevo Registro', `<b>Contrato</b> : ${response.mensaje}`, 'success');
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

  cargarDatos(contrato) {
    this.organigramaDetalleInformacion = contrato;
    this.verDetalle = true;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
