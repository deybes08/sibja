import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';
import { Variable } from '@angular/compiler/src/render3/r3_ast';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params, Router } from '@angular/router';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { formatdatepicker } from '../../../config/constantes';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import { AsignacionTitularSuppv } from '../../../entities/AsignacionTitularSuppv';
import { Beneficiario } from '../../../entities/beneficiario';
import { BeneficiarioCondicion } from '../../../entities/BeneficiarioCondicion';
import { Causa } from '../../../entities/causa.';
import { CausaAutorizacionSubsidio } from '../../../entities/CausaAutorizacionSubsidio';
import { CentroSalud } from '../../../entities/CentroSalud';
import { ControlSubsidio } from '../../../entities/ControlSubsidio';
import { DetalleAutorizacionTitularSubsidio } from '../../../entities/DetalleAutorizacionTitularSubsidio';
import { DetalleCausa } from '../../../entities/DetalleCausa';
import { DetallePaquete } from '../../../entities/detallePaquete';
import { Embarazo } from '../../../entities/Embarazo';
import { Genero } from '../../../entities/genero';
import { Pais } from '../../../entities/Pais';
import { Paquete } from '../../../entities/paquete';
import { PaqueteHabilitado } from '../../../entities/PaqueteHabilitado';
import { Parentesco } from '../../../entities/parentesco';
import { Subsidio } from '../../../entities/Subsidio';
import { SuspencionSubsidio } from '../../../entities/SuspencionSubsidio';
import { TipoArea } from '../../../entities/TipoArea';
import { TipoBeneficiario } from '../../../entities/TipoBeneficiario';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { TipoEmbarazo } from '../../../entities/TipoEmbarazo';
import { Titular } from '../../../entities/titular';
import { CorresponsabilidadSuppv } from '../../../entitiesSecondary/CorresponsabilidadSuppv';
import { ItemSedem } from '../../../entitiesSecondary/itemSedem';
import { MadresSuppvMigracion } from '../../../entitiesSecondary/MadresSuppvMigracion';
import { RespuestaSedem } from '../../../entitiesSecondary/respuestaSedem';
import { RangoFechaPaquete } from '../../../parametros/RangoFechaPaquete';
import { AsignacionCentroSaludService } from '../asignacion-centro-salud/asignacion-centro-salud.service';
import { AsignacionTitularSuppvService } from '../asignacion-titular-suppv/asignacion-titular-suppv.service';
import { BeneficiarioCondicionService } from '../beneficiario-condicion/beneficiario-condicion.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { CausaAutorizacionSubsidioService } from '../causa-autorizacion-subsidio/causa-autorizacion-subsidio.service';
import { CausaService } from '../causa/causa.service';
import { ControlSubsidioService } from '../control-subsidio/control-subsidio.service';
import { CorresponsabilidadSuppvService } from '../corresponsabilidad-suppv/corresponsabilidad-suppv.service';
import { DetalleAutorizacionTitularSubsidioService } from '../detalle-autorizacion-titular-subsidio/detalle-autorizacion-titular-subsidio.service';
import { DetalleCausaService } from '../detalle-causa/detalle-causa.service';
import { DetallePaqueteService } from '../detalle-paquete/detalle-paquete.service';
import { EmbarazoService } from '../embarazo/embarazo.service';
import { GeneroService } from '../genero/genero.service';
import { MadresSuppvMigracionService } from '../madres-suppv-migracion/madres-suppv-migracion.service';
import { PaisService } from '../pais/pais.service';
import { PaqueteHabilitadoService } from '../paquete-habilitado/paquete-habilitado.service';
import { PaqueteService } from '../paquete/paquete.service';
import { ParentescoService } from '../parentesco/parentesco.service';
import { SubsidioService } from '../subsidio/subsidio.service';
import { SuspencionSubsidioService } from '../suspencion-subsidio/suspencion-subsidio.service';
import { TipoAreaService } from '../tipo-area/tipo-area.service';
import { TipoBeneficiarioService } from '../tipo-beneficiario/tipo-beneficiario.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { TipoEmbarazoService } from '../tipo-embarazo/tipo-embarazo.service';
import { TitularSuppvService } from '../titular-suppv/titular-suppv.service';
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import { PaqueteEntregadoSedemService } from '../paquete-entregado-sedem/paquete-entregado-sedem.service';
import { PaqueteEntregadoSedem } from '../../../entities/PaqueteEntregadoSedem';
import { EntregaPaquete } from '../../../entities/EntregaPaquete';
import { EntregaPaqueteService } from '../entrega-paquete/entrega-paquete.service';
import { PuntoDistribucionSedem } from '../../../entities/PuntoDistribucionSedem';
import { PuntoDistribucionService } from '../punto-distribucion/punto-distribucion.service';
import { Departamento } from '../../../entities/departamento';
import { Provincia } from '../../../entities/Provincia';
import { Municipio } from '../../../entities/Municipio';

@Component({
  selector: 'app-administrador-suppv',
  templateUrl: './administrador-suppv.component.html',
  styles: []
})
export class AdministradorSuppvComponent implements OnInit {

  tituloPanel: string;
  titulomodal: string;
  titulomodalDetalle: string;
  total: number = 0;
  totalEmbarazo: number;

  bloquearDatos: boolean = false;
  bloquearDatosPrioritariosTipoDocumento: boolean= false;
  mostrarComplemento: boolean= false;
  mostrarExtension: boolean= false;
  bloquearDatosPrioritarios: boolean= false;
  nuevo: boolean;
  estadoBoton: boolean = true;
  verControlFechaMedico: boolean = false;
  verControlesModal: boolean = true;
  verControlesSUPPV: boolean = true;
  verControlesHabilitados: boolean = false;
  verTitularSuppv: boolean = true;
  verDatosTitularSuppv: boolean = true;
  verBeneficiariaTitularSuppv: boolean = true;
  verBotonTitularSuppv: boolean = true;
  verSuspencionSubsidio: boolean = true;
  verFumRango: boolean = true;
  verHistoricoVisible: boolean = false;
  verTransferencia: boolean = false;

  modalOptions: NgbModalOptions;
  modalOptionsGrande: NgbModalOptions;
  modalOptionsMediano: NgbModalOptions;
  paqueteventana: Variable;

  formatdatepicker = formatdatepicker;
  fechaFUM: NgbDateStruct;
  fechaFUP: NgbDateStruct;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  fechaControlMedico: NgbDateStruct;
  fechaSuspencion: NgbDateStruct;

  ruta: string;
  rutaTitular: string;
  rutaImagenDefault: string = `${environment.host_rrhh}/image/user.png`;
  numeroPaqueteHabilitado: number;
  mesGestacionActual: number;

  nroEmbarazosLista: string[];
  nroEmbarazoLista: string;
  vistaFUM: string;
  vistaFUP: string;
  vistaTalla: string;
  vistaARO: string;
  vistaHabilitacion: string;
  vistaConclusion: string;
  edadPersona: string;
  menorDeEdadMensaje: string = '';
  tipoArea: string;
  listFumTabla: Date[] = [];
  listGrupoTabla: number[] = [];

  /*******Para control de los 4 controles*******/
  colorHabilitado1: string="panel panel-success";
  colorHabilitado2: string="panel panel-info";
  colorHabilitado3: string="panel panel-warning";
  colorHabilitado4: string="panel panel-primary";
  colorHabilitadoFondo1: string="bg-green-transparent-3";
  colorHabilitadoFondo2: string="bg-yellow-transparent-3";
  colorHabilitadoFondo3: string="bg-orange-transparent-3";
  colorHabilitadoFondo4: string="bg-red-transparent-3";
  colorHabilitadoFondo1_1: string="style='background-color: #32a93270';";
  colorHabilitadoFondo2_1: string="background-color: #ffd90070";
  colorHabilitadoFondo3_1: string="background-color: #f59c1a70";
  colorHabilitadoFondo4_1: string="background-color: #ff5b5770";
  chFondo1: string = "";
  chFondo2: string = "";
  chFondo3: string = "";
  chFondo4: string = "";
  paqueteHabilitadoNuevoEdicion: PaqueteHabilitado;
  fechaDesdeNuevoEdicion: Date;
  fechaHastaNuevoEdicion: Date;
  fechaDesdeVigenciaNuevoEdicion: string;
  fechaHastaVigenciaNuevoEdicion: string;
  rangoFechaPaquetes: RangoFechaPaquete[];
  paqueteHabilitado: PaqueteHabilitado;
  paqueteHabilitado2: PaqueteHabilitado;
  paqueteHabilitado3: PaqueteHabilitado;
  paqueteHabilitado4: PaqueteHabilitado;
  entregaPaquete: EntregaPaquete;
  entregaPaquete2: EntregaPaquete;
  entregaPaquete3: EntregaPaquete;
  entregaPaquete4: EntregaPaquete;
  fechaDesde: Date;
  fechaHasta: Date;
  fechaDesde2: Date;
  fechaHasta2: Date;
  fechaDesde3: Date;
  fechaHasta3: Date;
  fechaDesde4: Date;
  fechaHasta4: Date;
  fechaDesdeVigencia: string;
  fechaHastaVigencia: string;
  fechaDesdeVigencia2: string;
  fechaHastaVigencia2: string;
  fechaDesdeVigencia3: string;
  fechaHastaVigencia3: string;
  fechaDesdeVigencia4: string;
  fechaHastaVigencia4: string;
  verBotonEditarPaquete1: boolean = true;
  verBotonEditarPaquete2: boolean = true;
  verBotonEditarPaquete3: boolean = true;
  verBotonEditarPaquete4: boolean = true;
  verBotonEliminarPaquete1: boolean = true;
  verBotonEliminarPaquete2: boolean = true;
  verBotonEliminarPaquete3: boolean = true;
  verBotonEliminarPaquete4: boolean = true;
  /*****************************/

  titular: Titular;
  beneficiarioCondicion: BeneficiarioCondicion;
  paquete: Paquete;
  tipoBeneficiario: TipoBeneficiario;
  asignacionTitularSuppv: AsignacionTitularSuppv;
  causa: Causa;
  detalleCausa: DetalleCausa;
  suspencionSubsidio: SuspencionSubsidio;
  detalleAutorizacionTitularSubsidio: DetalleAutorizacionTitularSubsidio;
  asignacionCentroSalud: AsignacionCentroSalud;
  asignacionCentroSaludMostrar: AsignacionCentroSalud;
  madresSuppvMigracion: MadresSuppvMigracion;
  respuestaSedem: RespuestaSedem;
  itemSedem: ItemSedem;

  tiposEmbarazo: TipoEmbarazo[];
  detallePaquetes: DetallePaquete[];
  paquetes: Paquete[];
  corresponsabilidadesSuppv: CorresponsabilidadSuppv[];
  paqueteHabilitados: PaqueteHabilitado[];
  causas: Causa[];
  asignacionTitularesSuppv: AsignacionTitularSuppv[];
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  parentescos: Parentesco[];
  causaAutorizacionSubsidios: CausaAutorizacionSubsidio[];
  tipoAreas: TipoArea[];
  asignacionesCentroSalud: AsignacionCentroSalud[];
  madresSuppvMigraciones: MadresSuppvMigracion[];
  paqueteEntregadoSedems: PaqueteEntregadoSedem[];

  cargandoReporte: boolean;
  modalOptionsReporte: NgbModalOptions;
  reporteUrl: string;

  constructor(private ngModal: NgbModal
    , private detallePaqueteService: DetallePaqueteService
    , private tipoEmbarazoService: TipoEmbarazoService
    , private embarazoService: EmbarazoService
    , private subsidioService: SubsidioService
    , private paqueteHabilitadoService: PaqueteHabilitadoService
    , private paqueteService: PaqueteService
    , private controlSubsidioService: ControlSubsidioService
    , private corresponsabilidadSuppvService: CorresponsabilidadSuppvService
    , private tipoBeneficiarioService: TipoBeneficiarioService
    , private beneficiarioCondicionService: BeneficiarioCondicionService
    , private titularService: TitularSuppvService
    , private causaService: CausaService
    , private suspencionSubsidioService: SuspencionSubsidioService
    , private detalleCausaService: DetalleCausaService
    , private router: Router
    , private asignacionTitularSuppvService: AsignacionTitularSuppvService
    , private tipoDocumentoService: TipoDocumentoService
    , private generoService: GeneroService
    , private detalleAutorizacionTitularSubsidioService: DetalleAutorizacionTitularSubsidioService
    , private parentescoService: ParentescoService
    , private causaAutorizacionSubsidioService: CausaAutorizacionSubsidioService
    , private paisService: PaisService
    , private activateRoute: ActivatedRoute
    , private tipoAreaService: TipoAreaService
    , private asignacionCentroSaludService: AsignacionCentroSaludService
    , private madresSuppvMigracionService: MadresSuppvMigracionService
    , private beneficiarioService: BeneficiarioService
    , private paqueteEntregadoSedemService: PaqueteEntregadoSedemService
    , private entregaPaqueteService: EntregaPaqueteService
    , private puntoDistribucionService: PuntoDistribucionService
    ) {
    //'sm' | 'lg' | 'xl'
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false,
        size: 'sm'
      };

      this.modalOptionsGrande = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false,
        size: 'xl'
      };

      this.modalOptionsMediano = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };

    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina Administrador Beneficiario SUPPV';

    this.nroEmbarazosLista = [];
    this.ruta = '/beneficiario';
    this.rutaTitular = "/titularSuppv";

    this.beneficiarioCondicion = new BeneficiarioCondicion();
    this.beneficiarioCondicion.beneficiario = new Beneficiario();
    this.titular = new Titular();
    this.titular.beneficiario = new Beneficiario();

    this.totalEmbarazo = 0;
    let fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 10, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
      , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate()) };

    this.paqueteHabilitado = new PaqueteHabilitado();
    this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado2 = new PaqueteHabilitado();
    this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado3 = new PaqueteHabilitado();
    this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado4 = new PaqueteHabilitado();
    this.paqueteHabilitado4.controlSubsidio = new ControlSubsidio();
    this.detalleCausa = new DetalleCausa();
    this.detalleCausa.causa = new Causa();
    this.detalleAutorizacionTitularSubsidio = new DetalleAutorizacionTitularSubsidio();
    this.detalleAutorizacionTitularSubsidio.estado = true;
    this.detalleAutorizacionTitularSubsidio.causaAutorizacionSubsidio = new CausaAutorizacionSubsidio();
    this.detalleAutorizacionTitularSubsidio.parentesco = new Parentesco();
    this.asignacionCentroSaludMostrar = new AsignacionCentroSalud();
    this.asignacionCentroSaludMostrar.centroSalud = new CentroSalud();
    this.asignacionCentroSaludMostrar.centroSalud.municipio = new Municipio();
    this.asignacionCentroSaludMostrar.centroSalud.municipio.provincia = new Provincia();
    this.asignacionCentroSaludMostrar.centroSalud.municipio.provincia.departamento = new Departamento();

    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.beneficiarioCondicionService.getBeneficiarioCondicion(params.ipdersona, 'GESTANTE')
        .subscribe((response) => {
          this.beneficiarioCondicion = response;

          var pEdad = this.calculoEdad(this.beneficiarioCondicion.beneficiario.fechaNacimiento);
          this.getAllPaqueteHabilitado();
        });
      }
    );

    this.getAllPaquete();
    this.getTipoAreaActivos();
    this.getCentrosSaludbyMendico();
    this.getAllPais();
    this.getAllTipoEmbarazo();
    this.getAllTipoBeneficiarios();
    this.getAllCausa();
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllcausaAutorizacionSubsidios();
    this.getAllParentescos();
    this.cargandoReporte = false;
  }

  getAllPaqueteHabilitado(){
    this.nroEmbarazosLista = [];
    this.nroEmbarazoLista = undefined;

    this.madresSuppvMigraciones = [];
    this.madresSuppvMigracionService.getbuscaGestanteSuppvMigrado(this.beneficiarioCondicion.beneficiario.idBeneficiarioMigrado)
    .subscribe((response) => { 
      this.madresSuppvMigraciones = response;

      if(response.length > 0){
        var auxMigrado = this.madresSuppvMigraciones[0];
        var auxMasMigrado = this.madresSuppvMigraciones.filter(aux => aux.fum != auxMigrado.fum).length;
        if(auxMasMigrado == 0){

          var noEncontrados = this.madresSuppvMigraciones.filter(aux => aux.permitido == 'NO').length;
          if(noEncontrados == 0){
            if(this.madresSuppvMigraciones[0].idCorresponsabilidadMadre != null){
              this.crearSubsidioMigrado(this.madresSuppvMigraciones);
            }
            else{
              //La estatura promedio de las mujeres en Bolivia es 153,4 centímetros (cm). La talla aumentó 1,2 centímetros 
              //comparando los registros de entre 2008 y 2016. Las más altas están en Santa Cruz, 
              //después se ubican las nacidas en Beni y Tarija.
              this.madresSuppvMigraciones.forEach(element => {
                element.tallaCm = 153.4;
                element.embarazo = "ÚNICO";
              });
              this.crearSubsidioMigrado(this.madresSuppvMigraciones);
            }
          }
          else{
            this.paqueteHabilitadoService.getPaqueteHabilitadoBeneficiario(this.beneficiarioCondicion.beneficiario.idpersona)
            .subscribe((response) => {
              this.paqueteHabilitados = response;

              if(response.length == 0){//no existe ningun subsidio
                //mostrar en una tabla decir que no se migrara por errores
                swal.fire({
                  title: 'Mensaje',
                  html:
                  `<b>No se puede migrar porque existe observaciones en los registros.</b>`,
                  icon: 'success',
                  confirmButtonColor: '#3085d6',
                  confirmButtonText: 'Si'
                })
                .then((result) => {
      
                });

                this.verBeneficiariaTitularSuppv = true;
                this.verDatosTitularSuppv = true;
                this.verTitularSuppv = false;
                this.verBotonTitularSuppv= true;
        
                this.verControlesSUPPV = true;
        
                this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
              }
              else{//existe por lo menos 1 subsidio
                this.verControlesSUPPV = false;
        
                var ltDuplicados = new Array();
                this.paqueteHabilitados.forEach(element => {
                  ltDuplicados.push(element.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString());
                });
                this.nroEmbarazosLista = ltDuplicados.filter((item,index)=>{
                  return ltDuplicados.indexOf(item) === index;
                });
                this.totalEmbarazo = this.nroEmbarazosLista.length;
                var mayorEmbarazo = this.nroEmbarazosLista[this.nroEmbarazosLista.length - 1];
                this.nroEmbarazoLista = mayorEmbarazo.toString();
                this.getEmabarazo(mayorEmbarazo);
              }
            });
            
          }
        }
        else{
          //hay diferencia y migramos uno por uno
          var auxResp = this.madresSuppvMigraciones.filter(aux => aux.permitido == 'SI');
          if(auxResp.length > 0){
            var auxMigrado = auxResp[0];
            this.madresSuppvMigraciones = this.madresSuppvMigraciones.filter(aux => aux.fum == auxMigrado.fum);
            if(this.madresSuppvMigraciones.length > 0){
              if(this.madresSuppvMigraciones[0].idCorresponsabilidadMadre != null){
                this.crearSubsidioMigrado(this.madresSuppvMigraciones);
              }
              else{
                //La estatura promedio de las mujeres en Bolivia es 153,4 centímetros (cm). La talla aumentó 1,2 centímetros 
                //comparando los registros de entre 2008 y 2016. Las más altas están en Santa Cruz, 
                //después se ubican las nacidas en Beni y Tarija.
                this.madresSuppvMigraciones.forEach(element => {
                  element.tallaCm = 153.4;
                  element.embarazo = "ÚNICO";
                });
                this.crearSubsidioMigrado(this.madresSuppvMigraciones);
              }
            }
          }
          else{
            this.paqueteHabilitadoService.getPaqueteHabilitadoBeneficiario(this.beneficiarioCondicion.beneficiario.idpersona)
            .subscribe((response) => {
              this.paqueteHabilitados = response;

              if(response.length == 0){//no existe ningun subsidio
                //mostrar en una tabla decir que no se migrara por errores
                swal.fire({
                  title: 'Mensaje',
                  html:
                  `<b>No se puede migrar porque existe observaciones en los registros.</b>`,
                  icon: 'success',
                  confirmButtonColor: '#3085d6',
                  confirmButtonText: 'Si'
                })
                .then((result) => {
      
                });

                this.verBeneficiariaTitularSuppv = true;
                this.verDatosTitularSuppv = true;
                this.verTitularSuppv = false;
                this.verBotonTitularSuppv= true;
        
                this.verControlesSUPPV = true;
        
                this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
              }
              else{//existe por lo menos 1 subsidio
                this.verControlesSUPPV = false;
        
                var ltDuplicados = new Array();
                this.paqueteHabilitados.forEach(element => {
                  ltDuplicados.push(element.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString());
                });
                this.nroEmbarazosLista = ltDuplicados.filter((item,index)=>{
                  return ltDuplicados.indexOf(item) === index;
                });
                this.totalEmbarazo = this.nroEmbarazosLista.length;
                var mayorEmbarazo = this.nroEmbarazosLista[this.nroEmbarazosLista.length - 1];
                this.nroEmbarazoLista = mayorEmbarazo.toString();
                this.getEmabarazo(mayorEmbarazo);
              }
            });

          }
        }
      }
      else{
        this.paqueteHabilitadoService.getPaqueteHabilitadoBeneficiario(this.beneficiarioCondicion.beneficiario.idpersona)
        .subscribe((response) => {
          this.paqueteHabilitados = response;

          if(response.length == 0){//no existe ningun subsidio
            this.verBeneficiariaTitularSuppv = true;
            this.verDatosTitularSuppv = true;
            this.verTitularSuppv = false;
            this.verBotonTitularSuppv= true;
    
            this.verControlesSUPPV = true;
    
            this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
          }
          else{//existe por lo menos 1 subsidio
            this.verControlesSUPPV = false;
    
            var ltDuplicados = new Array();
            this.paqueteHabilitados.forEach(element => {
              ltDuplicados.push(element.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString());
            });
            this.nroEmbarazosLista = ltDuplicados.filter((item,index)=>{
              return ltDuplicados.indexOf(item) === index;
            });
            this.totalEmbarazo = this.nroEmbarazosLista.length;
            var mayorEmbarazo = this.nroEmbarazosLista[this.nroEmbarazosLista.length - 1];
            this.nroEmbarazoLista = mayorEmbarazo.toString();
            this.getEmabarazo(mayorEmbarazo);
          }
        });
        
      }
    });
  }

  //manejo de paquetes principal//
  crearHabilitacion(am, corresponsabilidadSuppv){
    this.paqueteventana = am;
    this.ngModal.open(am, this.modalOptionsGrande);

    this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
    this.paqueteHabilitadoNuevoEdicion.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = new Subsidio();
    this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo = new Embarazo();
    this.rangoFechaPaquetes = [];

    if (corresponsabilidadSuppv !== undefined) {
      this.titulomodal = 'Nuevo Registro Obtenido del BJA';
      this.verControlesModal = true;

      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.beneficiarioCondicion = this.beneficiarioCondicion;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo = corresponsabilidadSuppv.numeroEmbarazo;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion = corresponsabilidadSuppv.fechaUltimaMenstruacion;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimoParto = corresponsabilidadSuppv.fechaUltimoParto;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.aro = corresponsabilidadSuppv.aro;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla = corresponsabilidadSuppv.tallaCm;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.tipoEmbarazo =
          this.tiposEmbarazo.filter(tipoEmbarazo => tipoEmbarazo.descripcion == corresponsabilidadSuppv.tipoEmbarazo)[0];
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl = corresponsabilidadSuppv.fechaUltimoControl;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.idCorresponsabilidadMigrado = corresponsabilidadSuppv.id;

      var fechaAux = new Date(corresponsabilidadSuppv.fechaUltimoControl + ' 00:00:00');
      this.fechaControlMedico = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };
      var fechaAux = new Date(corresponsabilidadSuppv.fechaUltimaMenstruacion + ' 00:00:00');
      this.fechaFUM = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };

      if(corresponsabilidadSuppv.fechaUltimoParto != ''){
        var fechaAux = new Date(corresponsabilidadSuppv.fechaUltimoParto + ' 00:00:00');
        this.fechaFUP = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };
      }
      else{
        this.fechaFUP = undefined;
      }

      //this.nuevo = true;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.verControlesModal = false;

      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.beneficiarioCondicion = this.beneficiarioCondicion;

      this.fechaControlMedico = undefined;
      this.fechaFUM = undefined;
      this.fechaFUP = undefined;

      if(this.corresponsabilidadesSuppv.length > 0){
        var mayor = this.corresponsabilidadesSuppv[0];
        this.corresponsabilidadesSuppv.forEach(element => {
          if(element.numeroEmbarazo > mayor.numeroEmbarazo){
            mayor = element;
          }
        });
        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla = mayor.tallaCm;
        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo = mayor.numeroEmbarazo;
        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.aro = mayor.aro;
      }

      //this.nuevo = true;
    }

  }

  crearSubsidioMigrado(madresSuppvMigraciones){
    this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
    this.paqueteHabilitadoNuevoEdicion.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = new Subsidio();
    this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo = new Embarazo();

    var nroRegistrosMadresSuppv = madresSuppvMigraciones.length;
    var nroRegistrosMadresSuppvRegistrados = 0;
    var nroPaquetePrimero = 1;
    while(madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0] == undefined && nroPaquetePrimero < 5){
      nroPaquetePrimero++;
    }
    var auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
    this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxConLlenado.documentoIdentidadMedico,auxConLlenado.codigoEstablecimiento)
    .subscribe((response) => { 
      if(response.length > 0){
        this.asignacionCentroSalud = response[0];
        this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud = this.asignacionCentroSalud;
      }
      else{
        this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud = null;
      }
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.beneficiarioCondicion = this.beneficiarioCondicion;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo = auxConLlenado.nroEmbarazo;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion = auxConLlenado.fum;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimoParto = auxConLlenado.fup;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.aro = auxConLlenado.aro;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla = auxConLlenado.tallaCm;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.tipoEmbarazo = 
          this.tiposEmbarazo.filter(tipoEmbarazo => tipoEmbarazo.descripcion == auxConLlenado.embarazo)[0];

      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.tipoArea = 
            this.tipoAreas.filter(tipoArea => tipoArea.descripcion == auxConLlenado.tipoPaquete)[0];
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.idCorresponsabilidadMigrado = auxConLlenado.idCorresponsabilidadMadre;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.idMadreSuppvMigrado = auxConLlenado.idMadreSuppv;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.fechaHabilitacion = auxConLlenado.fechaControlMedico;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.estado = true;

      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion = true;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estado = true;
      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estadoControlSubsidio = 'HABILITADO';

      this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = auxConLlenado.nroFormulario;
      this.paqueteHabilitadoNuevoEdicion.numeroPaquete = auxConLlenado.nroPaquete;
      this.paqueteHabilitadoNuevoEdicion.fechaVigente = auxConLlenado.fechaVigencia;

      this.embarazoService.createEmbarazo(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo)
      .subscribe((response) => {
        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo = response.embarazo;
        this.subsidioService.createSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio)
        .subscribe((response) => {
          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = response.subsidio;
          this.asignarTitularPrimerPaqueteMigrado();
          var auxDocumentoIdentidadMedico = "";
          var auxCodigoEstablecimiento = "";
              
          //se construye los paquetes que perdio y se registra el primer paquete
          switch (this.paqueteHabilitadoNuevoEdicion.numeroPaquete) {
            case 1:
              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;
                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                .subscribe((response) => {
                  this.paqueteHabilitado = response.paqueteHabilitado;
                  nroRegistrosMadresSuppvRegistrados++;

                  //recorro todos los paquetes, menos el primero
                  if(nroRegistrosMadresSuppvRegistrados < nroRegistrosMadresSuppv){
                    nroPaquetePrimero = 2;
                    auxConLlenado = new MadresSuppvMigracion();
                    this.paqueteHabilitado2 = new PaqueteHabilitado();
                    this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
                    this.paqueteHabilitado2.controlSubsidio.subsidio = this.paqueteHabilitado.controlSubsidio.subsidio;
                    this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion = false;
                    this.paqueteHabilitado2.controlSubsidio.estado = true;
  
                    auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
                    if(auxConLlenado != undefined){
                      this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                      this.paqueteHabilitado2.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
                      this.paqueteHabilitado2.numeroFormularioSuppv = auxConLlenado.nroFormulario;
                      this.paqueteHabilitado2.numeroPaquete = auxConLlenado.nroPaquete;
                      this.paqueteHabilitado2.fechaVigente = auxConLlenado.fechaVigencia;
                      this.paqueteHabilitado2.asignacionCentroSalud = null;
  
                      auxDocumentoIdentidadMedico = auxConLlenado.documentoIdentidadMedico;
                      auxCodigoEstablecimiento = auxConLlenado.codigoEstablecimiento;
                      nroRegistrosMadresSuppvRegistrados++;
                    }
                    else{
                      this.paqueteHabilitado2.controlSubsidio.fechaControl = null;
                      this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                      this.paqueteHabilitado2.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                      this.paqueteHabilitado2.numeroPaquete = nroPaquetePrimero;
                      this.paqueteHabilitado2.fechaVigente = null;
                      this.paqueteHabilitado2.asignacionCentroSalud = null;
  
                      auxDocumentoIdentidadMedico = "1";
                      auxCodigoEstablecimiento = "1";
                    }
  
                    this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxDocumentoIdentidadMedico,auxCodigoEstablecimiento)
                    .subscribe((response) => { 
                      if(response.length > 0){
                        this.asignacionCentroSalud = response[0];
                        this.paqueteHabilitado2.asignacionCentroSalud = this.asignacionCentroSalud;
                      }
  
                      this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado2.controlSubsidio)
                      .subscribe((response) => {
                        this.paqueteHabilitado2.controlSubsidio = response.controlSubsidio;
                        this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado2)
                        .subscribe((response) => {
                          this.paqueteHabilitado2 = response.paqueteHabilitado;
  
                          if(nroRegistrosMadresSuppvRegistrados < nroRegistrosMadresSuppv){
                            nroPaquetePrimero = 3;
                            auxConLlenado = new MadresSuppvMigracion();
                            this.paqueteHabilitado3 = new PaqueteHabilitado();
                            this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
                            this.paqueteHabilitado3.controlSubsidio.subsidio = this.paqueteHabilitado.controlSubsidio.subsidio;
                            this.paqueteHabilitado3.controlSubsidio.primeraHabilitacion = false;
                            this.paqueteHabilitado3.controlSubsidio.estado = true;
    
                            auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
                            if(auxConLlenado != undefined){
                              this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                              this.paqueteHabilitado3.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
                              this.paqueteHabilitado3.numeroFormularioSuppv = auxConLlenado.nroFormulario;
                              this.paqueteHabilitado3.numeroPaquete = auxConLlenado.nroPaquete;
                              this.paqueteHabilitado3.fechaVigente = auxConLlenado.fechaVigencia;
                              this.paqueteHabilitado3.asignacionCentroSalud = null;
    
                              auxDocumentoIdentidadMedico = auxConLlenado.documentoIdentidadMedico;
                              auxCodigoEstablecimiento = auxConLlenado.codigoEstablecimiento;
                              nroRegistrosMadresSuppvRegistrados++;
                            }
                            else{
                              this.paqueteHabilitado3.controlSubsidio.fechaControl = null;
                              this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                              this.paqueteHabilitado3.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                              this.paqueteHabilitado3.numeroPaquete = nroPaquetePrimero;
                              this.paqueteHabilitado3.fechaVigente = null;
                              this.paqueteHabilitado3.asignacionCentroSalud = null;
                              
                              auxDocumentoIdentidadMedico = "1";
                              auxCodigoEstablecimiento = "1";
                            }
    
                            this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxDocumentoIdentidadMedico,auxCodigoEstablecimiento)
                            .subscribe((response) => { 
                              if(response.length > 0){
                                this.asignacionCentroSalud = response[0];
                                this.paqueteHabilitado3.asignacionCentroSalud = this.asignacionCentroSalud;
                              }
                              
                              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado3.controlSubsidio)
                              .subscribe((response) => {
                                this.paqueteHabilitado3.controlSubsidio = response.controlSubsidio;
                                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado3)
                                .subscribe((response) => {
                                  this.paqueteHabilitado3 = response.paqueteHabilitado;
    
                                  if(nroRegistrosMadresSuppvRegistrados < nroRegistrosMadresSuppv){
                                    nroPaquetePrimero = 4;
                                    auxConLlenado = new MadresSuppvMigracion();
                                    this.paqueteHabilitado4 = new PaqueteHabilitado();
                                    this.paqueteHabilitado4.controlSubsidio = new ControlSubsidio();
                                    this.paqueteHabilitado4.controlSubsidio.subsidio = this.paqueteHabilitado.controlSubsidio.subsidio;
                                    this.paqueteHabilitado4.controlSubsidio.primeraHabilitacion = false;
                                    this.paqueteHabilitado4.controlSubsidio.estado = true;
                                    
                                    auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
                                    if(auxConLlenado != undefined){
                                      this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                                      this.paqueteHabilitado4.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
                                      this.paqueteHabilitado4.numeroFormularioSuppv = auxConLlenado.nroFormulario;
                                      this.paqueteHabilitado4.numeroPaquete = auxConLlenado.nroPaquete;
                                      this.paqueteHabilitado4.fechaVigente = auxConLlenado.fechaVigencia;
                                      this.paqueteHabilitado4.asignacionCentroSalud = null;
      
                                      auxDocumentoIdentidadMedico = auxConLlenado.documentoIdentidadMedico;
                                      auxCodigoEstablecimiento = auxConLlenado.codigoEstablecimiento;
                                    }
                                    else{
                                      this.paqueteHabilitado4.controlSubsidio.fechaControl = null;
                                      this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                                      this.paqueteHabilitado4.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                                      this.paqueteHabilitado4.numeroPaquete = nroPaquetePrimero;
                                      this.paqueteHabilitado4.fechaVigente = null;
                                      this.paqueteHabilitado4.asignacionCentroSalud = null;
      
                                      auxDocumentoIdentidadMedico = "1";
                                      auxCodigoEstablecimiento = "1";
                                    }
      
                                    this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxDocumentoIdentidadMedico,auxCodigoEstablecimiento)
                                    .subscribe((response) => { 
                                      if(response.length > 0){
                                        this.asignacionCentroSalud = response[0];
                                        this.paqueteHabilitado4.asignacionCentroSalud = this.asignacionCentroSalud;
                                      }
                                      this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado4.controlSubsidio)
                                      .subscribe((response) => {
                                        this.paqueteHabilitado4.controlSubsidio = response.controlSubsidio;
                                        this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado4)
                                        .subscribe((response) => {
                                          this.paqueteHabilitado4 = response.paqueteHabilitado;
                                          
                                          this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                                        });
                                      });
      
                                    });

                                  }
                                  else{
                                    this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                                  }

                                });
                              });
    
                            });

                          }
                          else{
                            this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                          }
  
                        });
                      });
  
                    });

                  }
                  else{
                    this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                  }

                });
              });
              break;
            case 2:
              this.paqueteHabilitado = new PaqueteHabilitado();
              this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
              this.paqueteHabilitado.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
              this.paqueteHabilitado.controlSubsidio.fechaControl = null;
              this.paqueteHabilitado.controlSubsidio.primeraHabilitacion = false;
              this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
              this.paqueteHabilitado.controlSubsidio.estado = true;
              this.paqueteHabilitado.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
              this.paqueteHabilitado.numeroPaquete = 1;

              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
                .subscribe((response) => {
                  this.paqueteHabilitado = response.paqueteHabilitado;

                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                  .subscribe((response) => {
                    this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;

                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                    .subscribe((response) => {
                      this.paqueteHabilitado2 = response.paqueteHabilitado;
                      nroRegistrosMadresSuppvRegistrados++;

                      //recorro todos los paquetes, menos el primero
                      if(nroRegistrosMadresSuppvRegistrados < nroRegistrosMadresSuppv){
                        nroPaquetePrimero = 3;
                        auxConLlenado = new MadresSuppvMigracion();
                        this.paqueteHabilitado3 = new PaqueteHabilitado();
                        this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
                        this.paqueteHabilitado3.controlSubsidio.subsidio = this.paqueteHabilitado.controlSubsidio.subsidio;
                        this.paqueteHabilitado3.controlSubsidio.primeraHabilitacion = false;
                        this.paqueteHabilitado3.controlSubsidio.estado = true;
  
                        auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
                        if(auxConLlenado != undefined){
                          this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                          this.paqueteHabilitado3.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
                          this.paqueteHabilitado3.numeroFormularioSuppv = auxConLlenado.nroFormulario;
                          this.paqueteHabilitado3.numeroPaquete = auxConLlenado.nroPaquete;
                          this.paqueteHabilitado3.fechaVigente = auxConLlenado.fechaVigencia;
                          this.paqueteHabilitado3.asignacionCentroSalud = null;
  
                          auxDocumentoIdentidadMedico = auxConLlenado.documentoIdentidadMedico;
                          auxCodigoEstablecimiento = auxConLlenado.codigoEstablecimiento;
                          nroRegistrosMadresSuppvRegistrados++;
                        }
                        else{
                          this.paqueteHabilitado3.controlSubsidio.fechaControl = null;
                          this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                          this.paqueteHabilitado3.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                          this.paqueteHabilitado3.numeroPaquete = nroPaquetePrimero;
                          this.paqueteHabilitado3.fechaVigente = null;
                          this.paqueteHabilitado3.asignacionCentroSalud = null;
  
                          auxDocumentoIdentidadMedico = "1";
                          auxCodigoEstablecimiento = "1";
                        }
                        this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxDocumentoIdentidadMedico,auxCodigoEstablecimiento)
                        .subscribe((response) => { 
                          if(response.length > 0){
                            this.asignacionCentroSalud = response[0];
                            this.paqueteHabilitado3.asignacionCentroSalud = this.asignacionCentroSalud;
                          }
                          
                          this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado3.controlSubsidio)
                          .subscribe((response) => {
                            this.paqueteHabilitado3.controlSubsidio = response.controlSubsidio;
                            this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado3)
                            .subscribe((response) => {
                              this.paqueteHabilitado3 = response.paqueteHabilitado;
  
                              if(nroRegistrosMadresSuppvRegistrados < nroRegistrosMadresSuppv){
                                nroPaquetePrimero = 4;
                                auxConLlenado = new MadresSuppvMigracion();
                                this.paqueteHabilitado4 = new PaqueteHabilitado();
                                this.paqueteHabilitado4.controlSubsidio = new ControlSubsidio();
                                this.paqueteHabilitado4.controlSubsidio.subsidio = this.paqueteHabilitado.controlSubsidio.subsidio;
                                this.paqueteHabilitado4.controlSubsidio.primeraHabilitacion = false;
                                this.paqueteHabilitado4.controlSubsidio.estado = true;
                                
                                auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
                                if(auxConLlenado != undefined){
                                  this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                                  this.paqueteHabilitado4.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
                                  this.paqueteHabilitado4.numeroFormularioSuppv = auxConLlenado.nroFormulario;
                                  this.paqueteHabilitado4.numeroPaquete = auxConLlenado.nroPaquete;
                                  this.paqueteHabilitado4.fechaVigente = auxConLlenado.fechaVigencia;
                                  this.paqueteHabilitado4.asignacionCentroSalud = null;
    
                                  auxDocumentoIdentidadMedico = auxConLlenado.documentoIdentidadMedico;
                                  auxCodigoEstablecimiento = auxConLlenado.codigoEstablecimiento;
                                }
                                else{
                                  this.paqueteHabilitado4.controlSubsidio.fechaControl = null;
                                  this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                                  this.paqueteHabilitado4.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                                  this.paqueteHabilitado4.numeroPaquete = nroPaquetePrimero;
                                  this.paqueteHabilitado4.fechaVigente = null;
                                  this.paqueteHabilitado4.asignacionCentroSalud = null;
    
                                  auxDocumentoIdentidadMedico = "1";
                                  auxCodigoEstablecimiento = "1";
                                }
    
                                this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxDocumentoIdentidadMedico,auxCodigoEstablecimiento)
                                .subscribe((response) => { 
                                  if(response.length > 0){
                                    this.asignacionCentroSalud = response[0];
                                    this.paqueteHabilitado4.asignacionCentroSalud = this.asignacionCentroSalud;
                                  }
                                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado4.controlSubsidio)
                                  .subscribe((response) => {
                                    this.paqueteHabilitado4.controlSubsidio = response.controlSubsidio;
                                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado4)
                                    .subscribe((response) => {
                                      this.paqueteHabilitado4 = response.paqueteHabilitado;
                                      
                                      this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                                    });
                                  });
                                  
                                });

                              }
                              else{
                                this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                              }
                            });
                          });
  
                        });

                      }
                      else{
                        this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                      }

                    });
                  });

                });
              });

              break;
            case 3:
              this.paqueteHabilitado = new PaqueteHabilitado();
              this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
              this.paqueteHabilitado.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
              this.paqueteHabilitado.controlSubsidio.fechaControl = null;
              this.paqueteHabilitado.controlSubsidio.primeraHabilitacion = false;
              this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
              this.paqueteHabilitado.controlSubsidio.estado = true;
              this.paqueteHabilitado.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
              this.paqueteHabilitado.numeroPaquete = 1;

              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
                .subscribe((response) => {
                  this.paqueteHabilitado = response.paqueteHabilitado;

                  this.paqueteHabilitado2 = new PaqueteHabilitado();
                  this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
                  this.paqueteHabilitado2.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                  this.paqueteHabilitado2.controlSubsidio.fechaControl = null;
                  this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion = false;
                  this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                  this.paqueteHabilitado2.controlSubsidio.estado = true;
                  this.paqueteHabilitado2.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                  this.paqueteHabilitado2.numeroPaquete = 2;

                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado2.controlSubsidio)
                  .subscribe((response) => {
                    this.paqueteHabilitado2.controlSubsidio = response.controlSubsidio;
                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado2)
                    .subscribe((response) => {
                      this.paqueteHabilitado2 = response.paqueteHabilitado;

                      this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                      .subscribe((response) => {
                        this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;
                        
                        this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                        .subscribe((response) => {
                          this.paqueteHabilitado3 = response.paqueteHabilitado;
                          nroRegistrosMadresSuppvRegistrados++;

                          //recorro todos los paquetes, menos el primero
                          if(nroRegistrosMadresSuppvRegistrados < nroRegistrosMadresSuppv){
                            nroPaquetePrimero = 4;
                            auxConLlenado = new MadresSuppvMigracion();
                            this.paqueteHabilitado4 = new PaqueteHabilitado();
                            this.paqueteHabilitado4.controlSubsidio = new ControlSubsidio();
                            this.paqueteHabilitado4.controlSubsidio.subsidio = this.paqueteHabilitado.controlSubsidio.subsidio;
                            this.paqueteHabilitado4.controlSubsidio.primeraHabilitacion = false;
                            this.paqueteHabilitado4.controlSubsidio.estado = true;
                            
                            auxConLlenado = madresSuppvMigraciones.filter(aux => aux.nroPaquete == nroPaquetePrimero)[0];
                            if(auxConLlenado != undefined){
                              this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                              this.paqueteHabilitado4.controlSubsidio.fechaControl = auxConLlenado.fechaControlMedico;
                              this.paqueteHabilitado4.numeroFormularioSuppv = auxConLlenado.nroFormulario;
                              this.paqueteHabilitado4.numeroPaquete = auxConLlenado.nroPaquete;
                              this.paqueteHabilitado4.fechaVigente = auxConLlenado.fechaVigencia;
                              this.paqueteHabilitado4.asignacionCentroSalud = null;
  
                              auxDocumentoIdentidadMedico = auxConLlenado.documentoIdentidadMedico;
                              auxCodigoEstablecimiento = auxConLlenado.codigoEstablecimiento;
                            }
                            else{
                              this.paqueteHabilitado4.controlSubsidio.fechaControl = null;
                              this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                              this.paqueteHabilitado4.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                              this.paqueteHabilitado4.numeroPaquete = nroPaquetePrimero;
                              this.paqueteHabilitado4.fechaVigente = null;
                              this.paqueteHabilitado4.asignacionCentroSalud = null;
  
                              auxDocumentoIdentidadMedico = "1";
                              auxCodigoEstablecimiento = "1";
                            }
  
                            this.asignacionCentroSaludService.getMedicoByCentrosSalud(auxDocumentoIdentidadMedico,auxCodigoEstablecimiento)
                            .subscribe((response) => { 
                              if(response.length > 0){
                                this.asignacionCentroSalud = response[0];
                                this.paqueteHabilitado4.asignacionCentroSalud = this.asignacionCentroSalud;
                              }
                              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado4.controlSubsidio)
                              .subscribe((response) => {
                                this.paqueteHabilitado4.controlSubsidio = response.controlSubsidio;
                                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado4)
                                .subscribe((response) => {
                                  this.paqueteHabilitado4 = response.paqueteHabilitado;
                                  
                                  this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                                });
                              });
                              
                            });

                          }
                          else{
                            this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                          }
                        });
                      });

                    });
                  });
                });
              });

              break;
            case 4:
              this.paqueteHabilitado = new PaqueteHabilitado();
              this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
              this.paqueteHabilitado.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
              this.paqueteHabilitado.controlSubsidio.fechaControl = null;
              this.paqueteHabilitado.controlSubsidio.primeraHabilitacion = false;
              this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
              this.paqueteHabilitado.controlSubsidio.estado = true;
              this.paqueteHabilitado.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
              this.paqueteHabilitado.numeroPaquete = 1;

              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
                .subscribe((response) => {
                  this.paqueteHabilitado = response.paqueteHabilitado;

                  this.paqueteHabilitado2 = new PaqueteHabilitado();
                  this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
                  this.paqueteHabilitado2.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                  this.paqueteHabilitado2.controlSubsidio.fechaControl = null;
                  this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion = false;
                  this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                  this.paqueteHabilitado2.controlSubsidio.estado = true;
                  this.paqueteHabilitado2.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                  this.paqueteHabilitado2.numeroPaquete = 2;

                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado2.controlSubsidio)
                  .subscribe((response) => {
                    this.paqueteHabilitado2.controlSubsidio = response.controlSubsidio;
                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado2)
                    .subscribe((response) => {
                      this.paqueteHabilitado2 = response.paqueteHabilitado;

                      this.paqueteHabilitado3 = new PaqueteHabilitado();
                      this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
                      this.paqueteHabilitado3.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                      this.paqueteHabilitado3.controlSubsidio.fechaControl = null;
                      this.paqueteHabilitado3.controlSubsidio.primeraHabilitacion = false;
                      this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                      this.paqueteHabilitado3.controlSubsidio.estado = true;
                      this.paqueteHabilitado3.numeroFormularioSuppv = this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv;
                      this.paqueteHabilitado3.numeroPaquete = 3;

                      this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado3.controlSubsidio)
                      .subscribe((response) => {
                        this.paqueteHabilitado3.controlSubsidio = response.controlSubsidio;
                        this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado3)
                        .subscribe((response) => {
                          this.paqueteHabilitado3 = response.paqueteHabilitado;

                          this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                          .subscribe((response) => {
                            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;
                            
                            this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                            .subscribe((response) => {                                    
                              this.paqueteHabilitado4 = response.paqueteHabilitado;
                              
                              this.updateGestanteSuppvMigrado(auxConLlenado.fum, auxConLlenado.idMadre);
                              
                            });
                          });

                        });
                      });
                    });
                  });
                });
              });

              break;
          }

        });
      });

    });
  }

  amPaqueteEdicion(nro, amPaquete){
    if(this.asignacionTitularSuppv != undefined){
      this.paqueteventana = amPaquete;
      this.ngModal.open(amPaquete, this.modalOptionsMediano);

      var auxPaqueteHabi = this.paqueteHabilitados.filter(c =>
        c.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString() == this.nroEmbarazoLista
        && c.controlSubsidio.primeraHabilitacion == true)[0];

        let fechaActual = new Date();
      var nroFoum = auxPaqueteHabi.numeroFormularioSuppv;
      switch (nro) {
        case 1:
          this.numeroPaqueteHabilitado = 1;

          var auxFech = new Date(this.fechaDesde + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
          }else{
            this.fechaLimitInicio = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }
          auxFech = new Date(this.fechaHasta + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitFin = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };
          }else{
            this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }

          if(this.fechaLimitInicio.year == this.fechaLimitFin.year &&
            this.fechaLimitInicio.month == this.fechaLimitFin.month &&
            this.fechaLimitInicio.day == this.fechaLimitFin.day){
            this.verFumRango = true;
          } else {
            this.verFumRango = false;
          }

          this.fechaDesdeNuevoEdicion = this.fechaDesde;
          this.fechaHastaNuevoEdicion = this.fechaHasta;

          this.fechaDesdeVigenciaNuevoEdicion = this.fechaDesdeVigencia;
          this.fechaHastaVigenciaNuevoEdicion = this.fechaHastaVigencia;

          if(this.paqueteHabilitado.idPaqueteHabilitado != undefined){
            this.titulomodal = 'Edición de Registro';
            this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;

            var fechaAux = new Date(this.paqueteHabilitado.controlSubsidio.fechaControl + ' 00:00:00');
            this.fechaControlMedico = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };

            if(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud != null){
              var auxPos = this.asignacionesCentroSalud.filter(
                x => x.idAsignacionCentrosalud == this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud.idAsignacionCentrosalud).length;
              if(auxPos == 0){
                this.asignacionesCentroSalud.push(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud);
              }
            }

            this.nuevo = false;
          }else{
            this.titulomodal = 'Nuevo Registro';
            this.fechaControlMedico = undefined;
            this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
            this.paqueteHabilitadoNuevoEdicion.numeroPaquete = this.numeroPaqueteHabilitado;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = new ControlSubsidio();
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estado = true;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion = false;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = auxPaqueteHabi.controlSubsidio.subsidio;
            this.nuevo = true;
          }
          break;
        case 2:
          this.numeroPaqueteHabilitado = 2;

          var auxFech = new Date(this.fechaDesde2 + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
          }else{
            this.fechaLimitInicio = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }
          auxFech = new Date(this.fechaHasta2 + ' 00:00:00');

          if(fechaActual >= auxFech){
            this.fechaLimitFin = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };
          }else{
            this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }

          if(this.fechaLimitInicio.year == this.fechaLimitFin.year &&
            this.fechaLimitInicio.month == this.fechaLimitFin.month &&
            this.fechaLimitInicio.day == this.fechaLimitFin.day){
            this.verFumRango = true;
          } else {
            this.verFumRango = false;
          }

          this.fechaDesdeNuevoEdicion = this.fechaDesde2;
          this.fechaHastaNuevoEdicion = this.fechaHasta2;

          this.fechaDesdeVigenciaNuevoEdicion = this.fechaDesdeVigencia2;
          this.fechaHastaVigenciaNuevoEdicion = this.fechaHastaVigencia2;

          if(this.paqueteHabilitado2.idPaqueteHabilitado != undefined){
            this.titulomodal = 'Edición de Registro';
            this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado2;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;

            var fechaAux = new Date(this.paqueteHabilitado2.controlSubsidio.fechaControl + ' 00:00:00');
            this.fechaControlMedico = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };

            if(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud != null){
              var auxPos = this.asignacionesCentroSalud.filter(
                x => x.idAsignacionCentrosalud == this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud.idAsignacionCentrosalud).length;
                if(auxPos == 0){
                  this.asignacionesCentroSalud.push(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud);
                }
            }

            this.nuevo = false;
          }else{
            this.titulomodal = 'Nuevo Registro';
            this.fechaControlMedico = undefined;
            this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
            this.paqueteHabilitadoNuevoEdicion.numeroPaquete = this.numeroPaqueteHabilitado;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = new ControlSubsidio();
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estado = true;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion = false;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = auxPaqueteHabi.controlSubsidio.subsidio;
            this.nuevo = true;
          }
          break;
        case 3:
          this.numeroPaqueteHabilitado = 3;

          var auxFech = new Date(this.fechaDesde3 + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
          }else{
            this.fechaLimitInicio = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }
          auxFech = new Date(this.fechaHasta3 + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitFin = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };
          }else{
            this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }

          if(this.fechaLimitInicio.year == this.fechaLimitFin.year &&
            this.fechaLimitInicio.month == this.fechaLimitFin.month &&
            this.fechaLimitInicio.day == this.fechaLimitFin.day){
            this.verFumRango = true;
          } else {
            this.verFumRango = false;
          }

          this.fechaDesdeNuevoEdicion = this.fechaDesde3;
          this.fechaHastaNuevoEdicion = this.fechaHasta3;

          this.fechaDesdeVigenciaNuevoEdicion = this.fechaDesdeVigencia3;
          this.fechaHastaVigenciaNuevoEdicion = this.fechaHastaVigencia3;

          if(this.paqueteHabilitado3.idPaqueteHabilitado != undefined){
            this.titulomodal = 'Edición de Registro';
            this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado3;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;

            var fechaAux = new Date(this.paqueteHabilitado3.controlSubsidio.fechaControl + ' 00:00:00');
            this.fechaControlMedico = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };

            if(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud != null){
              var auxPos = this.asignacionesCentroSalud.filter(
                x => x.idAsignacionCentrosalud == this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud.idAsignacionCentrosalud).length;
                if(auxPos == 0){
                  this.asignacionesCentroSalud.push(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud);
                }
            }

            this.nuevo = false;
          }else{
            this.titulomodal = 'Nuevo Registro';
            this.fechaControlMedico = undefined;
            this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
            this.paqueteHabilitadoNuevoEdicion.numeroPaquete = this.numeroPaqueteHabilitado;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = new ControlSubsidio();
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estado = true;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion = false;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = auxPaqueteHabi.controlSubsidio.subsidio;
            this.nuevo = true;
          }
          break;
        case 4:
          this.numeroPaqueteHabilitado = 4;

          var auxFech = new Date(this.fechaDesde4 + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
          }else{
            this.fechaLimitInicio = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }
          auxFech = new Date(this.fechaHasta4 + ' 00:00:00');
          if(fechaActual >= auxFech){
            this.fechaLimitFin = { year: Number(auxFech.getFullYear())
              , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };
          }else{
            this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
              , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate())};
          }

          if(this.fechaLimitInicio.year == this.fechaLimitFin.year &&
            this.fechaLimitInicio.month == this.fechaLimitFin.month &&
            this.fechaLimitInicio.day == this.fechaLimitFin.day){
            this.verFumRango = true;
          } else {
            this.verFumRango = false;
          }

          this.fechaDesdeNuevoEdicion = this.fechaDesde4;
          this.fechaHastaNuevoEdicion = this.fechaHasta4;

          this.fechaDesdeVigenciaNuevoEdicion = this.fechaDesdeVigencia4;
          this.fechaHastaVigenciaNuevoEdicion = this.fechaHastaVigencia4;

          if(this.paqueteHabilitado4.idPaqueteHabilitado != undefined){
            this.titulomodal = 'Edición de Registro';
            this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado4;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;

            var fechaAux = new Date(this.paqueteHabilitado4.controlSubsidio.fechaControl + ' 00:00:00');
            this.fechaControlMedico = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };

            if(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud != null){
              var auxPos = this.asignacionesCentroSalud.filter(
                x => x.idAsignacionCentrosalud == this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud.idAsignacionCentrosalud).length;
                if(auxPos == 0){
                  this.asignacionesCentroSalud.push(this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud);
                }
            }

            this.nuevo = false;
          }else{
            this.titulomodal = 'Nuevo Registro';
            this.fechaControlMedico = undefined;
            this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
            this.paqueteHabilitadoNuevoEdicion.numeroPaquete = this.numeroPaqueteHabilitado;
            this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv = nroFoum;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = new ControlSubsidio();
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estado = true;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion = false;
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = auxPaqueteHabi.controlSubsidio.subsidio;
            this.nuevo = true;
          }
          break;

      }

    }
    else{
      swal.fire(
        "Alerta!!",
        `<b>Mensaje:</b> : Debe de elegir una <b>Persona Autorizada</b> antes de continuar`,
        "warning"
      );
    }

  }

  eliminar(nro){
    if(this.asignacionTitularSuppv != undefined){
      swal.fire({
        title: `¿Está seguro de dar de Baja el Paquete número ${nro}?`,
        html:
        `Una vez dado de Baja, no podra realizar ninguna acción`,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#00acac',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Si, dar de baja!'
      })
      .then((result) => {
        if (result.value) {
          var auxPaqueteHabilitado = this.paqueteHabilitados
                  .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString() == this.nroEmbarazoLista
                  && c.controlSubsidio.primeraHabilitacion == true)[0];

          switch (nro) {
            case 2:
              this.paqueteHabilitado2.controlSubsidio.subsidio = auxPaqueteHabilitado.controlSubsidio.subsidio;
              this.paqueteHabilitado2.controlSubsidio.fechaControl = null;
              this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion = false;
              this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
              this.paqueteHabilitado2.controlSubsidio.estado = true;
              this.paqueteHabilitado2.numeroFormularioSuppv = '';
              this.paqueteHabilitado2.numeroPaquete = 2;

              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado2.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitado2.controlSubsidio = response.controlSubsidio;

                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado2)
                .subscribe((response) => {
                  this.paqueteHabilitado2 = response.paqueteHabilitado;

                  this.getAllPaqueteHabilitado();

                  swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');

                });

              });
              break;
            case 3:
              this.paqueteHabilitado3.controlSubsidio.subsidio = auxPaqueteHabilitado.controlSubsidio.subsidio;
              this.paqueteHabilitado3.controlSubsidio.fechaControl = null;
              this.paqueteHabilitado3.controlSubsidio.primeraHabilitacion = false;
              this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
              this.paqueteHabilitado3.controlSubsidio.estado = true;
              this.paqueteHabilitado3.numeroFormularioSuppv = '';
              this.paqueteHabilitado3.numeroPaquete = 3;

              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado3.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitado3.controlSubsidio = response.controlSubsidio;

                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado3)
                .subscribe((response) => {
                  this.paqueteHabilitado3 = response.paqueteHabilitado;

                  this.getAllPaqueteHabilitado();

                  swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');

                });

              });
              break;
            case 4:
              this.paqueteHabilitado4.controlSubsidio.subsidio = auxPaqueteHabilitado.controlSubsidio.subsidio;
              this.paqueteHabilitado4.controlSubsidio.fechaControl = null;
              this.paqueteHabilitado4.controlSubsidio.primeraHabilitacion = false;
              this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
              this.paqueteHabilitado4.controlSubsidio.estado = true;
              this.paqueteHabilitado4.numeroFormularioSuppv = '';
              this.paqueteHabilitado4.numeroPaquete = 4;

              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado4.controlSubsidio)
              .subscribe((response) => {
                this.paqueteHabilitado4.controlSubsidio = response.controlSubsidio;

                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado4)
                .subscribe((response) => {
                  this.paqueteHabilitado4 = response.paqueteHabilitado;

                  this.getAllPaqueteHabilitado();

                  swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');

                });

              });
              break;
          }

        }
      });

    }
    else{
      swal.fire(
        "Alerta!!",
        `<b>Mensaje:</b> : Debe de elegir una <b>Persona Autorizada</b> antes de continuar`,
        "warning"
      );
    }
  }

  getEmabarazo(nroEmbarazoLista) {
    this.asignacionCentroSaludMostrar = new AsignacionCentroSalud();
    this.asignacionCentroSaludMostrar.centroSalud = new CentroSalud();
    this.asignacionCentroSaludMostrar.centroSalud.municipio = new Municipio();
    this.asignacionCentroSaludMostrar.centroSalud.municipio.provincia = new Provincia();
    this.asignacionCentroSaludMostrar.centroSalud.municipio.provincia.departamento = new Departamento();
    
    this.paqueteHabilitado = new PaqueteHabilitado();
    this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado2 = new PaqueteHabilitado();
    this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado3 = new PaqueteHabilitado();
    this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado4 = new PaqueteHabilitado();
    this.paqueteHabilitado4.controlSubsidio = new ControlSubsidio();

    this.entregaPaquete = new EntregaPaquete();
    this.entregaPaquete.fechaEntrega = "";
    this.entregaPaquete.puntoDistribucionSedem = new PuntoDistribucionSedem();
    this.entregaPaquete.puntoDistribucionSedem.nombre = "";
    this.entregaPaquete2 = new EntregaPaquete();
    this.entregaPaquete2.fechaEntrega = "";
    this.entregaPaquete2.puntoDistribucionSedem = new PuntoDistribucionSedem();
    this.entregaPaquete2.puntoDistribucionSedem.nombre = "";
    this.entregaPaquete3 = new EntregaPaquete();
    this.entregaPaquete3.fechaEntrega = "";
    this.entregaPaquete3.puntoDistribucionSedem = new PuntoDistribucionSedem();
    this.entregaPaquete3.puntoDistribucionSedem.nombre = "";
    this.entregaPaquete4 = new EntregaPaquete();
    this.entregaPaquete4.fechaEntrega = "";
    this.entregaPaquete4.puntoDistribucionSedem = new PuntoDistribucionSedem();
    this.entregaPaquete4.puntoDistribucionSedem.nombre = "";

    this.detalleCausa = new DetalleCausa();
    this.detalleCausa.causa = new Causa();
    this.asignacionTitularSuppv = undefined;
    this.chFondo1 = "";
    this.chFondo2 = "";
    this.chFondo3 = "";
    this.chFondo4 = "";
    this.colorHabilitado1 = 'panel panel-success';
    this.colorHabilitado2 = 'panel panel-info';
    this.colorHabilitado3 = 'panel panel-warning';
    this.colorHabilitado4 = 'panel panel-primary';

    if(nroEmbarazoLista != ''){
      var ltControles = this.paqueteHabilitados
          .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo == nroEmbarazoLista);

      if (ltControles.length > 0){
        var auxpaqueteHabilitado = this.paqueteHabilitados
            .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo == nroEmbarazoLista)[0];

        this.devTitular(auxpaqueteHabilitado.controlSubsidio.subsidio.idSubsidio);

        this.vistaFUM = auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion.toString();
        this.vistaFUP = '';
        if(auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimoParto != undefined){
          this.vistaFUP = auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimoParto.toString();
        }
        this.vistaTalla = auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.talla.toString();
        this.vistaARO = 'NO';
        if(auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.aro){
          this.vistaARO = 'SI';
        }
        this.vistaHabilitacion = auxpaqueteHabilitado.controlSubsidio.subsidio.fechaHabilitacion.toString();
        this.tipoArea = auxpaqueteHabilitado.controlSubsidio.subsidio.tipoArea.descripcion;

        this.vistaConclusion = '';
        this.verBotonTitularSuppv = false;
        if(auxpaqueteHabilitado.controlSubsidio.subsidio.fechaConclusion != undefined){
          this.verBotonTitularSuppv = true;
          this.vistaConclusion = auxpaqueteHabilitado.controlSubsidio.subsidio.fechaConclusion.toString();

          this.detalleCausaService.getDetalleCausaPorSubsidio(auxpaqueteHabilitado.controlSubsidio.subsidio.idSubsidio)
          .subscribe((response) => {
            if(response.mensaje == 'OK'){
              this.detalleCausa = response.detalleCausa;
            }
            else {
              this.detalleCausa.causa.descripcion = "SUBSIDIO FINALIZADO";
            }

            this.verSuspencionSubsidio = false;
            this.verBotonEditarPaquete1 = false;
            this.verBotonEditarPaquete2 = false;
            this.verBotonEditarPaquete3 = false;
            this.verBotonEditarPaquete4 = false;
            this.verBotonEliminarPaquete1 = false;
            this.verBotonEliminarPaquete2 = false;
            this.verBotonEliminarPaquete3 = false;
            this.verBotonEliminarPaquete4 = false;
          });
        }
        else {
          this.verSuspencionSubsidio = true;
          this.verBotonEditarPaquete1 = true;
          this.verBotonEditarPaquete2 = true;
          this.verBotonEditarPaquete3 = true;
          this.verBotonEditarPaquete4 = true;
          this.verBotonEliminarPaquete1 = true;
          this.verBotonEliminarPaquete2 = true;
          this.verBotonEliminarPaquete3 = true;
          this.verBotonEliminarPaquete4 = true;
        }

        this.controlSubsidioService.getGeneraCronogramaSuppv(
          auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion)
        .subscribe((response) => {
          this.rangoFechaPaquetes = response;

          this.rangoFechaPaquetes.forEach(element => {
            switch (element.numeroPaquete) {
              case 1:
                this.fechaDesde = element.fechaDesde;
                this.fechaHasta = element.fechaHasta;
                break;
              case 2:
                this.fechaDesde2 = element.fechaDesde;
                this.fechaHasta2 = element.fechaHasta;
                break;
              case 3:
                this.fechaDesde3 = element.fechaDesde;
                this.fechaHasta3 = element.fechaHasta;
                break;
              case 4:
                this.fechaDesde4 = element.fechaDesde;
                this.fechaHasta4 = element.fechaHasta;
                break;
              default:
                break;
            }
          });

        });

        ltControles.forEach(element => {
          switch (element.numeroPaquete) {
            case 1:
              this.paqueteHabilitado = element;

              this.chFondo1 = this.colorHabilitadoFondo1;
              if(this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio != 'INHABILITADO'){

                this.entregaPaqueteService.getEntregaPaquete(this.paqueteHabilitado)
                .subscribe((response) => {
                  if(this.paqueteHabilitado.asignacionCentroSalud != null){
                    this.asignacionCentroSaludMostrar = this.paqueteHabilitado.asignacionCentroSalud;
                  }
                  this.colorHabilitado1 = 'panel panel-success';
                  if(response.mensaje == 'OK'){
                    this.entregaPaquete = response.entregaPaquete;
                    
                    this.verBotonEditarPaquete1 = false;
                    this.verBotonEliminarPaquete1 = false;
                  }
                  else if(this.paqueteHabilitado.controlSubsidio.primeraHabilitacion){
                      this.verBotonEliminarPaquete1 = false;
                  }
                });
              }else{
                this.verBotonEditarPaquete1 = false;
                this.verBotonEliminarPaquete1 = false;
                this.colorHabilitado1 = 'bg-gray';
              }

              break;
            case 2:
              this.paqueteHabilitado2 = element;
              
              this.chFondo2 = this.colorHabilitadoFondo2;
              if(this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio != 'INHABILITADO'){

                this.entregaPaqueteService.getEntregaPaquete(this.paqueteHabilitado2)
                .subscribe((response) => {
                  if(this.paqueteHabilitado2.asignacionCentroSalud != null){
                    this.asignacionCentroSaludMostrar = this.paqueteHabilitado2.asignacionCentroSalud;
                  }
                  this.colorHabilitado2 = 'panel panel-info';
                  if(response.mensaje == 'OK'){
                    this.entregaPaquete2 = response.entregaPaquete;
                    
                    this.verBotonEditarPaquete2 = false;
                    this.verBotonEliminarPaquete2 = false;
                  }
                  else if(this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion){
                      this.verBotonEliminarPaquete2 = false;
                  }
                });
              }else{
                this.verBotonEditarPaquete2 = false;
                this.verBotonEliminarPaquete2 = false;
                this.colorHabilitado2 = 'bg-gray';
              }

              break;
            case 3:
              this.paqueteHabilitado3 = element;

              this.chFondo3 = this.colorHabilitadoFondo3;
              if(this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio != 'INHABILITADO'){

                this.entregaPaqueteService.getEntregaPaquete(this.paqueteHabilitado3)
                .subscribe((response) => {
                  if(this.paqueteHabilitado3.asignacionCentroSalud != null){
                    this.asignacionCentroSaludMostrar = this.paqueteHabilitado3.asignacionCentroSalud;
                  }
                  this.colorHabilitado3 = 'panel panel-warning';
                  if(response.mensaje == 'OK'){
                    this.entregaPaquete3 = response.entregaPaquete;
                    
                    this.verBotonEditarPaquete3 = false;
                    this.verBotonEliminarPaquete3 = false;
                  }
                  else if(this.paqueteHabilitado3.controlSubsidio.primeraHabilitacion){
                      this.verBotonEliminarPaquete3 = false;
                  }
                });
              }else{
                this.verBotonEditarPaquete3 = false;
                this.verBotonEliminarPaquete3 = false;
                this.colorHabilitado3 = 'bg-gray';
              }

              break;
            case 4:
              this.paqueteHabilitado4 = element;

              this.chFondo4 = this.colorHabilitadoFondo4;
              if(this.paqueteHabilitado4.controlSubsidio.estadoControlSubsidio != 'INHABILITADO'){

                this.entregaPaqueteService.getEntregaPaquete(this.paqueteHabilitado4)
                .subscribe((response) => {
                  if(this.paqueteHabilitado4.asignacionCentroSalud != null){
                    this.asignacionCentroSaludMostrar = this.paqueteHabilitado4.asignacionCentroSalud;
                  }
                  this.colorHabilitado4 = 'panel panel-primary';
                  if(response.mensaje == 'OK'){
                    this.entregaPaquete4 = response.entregaPaquete;
                    
                    this.verBotonEditarPaquete4 = false;
                    this.verBotonEliminarPaquete4 = false;
                  }
                  else if(this.paqueteHabilitado4.controlSubsidio.primeraHabilitacion){
                      this.verBotonEliminarPaquete4 = false;
                  }
                });
              }else{
                this.verBotonEditarPaquete4 = false;
                this.verBotonEliminarPaquete4 = false;
                this.colorHabilitado4 = 'bg-gray';
              }

              break;
              default:
              break;
          }
        });
      }

      this.verControlesHabilitados = true;
    }
    else{
      this.verControlesHabilitados = false;
      this.vistaFUM = '';
      this.vistaFUP = '';
      this.vistaTalla = '';
      this.vistaARO = '';
      this.vistaHabilitacion = '';
      this.vistaConclusion = '';

    }
  }

  asignarTitular(nro){
    if(nro == 1){
      swal.fire({
        title: 'Pregunta',
        html: `¿Está seguro de asignar una nueva <b>Persona Autorizada</b>?`,
        icon: 'question',
        showCancelButton: true,
        cancelButtonColor: '#d33',
        cancelButtonText: 'NO',
        confirmButtonColor: '#00acac',
        confirmButtonText: 'SI'
      })
      .then((result) => {
        if (result.value) {
          this.cambiarTitular();
        }
      });
    }
    else{
      this.cambiarTitular();
    }

  }

  cambiarTitular(){
    var lt = this.nroEmbarazosLista.filter(c => c != '');
    var may = lt[0];
    lt.forEach(element => {
      if(element > may)
        may = element;
    });
    var paqueteHabilitadoAux = this.paqueteHabilitados
      .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString() == may)[0];

    if(this.menorDeEdadMensaje != 'BENEFICIARIA MENOR DE EDAD'){
      swal.fire({
        title: 'Pregunta',
        html: `¿Desea asignar como Persona Autorizada a la misma beneficiaria? <p><b>${this.beneficiarioCondicion.beneficiario.primerApellido} ${this.beneficiarioCondicion.beneficiario.segundoApellido} ${this.beneficiarioCondicion.beneficiario.nombres}</b>`,
        icon: 'question',
        showCancelButton: true,
        cancelButtonColor: '#00acac',
        cancelButtonText: 'No, nueva Persona Autorizada',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si, la misma beneficiaria'
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.titular.beneficiario = paqueteHabilitadoAux.controlSubsidio.subsidio.embarazo.beneficiarioCondicion.beneficiario;

          this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(paqueteHabilitadoAux.controlSubsidio.subsidio.idSubsidio)
          .subscribe((response) => {
            this.asignacionTitularesSuppv = response as AsignacionTitularSuppv[];

            if(this.asignacionTitularesSuppv.length > 0){//tiene asignado por lo menos a 1 titular

              var auxasignacionesTitular = this.asignacionTitularesSuppv.filter(
                asignacionTitularSuppv => asignacionTitularSuppv.titular.beneficiario.idpersona == this.titular.beneficiario.idpersona)[0];
              if(auxasignacionesTitular != undefined){//el titular ya fue asignado anteriormente
                this.asignacionTitularesSuppv.forEach(element => {//todos los titulares se los da de baja
                  if(element.titular.idTitular != auxasignacionesTitular.titular.idTitular){
                    element.estado = false;
                    this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                    .subscribe((response) => {

                    });
                  }
                });

                auxasignacionesTitular.estado = true;
                this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(auxasignacionesTitular)
                .subscribe((response) => {
                  this.getAllPaqueteHabilitado();

                  swal.fire({
                    title: 'Nuevo Registro',
                    html:
                    `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                    icon: 'success',
                    confirmButtonColor: '#3085d6',
                    confirmButtonText: 'Si'
                  })
                  .then((result) => {

                  });
                });

              }
              else{//no fue asignado como titular al SUPPV
                this.asignacionTitularesSuppv.forEach(element => {//todos los titulares se los da de baja
                  if(element.titular.idTitular != auxasignacionesTitular.titular.idTitular){
                    element.estado = false;
                    this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                    .subscribe((response) => {

                    });
                  }
                });

                this.titularService.createTitular(this.titular)
                .subscribe((response) => {
                  this.titular = response.titular;

                  var beneficiarioCondicion = new BeneficiarioCondicion();
                  beneficiarioCondicion.beneficiario = this.titular.beneficiario;
                  beneficiarioCondicion.estado = true;
                  beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;

                  this.beneficiarioCondicionService.createBeneficiarioCondicion(beneficiarioCondicion)
                  .subscribe((response) => {
                    this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                    this.asignacionTitularSuppv.titular = this.titular;
                    this.asignacionTitularSuppv.subsidio = paqueteHabilitadoAux.controlSubsidio.subsidio;
                    this.asignacionTitularSuppv.estado = true;

                    this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                    .subscribe((response) => {
                      this.getAllPaqueteHabilitado();

                      swal.fire({
                        title: 'Nuevo Registro',
                        html:
                        `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                        icon: 'success',
                        confirmButtonColor: '#3085d6',
                        confirmButtonText: 'Si'
                      })
                      .then((result) => {

                      });

                    });

                  });
                });

              }

            }
            else{//no tiene asignado un titular
              this.titularService.createTitular(this.titular)
              .subscribe((response) => {
                this.titular = response.titular;

                var beneficiarioCondicion = new BeneficiarioCondicion();
                beneficiarioCondicion.beneficiario = this.titular.beneficiario;
                beneficiarioCondicion.estado = true;
                beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;

                this.beneficiarioCondicionService.createBeneficiarioCondicion(beneficiarioCondicion)
                .subscribe((response) => {

                  this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                  this.asignacionTitularSuppv.titular = this.titular;
                  this.asignacionTitularSuppv.subsidio = paqueteHabilitadoAux.controlSubsidio.subsidio;
                  this.asignacionTitularSuppv.estado = true;

                  this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                  .subscribe((response) => {
                    this.getAllPaqueteHabilitado();

                    swal.fire({
                      title: 'Nuevo Registro',
                      html:
                      `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                      icon: 'success',
                      confirmButtonColor: '#3085d6',
                      confirmButtonText: 'Si'
                    })
                    .then((result) => {

                    });

                  });

                });

              });

            }

          });

        }
        else{
          this.router.navigate([this.rutaTitular,paqueteHabilitadoAux.controlSubsidio.subsidio.idSubsidio]);
        }
      });
    }
    else{
      swal.fire({
        title: 'No tiene asignado a una Persona Autorizada',
        html: `¿Desea asignarla ahora?`,
        icon: 'question',
        showCancelButton: true,
        cancelButtonColor: '#00acac',
        cancelButtonText: 'No',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      })
      .then((result) => {
        if (result.isConfirmed) {
          this.router.navigate([this.rutaTitular,paqueteHabilitadoAux.controlSubsidio.subsidio.idSubsidio]);
        }
      });
    }
  }

  verDatosHistoricos(){
    this.verHistoricoVisible = true;
    this.corresponsabilidadesSuppv = [];

    this.madresSuppvMigraciones = [];
    this.madresSuppvMigracionService.getbuscaGestanteSuppvMigrado(this.beneficiarioCondicion.beneficiario.idBeneficiarioMigrado)
    .subscribe((response) => {
      this.madresSuppvMigraciones = response;

      if(response.length > 0){
        var auxMigrado = this.madresSuppvMigraciones[0];
        var auxMasMigrado = this.madresSuppvMigraciones.filter(aux => aux.fum != auxMigrado.fum).length;
        if(auxMasMigrado == 0){

          var noEncontrados = this.madresSuppvMigraciones.filter(aux => aux.permitido == 'NO').length;
          if(noEncontrados == 0){
            if(this.madresSuppvMigraciones[0].idCorresponsabilidadMadre != null){
              this.crearSubsidioMigrado(this.madresSuppvMigraciones);
            }
            else{
              //La estatura promedio de las mujeres en Bolivia es 153,4 centímetros (cm). La talla aumentó 1,2 centímetros
              //comparando los registros de entre 2008 y 2016. Las más altas están en Santa Cruz,
              //después se ubican las nacidas en Beni y Tarija.
              this.madresSuppvMigraciones.forEach(element => {
                element.tallaCm = 153.4;
                element.embarazo = "ÚNICO";
              });
              this.crearSubsidioMigrado(this.madresSuppvMigraciones);
            }
          }
        }
        else{
          //hay diferencia y solo mostramos para que elija
          this.madresSuppvMigraciones = this.madresSuppvMigraciones
              .filter(aux => aux.fum == auxMigrado.fum && aux.permitido == 'SI');
          if(this.madresSuppvMigraciones != undefined){
            if(this.madresSuppvMigraciones[0].idCorresponsabilidadMadre != null){
              this.crearSubsidioMigrado(this.madresSuppvMigraciones);
            }
            else{
              //La estatura promedio de las mujeres en Bolivia es 153,4 centímetros (cm). La talla aumentó 1,2 centímetros
              //comparando los registros de entre 2008 y 2016. Las más altas están en Santa Cruz,
              //después se ubican las nacidas en Beni y Tarija.
              this.madresSuppvMigraciones.forEach(element => {
                element.tallaCm = 153.4;
                element.embarazo = "ÚNICO";
              });
              this.crearSubsidioMigrado(this.madresSuppvMigraciones);
            }
          }
        }
      }
    });

    this.verBeneficiariaTitularSuppv = true;
    this.verDatosTitularSuppv = true;
    this.verTitularSuppv = false;
    this.verBotonTitularSuppv= true;

    this.verControlesSUPPV = true;

    this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
  }

  verificaEmbarazoBJA(control){
    this.verHistoricoVisible = false;
    var auxNroConcluso = this.paqueteHabilitados.filter(
      paqueteHabilitado => paqueteHabilitado.controlSubsidio.primeraHabilitacion == true
      && paqueteHabilitado.controlSubsidio.subsidio.fechaConclusion != undefined).length;

    var auxNroTotal = this.paqueteHabilitados.filter(
      paqueteHabilitado => paqueteHabilitado.controlSubsidio.primeraHabilitacion == true).length;

    if(auxNroTotal > 0){
      if(auxNroConcluso == auxNroTotal){
        if(control == 'VERIFICAR'){
          this.verControlesSUPPV = true;
          this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
        }
        else {
          this.verControlesSUPPV = false;
        }
      }
      else {
        this.verNuevosRegistros();
        swal.fire(
          "Alerta!!",
          `<b>Mensaje:</b> : Existen Subsidios que no fueron Finalizados`,
          "warning"
        );
      }
    }
    else{
      this.verBeneficiariaTitularSuppv = true;
      this.verDatosTitularSuppv = true;
      this.verTitularSuppv = false;
      this.verBotonTitularSuppv= true;

      this.verControlesSUPPV = true;
    }
  }

  verNuevosRegistros(){
    this.paqueteHabilitadoService.getPaqueteHabilitadoBeneficiario(this.beneficiarioCondicion.beneficiario.idpersona)
    .subscribe((response) => {
      this.paqueteHabilitados = response;

      if(response.length == 0){//no existe ningun subsidio
        swal.fire({
          title: 'Mensaje',
          html:
          `<b>No existe registros de S.U.P.P.V. en el sistema.</b>`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {

        });

        this.verBeneficiariaTitularSuppv = true;
        this.verDatosTitularSuppv = true;
        this.verTitularSuppv = false;
        this.verBotonTitularSuppv= true;

        this.verControlesSUPPV = true;

        this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
      }
      else{//existe por lo menos 1 subsidio
        this.verControlesSUPPV = false;

        var ltDuplicados = new Array();
        this.paqueteHabilitados.forEach(element => {
          ltDuplicados.push(element.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString());
        });
        this.nroEmbarazosLista = ltDuplicados.filter((item,index)=>{
          return ltDuplicados.indexOf(item) === index;
        });
        this.totalEmbarazo = this.nroEmbarazosLista.length;
        var mayorEmbarazo = this.nroEmbarazosLista[this.nroEmbarazosLista.length - 1];
        this.nroEmbarazoLista = mayorEmbarazo.toString();
        this.getEmabarazo(mayorEmbarazo);
      }
    });
  }

  verDatosGestante(mdVerGestante) {
    this.bloquearDatos = true;
    this.validarCamposTipoDocumentoBeneficiario(this.beneficiarioCondicion.beneficiario.tipoDocumento);
    var pEdad = this.calculoEdad(this.beneficiarioCondicion.beneficiario.fechaNacimiento);
    this.edadPersona = pEdad;
    this.ngModal.open(mdVerGestante, this.modalOptionsGrande);
    this.titulomodal = "Datos de la Gestante";
    this.nuevo = true;
  }

  verDatosTitular(mdVerTitular){
    this.bloquearDatos = true;
    this.validarCamposTipoDocumentoTitular(this.titular.beneficiario.tipoDocumento);
    var pEdad = this.calculoEdad(this.titular.beneficiario.fechaNacimiento);
    this.edadPersona = pEdad;
    this.ngModal.open(mdVerTitular, this.modalOptionsGrande);
    this.titulomodal = "Datos de la persona autorizada";

    var auxpaqueteHabilitado = this.paqueteHabilitados
            .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString() == this.nroEmbarazoLista)[0];
    this.detalleAutorizacionTitularSubsidioService.getDetalleAutorizacionTitularSubsidioPorIdSubsidioAndIdTitular(
      auxpaqueteHabilitado.controlSubsidio.subsidio.idSubsidio,this.titular.idTitular)
    .subscribe((response) => {
      if(response.mensaje == 'OK'){
        this.detalleAutorizacionTitularSubsidio = response.detalleAutorizacionTitularSubsidio;

      } else{
        this.detalleAutorizacionTitularSubsidio = new DetalleAutorizacionTitularSubsidio();
        this.detalleAutorizacionTitularSubsidio.causaAutorizacionSubsidio = new CausaAutorizacionSubsidio();
        this.detalleAutorizacionTitularSubsidio.parentesco = new Parentesco();
      }
    });

    this.nuevo = true;
  }

  compararTipoDocumento(o1: TipoDocumento, o2: TipoDocumento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoDocumento === o2.idTipoDocumento;
  }

  compararGenero(o1: Genero, o2: Genero): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararPais(o1: Pais, o2: Pais): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPais === o2.idPais;
  }

  validarCamposTipoDocumentoTitular(tipoDocumento) {
    if (tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD' || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO DE BARRAS'
      || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO QR') {
      if(this.asignacionTitularSuppv.titular.beneficiario.nroDocumento.indexOf("e-") != -1
        || this.asignacionTitularSuppv.titular.beneficiario.nroDocumento.indexOf("E-") != -1){
        this.asignacionTitularSuppv.titular.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];

        this.mostrarComplemento = false;
        this.mostrarExtension = false;
      }
      else {
        this.mostrarComplemento = true;
        if(this.asignacionTitularSuppv.titular.beneficiario.tipoDocumento != null){
          if(this.asignacionTitularSuppv.titular.beneficiario.tipoDocumento.tipoDocumento != 'CEDULA DE IDENTIDAD CODIGO QR'){
            this.mostrarExtension = true;
          }
          else{
            this.mostrarExtension = false;
          }
        }
        else{
          this.mostrarExtension = false;
          this.asignacionTitularSuppv.titular.beneficiario.extension = null;
        }
      }
    } else {
      this.mostrarComplemento = false;
      this.mostrarExtension = false;
    }
  }

  validarCamposTipoDocumentoBeneficiario(tipoDocumento) {
    if (tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD' || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO DE BARRAS'
      || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO QR') {
      if(this.beneficiarioCondicion.beneficiario.nroDocumento.indexOf("e-") != -1
        || this.beneficiarioCondicion.beneficiario.nroDocumento.indexOf("E-") != -1){
        this.beneficiarioCondicion.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];

        this.mostrarComplemento = false;
        this.mostrarExtension = false;
      }
      else {
        this.mostrarComplemento = true;
        if(this.beneficiarioCondicion.beneficiario.tipoDocumento != null){
          if(this.beneficiarioCondicion.beneficiario.tipoDocumento.tipoDocumento != 'CEDULA DE IDENTIDAD CODIGO QR'){
            this.mostrarExtension = true;
          }
          else{
            this.mostrarExtension = false;
          }
        }
        else{
          this.mostrarExtension = false;
          this.beneficiarioCondicion.beneficiario.extension = null;
        }
      }
    } else {
      this.mostrarComplemento = false;
      this.mostrarExtension = false;
    }
  }

  compararCausaAutorizacionSubsidio(o1: CausaAutorizacionSubsidio, o2: CausaAutorizacionSubsidio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararParentesco(o1: Parentesco, o2: Parentesco): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParentesco === o2.idParentesco;
  }

  //manejo de paquetes modal NUEVO PAQUETE//
  verificarFechaControl(){
    if(this.fechaControlMedico != undefined && this.fechaFUM != undefined && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.tipoArea){
      //parametro tentativo del número de embarazo
      if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo > 0
        && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo < 15){
        //parametro tentativo de la TALLA
        if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla > 70
          && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla < 250){
            //tipo de embarazo requerido
            if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.tipoEmbarazo != undefined){
              this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl = formatdatepicker(this.fechaControlMedico);
              this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion = formatdatepicker(this.fechaFUM);

              if(this.fechaFUP != undefined){
                if(this.fechaFUP.year.toString() != 'NaN'){
                  this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimoParto = formatdatepicker(this.fechaFUP);
                }
              }

              if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion != null
                && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl != null){

                  this.controlSubsidioService.getCalculaRangoFechasHabilitacion(
                    this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion
                    ,this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl)
                  .subscribe((response) => {
                    if(response.mensaje == 'OK'){

                      var fech1 = new Date(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion+' 00:00:00');
                      this.fechaFUM = { year: Number(fech1.getFullYear())
                        , month: Number(fech1.getMonth())+1, day: Number(fech1.getDate()) };
                      if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimoParto != undefined){
                        var fech2 = new Date(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimoParto+' 00:00:00');
                        this.fechaFUP = { year: Number(fech2.getFullYear())
                          , month: Number(fech2.getMonth())+1, day: Number(fech2.getDate()) };
                      }
                      else{
                        this.fechaFUP = undefined;
                      }

                      this.numeroPaqueteHabilitado = response.nroPaquete;
                      this.mesGestacionActual = response.mesGestacion;
                      this.fechaDesde = response.fechaDesde;
                      this.fechaHasta = response.fechaHasta;

                      this.paqueteHabilitadoNuevoEdicion.numeroPaquete = response.nroPaquete;
                      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.fechaHabilitacion =
                          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl;
                      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.estado = true;
                      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion = true;
                      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estadoControlSubsidio = 'HABILITADO';
                      this.paqueteHabilitadoNuevoEdicion.controlSubsidio.estado = true;

                      this.controlSubsidioService.getGeneraCronogramaSuppv(
                        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion)
                      .subscribe((response2) => {
                        if(response2.length > 0){
                          this.rangoFechaPaquetes = response2;
                        }
                      });
                    }
                    else{
                      swal.fire(
                        "Alerta!!",
                        `<b>Mensaje:</b> : ${response.mensaje}`,
                        "warning"
                      );
                    }
                  });
              }

            }
            else{
              swal.fire(
                "Alerta!!",
                `<b>Mensaje:</b> : <b>Debe de elegir el Tipo de Embarazo`,
                "warning"
              );
            }
          }
          else{
            swal.fire(
              "Alerta!!",
              `<b>Mensaje:</b> : <b>La Talla en centímetros<b> no es válido`,
              "warning"
            );
          }
        }
        else{
          swal.fire(
            "Alerta!!",
            `<b>Mensaje:</b> : El <b>Número de Embarazo</b> no es válido`,
            "warning"
          );
        }
    }
    else{
      swal.fire(
        "Alerta!!",
        `<b>Mensaje:</b> : Debe de proporcionar fechas validas para la <b>Fecha Ultima Menstruación</b> y <b>Fecha Médico</b>,
        como tambien debe seleccionar el el <b>Area</b> donde vive`,
        "warning"
      );
    }
  }

  aceptarCronogramaGestacionario(){
    var aux = new Date(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl + ' 00:00:00');
    aux.setDate(aux.getDate() + this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.tipoArea.diasLimiteRecojo);
    this.fechaHastaVigenciaNuevoEdicion = aux.getFullYear().toString()
        + "-" + (((aux.getMonth() + 1) > 10) ? (aux.getMonth() + 1).toString() : "0" + (aux.getMonth() + 1).toString())
        + "-" + ((aux.getDate() > 10) ? aux.getDate().toString() : "0" + aux.getDate().toString());
    this.verControlesModal = true;
    this.verControlFechaMedico = true;
    this.nuevo = true;
  }

  create(): void {
    if ( this.estadoBoton ) {
      if((this.fechaFUM != undefined || this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion != undefined)
        && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo != undefined
        && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla != undefined
        && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.tipoEmbarazo != undefined
        && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.aro != undefined
        && this.fechaControlMedico != undefined
        && this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv != undefined
        && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.tipoArea){
          // parametro tentativo del número de embarazo
          if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo > 0
            && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo < 15){
            //parametro tentativo de la TALLA
            if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla > 70
              && this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.talla < 280){

                var nroEmbarazoDuplicado = this.nroEmbarazosLista.filter(
                  c => c == this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString());
                if(nroEmbarazoDuplicado.length == 0){
                  swal.fire({
                    title: 'Pregunta',
                    text: '¿Está seguro de habilitar el Paquete?',
                    icon: 'question',
                    showCancelButton: true,
                    confirmButtonColor: '#00acac',
                    cancelButtonColor: '#d33',
                    confirmButtonText: 'SI'
                  })
                  .then((result) => {
                    if (result.value) {
                      this.estadoBoton = false;
                      this.embarazoService.createEmbarazo(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo)
                      .subscribe((response) => {
                        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo = response.embarazo;
                        this.subsidioService.createSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio)
                        .subscribe((response) => {
                          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = response.subsidio;

                          //se construye los paquetes que perdio y se registra el primer paquete
                          switch (this.paqueteHabilitadoNuevoEdicion.numeroPaquete) {
                            case 1:
                              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                              .subscribe((response) => {
                                this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;

                                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                                .subscribe((response) => {
                                  this.paqueteHabilitado = response.paqueteHabilitado;

                                  //if(this.menorDeEdadMensaje != 'BENEFICIARIA MENOR DE EDAD'){
                                    this.asignarTitularPrimerPaquete();
                                  //}
                                  this.getAllPaqueteHabilitado();
                                  this.close();
                                  this.mostrarMensajeRegistroControles(response.paqueteHabilitado.numeroFormularioSuppv, response.mensaje);
                                });
                              });
                              break;
                            case 2:
                              this.paqueteHabilitado = new PaqueteHabilitado();
                              this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
                              this.paqueteHabilitado.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                              this.paqueteHabilitado.controlSubsidio.fechaControl = null;
                              this.paqueteHabilitado.controlSubsidio.primeraHabilitacion = false;
                              this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                              this.paqueteHabilitado.controlSubsidio.estado = true;
                              this.paqueteHabilitado.numeroFormularioSuppv = '';
                              this.paqueteHabilitado.numeroPaquete = 1;

                              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
                              .subscribe((response) => {
                                this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
                                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
                                .subscribe((response) => {
                                  this.paqueteHabilitado = response.paqueteHabilitado;
                                  //continuar

                                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                                  .subscribe((response) => {
                                    this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;

                                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                                    .subscribe((response) => {
                                      this.paqueteHabilitado2 = response.paqueteHabilitado;

                                      //if(this.menorDeEdadMensaje != 'BENEFICIARIA MENOR DE EDAD'){
                                        this.asignarTitularPrimerPaquete();
                                      //}
                                      this.getAllPaqueteHabilitado();
                                      this.close();
                                      this.mostrarMensajeRegistroControles(response.paqueteHabilitado.numeroFormularioSuppv, response.mensaje);
                                    });
                                  });
                                });
                              });

                              break;
                            case 3:
                              this.paqueteHabilitado = new PaqueteHabilitado();
                              this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
                              this.paqueteHabilitado.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                              this.paqueteHabilitado.controlSubsidio.fechaControl = null;
                              this.paqueteHabilitado.controlSubsidio.primeraHabilitacion = false;
                              this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                              this.paqueteHabilitado.controlSubsidio.estado = true;
                              this.paqueteHabilitado.numeroFormularioSuppv = '';
                              this.paqueteHabilitado.numeroPaquete = 1;

                              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
                              .subscribe((response) => {
                                this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
                                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
                                .subscribe((response) => {
                                  this.paqueteHabilitado = response.paqueteHabilitado;
                                  //continuar

                                  this.paqueteHabilitado2 = new PaqueteHabilitado();
                                  this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
                                  this.paqueteHabilitado2.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                                  this.paqueteHabilitado2.controlSubsidio.fechaControl = null;
                                  this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion = false;
                                  this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                                  this.paqueteHabilitado2.controlSubsidio.estado = true;
                                  this.paqueteHabilitado2.numeroFormularioSuppv = '';
                                  this.paqueteHabilitado2.numeroPaquete = 2;

                                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado2.controlSubsidio)
                                  .subscribe((response) => {
                                    this.paqueteHabilitado2.controlSubsidio = response.controlSubsidio;
                                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado2)
                                    .subscribe((response) => {
                                      this.paqueteHabilitado2 = response.paqueteHabilitado;
                                      //continuar

                                      this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                                      .subscribe((response) => {
                                        this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;

                                        this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                                        .subscribe((response) => {
                                          this.paqueteHabilitado3 = response.paqueteHabilitado;

                                          //if(this.menorDeEdadMensaje != 'BENEFICIARIA MENOR DE EDAD'){
                                            this.asignarTitularPrimerPaquete();
                                          //}
                                          this.getAllPaqueteHabilitado();
                                          this.close();
                                          this.mostrarMensajeRegistroControles(response.paqueteHabilitado.numeroFormularioSuppv, response.mensaje);
                                        });
                                      });

                                    });
                                  });
                                });
                              });

                              break;
                            case 4:
                              this.paqueteHabilitado = new PaqueteHabilitado();
                              this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
                              this.paqueteHabilitado.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                              this.paqueteHabilitado.controlSubsidio.fechaControl = null;
                              this.paqueteHabilitado.controlSubsidio.primeraHabilitacion = false;
                              this.paqueteHabilitado.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                              this.paqueteHabilitado.controlSubsidio.estado = true;
                              this.paqueteHabilitado.numeroFormularioSuppv = '';
                              this.paqueteHabilitado.numeroPaquete = 1;

                              this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
                              .subscribe((response) => {
                                this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
                                this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
                                .subscribe((response) => {
                                  this.paqueteHabilitado = response.paqueteHabilitado;
                                  //continuar

                                  this.paqueteHabilitado2 = new PaqueteHabilitado();
                                  this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
                                  this.paqueteHabilitado2.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                                  this.paqueteHabilitado2.controlSubsidio.fechaControl = null;
                                  this.paqueteHabilitado2.controlSubsidio.primeraHabilitacion = false;
                                  this.paqueteHabilitado2.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                                  this.paqueteHabilitado2.controlSubsidio.estado = true;
                                  this.paqueteHabilitado2.numeroFormularioSuppv = '';
                                  this.paqueteHabilitado2.numeroPaquete = 2;

                                  this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado2.controlSubsidio)
                                  .subscribe((response) => {
                                    this.paqueteHabilitado2.controlSubsidio = response.controlSubsidio;
                                    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado2)
                                    .subscribe((response) => {
                                      this.paqueteHabilitado2 = response.paqueteHabilitado;
                                      //continuar

                                      this.paqueteHabilitado3 = new PaqueteHabilitado();
                                      this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
                                      this.paqueteHabilitado3.controlSubsidio.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
                                      this.paqueteHabilitado3.controlSubsidio.fechaControl = null;
                                      this.paqueteHabilitado3.controlSubsidio.primeraHabilitacion = false;
                                      this.paqueteHabilitado3.controlSubsidio.estadoControlSubsidio = 'INHABILITADO';
                                      this.paqueteHabilitado3.controlSubsidio.estado = true;
                                      this.paqueteHabilitado3.numeroFormularioSuppv = '';
                                      this.paqueteHabilitado3.numeroPaquete = 3;

                                      this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado3.controlSubsidio)
                                      .subscribe((response) => {
                                        this.paqueteHabilitado3.controlSubsidio = response.controlSubsidio;
                                        this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado3)
                                        .subscribe((response) => {
                                          this.paqueteHabilitado3 = response.paqueteHabilitado;
                                          //continuar

                                          this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
                                          .subscribe((response) => {
                                            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;

                                            this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
                                            .subscribe((response) => {
                                              this.paqueteHabilitado4 = response.paqueteHabilitado;

                                              //if(this.menorDeEdadMensaje != 'BENEFICIARIA MENOR DE EDAD'){
                                                this.asignarTitularPrimerPaquete();
                                              //}
                                              this.getAllPaqueteHabilitado();
                                              this.close();
                                              this.mostrarMensajeRegistroControles(response.paqueteHabilitado.numeroFormularioSuppv, response.mensaje);
                                            });
                                          });

                                        });
                                      });
                                    });
                                  });
                                });
                              });

                              break;
                          }

                          this.estadoBoton = true;
                        });
                      });
                    }
                  });

                }
                else {
                  swal.fire(
                    "Alerta!!",
                    `<b>Mensaje:</b> : No puede registrarse el número de embarazo <b>
                      ${this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.numeroEmbarazo}
                      </b> porque ya existe un embarazo registrado`,
                    "warning"
                  );
                }
            }
            else{
              swal.fire(
                "Alerta!!",
                `<b>Mensaje:</b> : <b>La Talla en centímetros<b> no es válido`,
                "warning"
              );
            }
          }
          else{
            swal.fire(
              "Alerta!!",
              `<b>Mensaje:</b> : El <b>Número de Embarazo</b> no es válido`,
              "warning"
            );
          }
      }
      else {
        swal.fire(
          "Alerta!!",
          `<b>Mensaje:</b> : Debe de llenar obligatoriamente, los campos con <b>*</b>`,
          "warning"
        );
      }
    }
  }

  update(): void{
    console.log(this.paqueteHabilitadoNuevoEdicion);
    // swal.fire({
    //   title: 'Pregunta',
    //   text: '¿Está seguro de editar los datos del Paquete?',
    //   icon: 'question',
    //   showCancelButton: true,
    //   confirmButtonColor: '#00acac',
    //   cancelButtonColor: '#d33',
    //   confirmButtonText: 'SI'
    // })
    // .then((result) => {
    //   if(result.value){
    //     this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl = formatdatepicker(this.fechaControlMedico);

    //     this.controlSubsidioService.updateControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
    //     .subscribe((response) => {
    //       this.paqueteHabilitadoService.updatePaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
    //       .subscribe((response) => {
    //         if(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.primeraHabilitacion){
    //           this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.fechaHabilitacion =
    //               this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl;

    //           this.subsidioService.updateSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio)
    //           .subscribe((response) => {
    //             this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
    //             this.close();
    //             swal.fire('Actualizacion', `<b>Paquete</b> : ${response.mensaje}`, 'success');
    //           });
    //         }else{
    //           this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
    //           this.close();
    //           swal.fire('Actualizacion', `<b>Paquete</b> : ${response.mensaje}`, 'success');
    //         }

    //       });
    //     });
    //   }
    // });
  }

  createControl(): void {
    if(this.fechaControlMedico != undefined
        && this.paqueteHabilitadoNuevoEdicion.numeroFormularioSuppv != undefined
        && this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud != undefined){
      swal.fire({
        title: 'Pregunta',
        text: '¿Está seguro de habilitar el Paquete?',
        icon: 'question',
        showCancelButton: true,
        confirmButtonColor: '#00acac',
        cancelButtonColor: '#d33',
        confirmButtonText: 'SI'
      })
      .then((result) => {
        if(result.value){

          if(this.verTransferencia){
            this.beneficiarioService.updateBeneficiario(this.beneficiarioCondicion.beneficiario)
            .subscribe((response) => {

            });
          }
          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl = formatdatepicker(this.fechaControlMedico);
          this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio)
          .subscribe((response) => {
            this.paqueteHabilitadoNuevoEdicion.controlSubsidio = response.controlSubsidio;

            this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoNuevoEdicion)
            .subscribe((response) => {
              this.paqueteHabilitadoNuevoEdicion = response.paqueteHabilitado;
              switch (this.paqueteHabilitadoNuevoEdicion.numeroPaquete) {
                case 1:
                  this.paqueteHabilitado = this.paqueteHabilitadoNuevoEdicion;
                  this.fechaDesdeVigencia = this.fechaDesdeVigenciaNuevoEdicion;
                  this.fechaHastaVigencia = this.fechaHastaVigenciaNuevoEdicion;
                  this.chFondo1 = this.colorHabilitadoFondo1;
                  break;
                case 2:
                  this.paqueteHabilitado2 = this.paqueteHabilitadoNuevoEdicion;
                  this.fechaDesdeVigencia2 = this.fechaDesdeVigenciaNuevoEdicion;
                  this.fechaHastaVigencia2 = this.fechaHastaVigenciaNuevoEdicion;
                  this.chFondo2 = this.colorHabilitadoFondo2;
                  break;
                case 3:
                  this.paqueteHabilitado3 = this.paqueteHabilitadoNuevoEdicion;
                  this.fechaDesdeVigencia3 = this.fechaDesdeVigenciaNuevoEdicion;
                  this.fechaHastaVigencia3 = this.fechaHastaVigenciaNuevoEdicion;
                  this.chFondo3 = this.colorHabilitadoFondo3;
                  break;
                case 4:
                  this.paqueteHabilitado4 = this.paqueteHabilitadoNuevoEdicion;
                  this.fechaDesdeVigencia4 = this.fechaDesdeVigenciaNuevoEdicion;
                  this.fechaHastaVigencia4 = this.fechaHastaVigenciaNuevoEdicion;
                  this.chFondo4 = this.colorHabilitadoFondo4;
                  break;
              }
              this.close();

              this.mostrarMensajeRegistroControles(response.paqueteHabilitado.numeroFormularioSuppv, response.mensaje);

            });
          });

        }
      });

    }
    else {
      swal.fire(
        "Alerta!!",
        `<b>Mensaje:</b> : Debe de llenar obligatoriamente, los campos con <b>*</b>`,
        "warning"
      );
    }

  }

  compararTipoEmbarazo(o1: TipoEmbarazo, o2: TipoEmbarazo): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  close() {
    this.ngModal.dismissAll();
    this.verControlFechaMedico = false;
    this.nuevo = false;
    this.getCentrosSaludbyMendico();
  }

  sinFechaFUP(){
    this.fechaFUP =undefined;
  }

  //manejo de Detalle de Producto////////////////////////////
  compararpaquete(o1: Paquete, o2: Paquete): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPaquete === o2.idPaquete;
  }

  getAlldetallePaquete(paquete){
    this.detallePaqueteService.getAllDetallePaquetes(paquete)
    .subscribe((response) => {
      this.detallePaquetes = response.filter(detallePaqueteItem => detallePaqueteItem.estado == true);
    });
  }

  closeDetalle(){
    this.paquete = undefined;
    this.detallePaquetes = [];

    this.ngModal.dismissAll();
    this.ngModal.open(this.paqueteventana, this.modalOptions);
  }

  //manejo de Suspension Subsidio
  registrarSuspencionSubsidio(suspencion, nroEmbarazoLista){
    if(nroEmbarazoLista != undefined){

      if(this.asignacionTitularSuppv != undefined){
        this.fechaSuspencion = undefined;
        var aux = this.paqueteHabilitados.filter(paqueteHabilitado =>
          paqueteHabilitado.controlSubsidio.primeraHabilitacion == true
          && paqueteHabilitado.controlSubsidio.subsidio.embarazo.numeroEmbarazo == nroEmbarazoLista
          )[0];

        this.detalleCausa = new DetalleCausa();
        this.detalleCausa.causa = new Causa();
        this.detalleCausa.suspencionSubsidio = new SuspencionSubsidio();
        this.detalleCausa.suspencionSubsidio.subsidio = aux.controlSubsidio.subsidio;

        let fechaActual = new Date();
        this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 10, month: 1, day: 1 };
        this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
        , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate()) };

        this.titulomodal = 'Causa de Suspención';
        this.nuevo = true;

        this.ngModal.open(suspencion, this.modalOptionsMediano);
      }
      else{
        swal.fire(
          "Alerta!!",
          `<b>Mensaje:</b> : Debe de proporcionar una <b>Persona Autorizada</b> antes de cualquier acción`,
          "warning"
        );
      }

    }
  }

  compararcausa(o1: Causa, o2: Causa): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
    ? false
    : o1.idParametrica === o2.idParametrica;
  }

  createSuspencion(): void{
    if(this.detalleCausa.causa.idParametrica != undefined){
      swal.fire({
        title: 'Pregunta',
        text: '¿Está seguro de Suspender el Subsidio?',
        icon: 'question',
        showCancelButton: true,
        confirmButtonColor: '#00acac',
        cancelButtonColor: '#d33',
        confirmButtonText: 'SI'
      })
      .then((result) => {
        if (result.value) {
          this.detalleCausa.suspencionSubsidio.fechaSuspencion = formatdatepicker(this.fechaSuspencion);
          this.detalleCausa.suspencionSubsidio.subsidio.fechaConclusion = formatdatepicker(this.fechaSuspencion);
          this.detalleCausa.suspencionSubsidio.subsidio.subsidioCompleto = false;

          this.suspencionSubsidioService.createSuspencionSubsidio(this.detalleCausa.suspencionSubsidio)
          .subscribe((response) => {
            this.detalleCausa.suspencionSubsidio = response.suspencionSubsidio as SuspencionSubsidio;

            this.detalleCausaService.createDetalleCausa(this.detalleCausa)
            .subscribe((response) => {
              this.detalleCausa = response.detalleCausa;

              this.subsidioService.updateSubsidio(this.detalleCausa.suspencionSubsidio.subsidio)
              .subscribe((response) => {
                this.detalleCausa.suspencionSubsidio.subsidio = response as Subsidio;

                this.getAllPaqueteHabilitado();
                this.close();

                swal.fire({
                  title: 'Realizado',
                  html:
                  `<b> Causa ${this.detalleCausa.causa.descripcion}</b> : ${response.mensaje}`,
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

            });
          });
        }
      });
    }
    else{
      swal.fire(
        "Alerta!!",
        `<b>Mensaje:</b> : Debe de llenar obligatoriamente, los campos con <b>*</b>`,
        "warning"
      );
    }
  }

  //manejo de Finalizacion de Subsidio
  registrarFinalizacionSubsidio(finalizado, nroEmbarazoLista){
    if(nroEmbarazoLista != undefined){
      this.fechaSuspencion = undefined;
      if(this.asignacionTitularSuppv != undefined){
        this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitados.filter(paqueteHabilitado =>
          paqueteHabilitado.controlSubsidio.primeraHabilitacion == true
          && paqueteHabilitado.controlSubsidio.subsidio.embarazo.numeroEmbarazo == nroEmbarazoLista
          )[0];

        let fechaActual = new Date();
        this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 10, month: 1, day: 1 };
        this.fechaLimitFin = { year: Number(fechaActual.getFullYear())
        , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate()) };


        this.titulomodal = 'Finalizar';
        this.nuevo = true;

        this.ngModal.open(finalizado, this.modalOptions);
      }
      else{
        swal.fire(
          "Alerta!!",
          `<b>Mensaje:</b> : Debe de proporcionar una <b>Persona Autorizada</b> antes de cualquier acción`,
          "warning"
        );
      }
    }

  }

  createFinalizacion(): void{
    swal.fire({
      title: 'Pregunta',
      text: '¿Está seguro de Finalizar el Subsidio?',
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'SI'
    })
    .then((result) => {
      if (result.value) {
        this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.fechaConclusion = formatdatepicker(this.fechaSuspencion);
        var nroConcluido = this.paqueteHabilitados.filter(paqueteHabilitado =>
                paqueteHabilitado.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString() == this.nroEmbarazoLista
                && paqueteHabilitado.controlSubsidio.estadoControlSubsidio == 'HABILITADO'
                ).length;
        if(nroConcluido == 4){
          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.subsidioCompleto = true;
        }else{
          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.subsidioCompleto = false;
        }

        this.subsidioService.updateSubsidio(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio)
        .subscribe((response) => {
          this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio = response;

          this.getAllPaqueteHabilitado();
          this.close();

          swal.fire('Finalizado!', `${response.mensaje}`, 'success');

        });
      }

    });

  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response;
    });
  }

  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }

  getAllPais() {
    this.paisService.getAllPais()
    .subscribe((response) => {
      this.paises = response;
    });
  }

  buscarCorresponsabilidad(beneficiario){
    if(beneficiario != undefined){
      this.corresponsabilidadSuppvService.getbuscaGestanteSuppvCorresponsabilidad(beneficiario.idBeneficiarioMigrado)
      .subscribe((response) => {
        this.corresponsabilidadesSuppv = response;
      });
    }
  }

  getAllTipoEmbarazo() {
    this.tipoEmbarazoService.getAllTipoEmbarazo()
    .subscribe((response) => {
      this.tiposEmbarazo = response;
    });
  }

  getAllPaquete() {
    this.paqueteService.getAllPaquete()
    .subscribe((response) => {
      this.paquetes = response.filter(paquete => paquete.estado == true && paquete.estadoPaquete == 'VIGENTE');
    });
  }

  getAllCausa() {
    this.causaService.getAllCausa()
    .subscribe((response) => {
      this.causas = response.filter(causa => causa.estado == true);
    });
  }

  getAllTipoBeneficiarios() {
    this.tipoBeneficiarioService.getAllTipoBeneficiario().subscribe((response) => {
      this.tipoBeneficiario = response.filter(tipo => tipo.descripcion != 'GESTANTE')[0];
    });
  }

  mostrarMensajeRegistroControles(numeroFormularioSuppv, mensaje){
    swal.fire({
      title: 'Nuevo Registro',
      html:
      `<b> Formulario ${numeroFormularioSuppv}</b> : ${mensaje}`,
      icon: 'success',
      confirmButtonColor: '#3085d6',
      confirmButtonText: 'Si'
    })
    .then((result) => {
      if (result.value) {
        this.estadoBoton = true;
      }
    });
  }

  devTitular(idSubsidio){
    this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(idSubsidio)
    .subscribe((response) => {
      this.asignacionTitularesSuppv = response as AsignacionTitularSuppv[];

      if(this.asignacionTitularesSuppv.length > 0){
        this.asignacionTitularSuppv = this.asignacionTitularesSuppv.filter(
          element => element.estado == true)[0];

        this.titular = this.asignacionTitularSuppv.titular;

        this.verTitularSuppv = true;
        if(this.titular.beneficiario.nroDocumento == this.beneficiarioCondicion.beneficiario.nroDocumento
          && this.titular.beneficiario.fechaNacimiento == this.beneficiarioCondicion.beneficiario.fechaNacimiento){
            this.verBeneficiariaTitularSuppv = false;
            this.verDatosTitularSuppv = true;
        }
        else{
          this.verBeneficiariaTitularSuppv = true;
          this.verDatosTitularSuppv = false;
        }
      }
      else{
        this.verBeneficiariaTitularSuppv = true;
        this.verDatosTitularSuppv = true;

        this.verTitularSuppv = false;
        this.asignarTitular(0);
      }

    });
  }

  calculoEdad(nacimiento) {
    var fechaNace = new Date(nacimiento);
    var fechaActual = new Date();

    var dias_tranascurridos = Math.floor(
      ((fechaActual.getTime() - fechaNace.getTime()) / (1000 * 60 * 60 * 24) ));
	  var anios = Math.floor(dias_tranascurridos/365);
    var meses_1 = dias_tranascurridos % 365;
    var meses = Math.floor(meses_1/30);
    //var dias = meses_1 % 30;

    var edadCadena = anios.toString() + ' años';
    if(anios < 18){
      this.menorDeEdadMensaje = 'BENEFICIARIA MENOR DE EDAD';
    }
    else if(anios > 35){
      this.menorDeEdadMensaje = 'BENEFICIARIA MAYOR DE EDAD';
    }
    else{
      this.menorDeEdadMensaje = '';
    }
    if(meses > 1){
      edadCadena = edadCadena + ' y ' + meses.toString() + ' meses';
    }
    if(meses == 1){
      edadCadena = edadCadena + ' y ' + meses.toString() + ' mes';
    }
    return edadCadena;
  }

  getAllParentescos() {
    this.parentescoService.getAllParentesco()
    .subscribe((response) => {
      this.parentescos = response;
    });
  }

  getAllcausaAutorizacionSubsidios() {
    this.causaAutorizacionSubsidioService.getAllCausaAutorizacionSubsidio()
    .subscribe((response) => {
      this.causaAutorizacionSubsidios = response;
    });
  }

  getTipoAreaActivos(){
    this.tipoAreaService.getAllTipoAreaActivos()
    .subscribe((response) => {
      this.tipoAreas = response;
    });
  }

  getCentrosSaludbyMendico(){
    this.asignacionCentroSaludService.getCentrosSaludByUsuario()
    .subscribe((response) => {
      this.asignacionesCentroSalud = response;
    });
  }

  compararAsignacionCentroSalud(o1: AsignacionCentroSalud, o2: AsignacionCentroSalud): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idAsignacionCentrosalud === o2.idAsignacionCentrosalud;
  }

  calcularVigenciaPaquete() {
    var aux = new Date(String(formatdatepicker(this.fechaControlMedico)) + ' 00:00:00');
    aux.setDate(aux.getDate() + this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.tipoArea.diasLimiteRecojo);

    this.paqueteHabilitadoNuevoEdicion.fechaVigente = 
      aux.getFullYear().toString()
      + "-" + (((aux.getMonth() + 1) >= 10) ? (aux.getMonth() + 1).toString() : "0" + (aux.getMonth() + 1).toString())
      + "-" + ((aux.getDate() > 10) ? aux.getDate().toString() : "0" + aux.getDate().toString());
  }

  asignarTitularPrimerPaquete() {
    this.titular.beneficiario = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.beneficiarioCondicion.beneficiario;
    this.titularService.createTitular(this.titular)
    .subscribe((response) => {
      this.titular = response.titular;

      var beneficiarioCondicion = new BeneficiarioCondicion();
      beneficiarioCondicion.beneficiario = this.titular.beneficiario;
      beneficiarioCondicion.estado = true;
      beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;

      this.beneficiarioCondicionService.createBeneficiarioCondicion(beneficiarioCondicion)
      .subscribe((response) => {

        this.asignacionTitularSuppv = new AsignacionTitularSuppv();
        this.asignacionTitularSuppv.titular = this.titular;
        this.asignacionTitularSuppv.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
        this.asignacionTitularSuppv.estado = true;

        this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
        .subscribe((response) => {
          this.getAllPaqueteHabilitado();

          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {

          });
        });
      });
    });
  }

  asignarTitularPrimerPaqueteMigrado() {
    this.titular.beneficiario = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.embarazo.beneficiarioCondicion.beneficiario;
    this.titularService.createTitular(this.titular)
    .subscribe((response) => {
      this.titular = response.titular;

      var beneficiarioCondicion = new BeneficiarioCondicion();
      beneficiarioCondicion.beneficiario = this.titular.beneficiario;
      beneficiarioCondicion.estado = true;
      beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;

      this.beneficiarioCondicionService.createBeneficiarioCondicion(beneficiarioCondicion)
      .subscribe((response) => {

        this.asignacionTitularSuppv = new AsignacionTitularSuppv();
        this.asignacionTitularSuppv.titular = this.titular;
        this.asignacionTitularSuppv.subsidio = this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio;
        this.asignacionTitularSuppv.estado = true;

        this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
        .subscribe((response) => {

        });
      });
    });
  }

  updateGestanteSuppvMigrado(fum, idMadre){
    this.madresSuppvMigracionService.updateGestanteSuppvMigrado(fum, idMadre)
    .subscribe((response) => {
      if(response.mensaje == 'OK'){
        this.getAllPaqueteHabilitado();
      }
    });
  }

  openModalReporte(idPersona: number, reportesubsidio) {
    this.cargandoReporte = true;
    this.ngModal.open(reportesubsidio, this.modalOptionsReporte);
    this.getCargarReporte(idPersona);
  }

  getCargarReporte(idpersona: number) {
    this.subsidioService.getReporteSubsidio(idpersona).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        this.close();
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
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

  getPaqueteRecogidoSedem(ventanaSedemUno) {
    var auxDocumentoIdentidad = this.beneficiarioCondicion.beneficiario.nroDocumento;
    if(this.beneficiarioCondicion.beneficiario.complemento != ""){
      auxDocumentoIdentidad = this.beneficiarioCondicion.beneficiario.nroDocumento + "-" + this.beneficiarioCondicion.beneficiario.complemento;
    }
    this.paqueteEntregadoSedemService.getConsultaPaqueteEntregadoSedem(auxDocumentoIdentidad)
    .subscribe((response) => {
      this.respuestaSedem = response;
      this.paqueteEntregadoSedems = [];

      if(this.respuestaSedem.Object != null){
        this.respuestaSedem.Object.forEach(element => {
          this.paqueteEntregadoSedemService.getPaqueteEntregadoSedemPorNroDistribucion(element.NroDistribucion)
          .subscribe((response) => {
            if(response.mensaje != "OK"){
  
              var auxPaqueteEntregadoSedem = new PaqueteEntregadoSedem();
              auxPaqueteEntregadoSedem.documentoIdentidadBeneficiaria = auxDocumentoIdentidad;
              auxPaqueteEntregadoSedem.beneficiaria = this.beneficiarioCondicion.beneficiario.primerApellido + " " + 
                this.beneficiarioCondicion.beneficiario.segundoApellido + " " + 
                this.beneficiarioCondicion.beneficiario.nombres;
  
              auxPaqueteEntregadoSedem.codigoPaqueteHabilitado = element.CodigoPaqueteHabilitado;
              auxPaqueteEntregadoSedem.fechaEntrega = element.FechaEntrega;
              auxPaqueteEntregadoSedem.mesGestacion = element.MesGestacion;
              auxPaqueteEntregadoSedem.nroDistribucion = element.NroDistribucion;
              auxPaqueteEntregadoSedem.nroFormulario = element.NroFormulario;
              auxPaqueteEntregadoSedem.tipoSubsidio = element.TipoSubsidio;
              auxPaqueteEntregadoSedem.codigoPuntoDistribucion = element.CodigoPuntoDistribucion;
              auxPaqueteEntregadoSedem.esBrigada = element.EsBrigada;
              
              this.paqueteEntregadoSedemService.createPaqueteEntregadoSedem(auxPaqueteEntregadoSedem)
              .subscribe((response) => {
                auxPaqueteEntregadoSedem = response.paqueteEntregadoSedem;
                this.paqueteEntregadoSedems.push(auxPaqueteEntregadoSedem);
                
                var auxEntregaPaqueteIgual = this.paqueteHabilitados.filter(paqueteHabilitado => 
                  paqueteHabilitado.numeroFormularioSuppv == auxPaqueteEntregadoSedem.nroFormulario
                  && paqueteHabilitado.numeroPaquete == (auxPaqueteEntregadoSedem.mesGestacion - 4))[0];
  
                if(auxEntregaPaqueteIgual != undefined){
                  var auxEntregaPaquete = new EntregaPaquete();
                  auxEntregaPaquete.paqueteHabilitado = auxEntregaPaqueteIgual;
                  auxEntregaPaquete.nroDistribucion = element.NroDistribucion;
                  auxEntregaPaquete.fechaEntrega = element.FechaEntrega;
                  auxEntregaPaquete.horaEntrega = element.FechaEntrega;
                  auxEntregaPaquete.entregadoBrigada = element.EsBrigada;
  
                  this.puntoDistribucionService.getPuntoDistribucion(element.CodigoPuntoDistribucion)
                  .subscribe((response) => {
                    if(response.mensaje == 'OK'){
                      auxEntregaPaquete.puntoDistribucionSedem = response.puntoDistribucionSedem;
                    }
                    else{
                      auxEntregaPaquete.puntoDistribucionSedem = null;
                    }
  
                    this.entregaPaqueteService.createEntregaPaquete(auxEntregaPaquete)
                    .subscribe((response) => {
  
                    });
  
                  });
                  
                }
  
              });
  
            }
            else{
              this.paqueteEntregadoSedems.push(response.paqueteEntregadoSedem);
            }
          });
  
        });
  
        this.ngModal.open(ventanaSedemUno, this.modalOptionsMediano);
        this.titulomodal = 'Consulta SEDEM';
      }
      else{
        swal.fire('CUIDADO', `<b>${this.respuestaSedem.Mensaje.toUpperCase()}</b>`, 'warning');
      }
      
    });
  }

  closeInteroperabilidad() {
    this.ngModal.dismissAll();
    this.verControlFechaMedico = false;
    this.nuevo = false;
    this.getAllPaqueteHabilitado();
  }

  verificaTransferencia(){
    if(this.asignacionCentroSaludMostrar.documentoAsignacion.medico.idpersona != this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud.documentoAsignacion.medico.idpersona
      && this.asignacionCentroSaludMostrar.centroSalud.idCentroSalud != this.paqueteHabilitadoNuevoEdicion.asignacionCentroSalud.centroSalud.idCentroSalud){
      this.beneficiarioCondicion.beneficiario.pioc = false;
      this.beneficiarioCondicion.beneficiario.direccion = "";

      this.verTransferencia = true;
    }
  }
}
