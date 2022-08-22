import { DatePipe, NgForOf } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params, Router } from '@angular/router';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { Beneficiario } from '../../../entities/beneficiario';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { formatdatepicker } from '../../../config/constantes';
import { environment } from '../../../../environments/environment';
import { CorresponsabilidadSuppv } from '../../../entitiesSecondary/CorresponsabilidadSuppv';
import { PaqueteHabilitado } from '../../../entities/PaqueteHabilitado';
import { ControlSubsidio } from '../../../entities/ControlSubsidio';
import { Paquete } from '../../../entities/paquete';
import { Subsidio } from '../../../entities/Subsidio';
import { Embarazo } from '../../../entities/Embarazo';
import { ControlSubsidioService } from '../control-subsidio/control-subsidio.service';
import { Departamento } from '../../../entities/departamento';
import { DepartamentoService } from '../departamento/departamento.service';
import { PaqueteDepartamentoService } from '../paquete-departamento/paquete-departamento.service';
import { PaqueteDepartamento } from '../../../entities/paqueteDepartamento';
import { DetallePaqueteService } from '../detalle-paquete/detalle-paquete.service';
import { DetallePaquete } from '../../../entities/detallePaquete';
import { PaqueteService } from '../paquete/paquete.service';
import { Variable } from '@angular/compiler/src/render3/r3_ast';
import { TipoEmbarazo } from '../../../entities/TipoEmbarazo';
import { TipoEmbarazoService } from '../tipo-embarazo/tipo-embarazo.service';
import { EmbarazoService } from '../embarazo/embarazo.service';
import { SubsidioService } from '../subsidio/subsidio.service';
import { PaqueteHabilitadoService } from '../paquete-habilitado/paquete-habilitado.service';
import { CorresponsabilidadSuppvService } from '../corresponsabilidad-suppv/corresponsabilidad-suppv.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { BeneficiarioCondicionService } from '../beneficiario-condicion/beneficiario-condicion.service';
import { BeneficiarioCondicion } from '../../../entities/BeneficiarioCondicion';
import { AsignacionTitularSuppvService } from '../asignacion-titular-suppv/asignacion-titular-suppv.service';
import { Titular } from '../../../entities/titular';
import { TitularSuppvService } from '../titular-suppv/titular-suppv.service';
import { TipoBeneficiarioService } from '../tipo-beneficiario/tipo-beneficiario.service';
import { TipoBeneficiario } from '../../../entities/TipoBeneficiario';
import { AsignacionTitularSuppv } from '../../../entities/AsignacionTitularSuppv';
import { RangoFechaPaquete } from '../../../parametros/RangoFechaPaquete';
import { CausaService } from '../causa/causa.service';
import { Causa } from '../../../entities/causa.';

@Component({
  selector: 'app-administrador-suppv',
<<<<<<< HEAD
  templateUrl: './administrador-suppv.component.html',
  styleUrls: ["./administrador-suppv.component.css"]
=======
  templateUrl: './administrador-suppv.component.html'
>>>>>>> ramaUnir
})
export class AdministradorSuppvComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  beneficiarios: Beneficiario[];
  beneficiario: Beneficiario;
  beneficiarioCondicion: BeneficiarioCondicion;
  nuevo: boolean;
  titulomodal: string;
  titulomodalDetalle: string;
  estadoBoton: boolean = true;
  modalOptions: NgbModalOptions;
  modalOptionsGrande: NgbModalOptions;
  departamentos: Departamento[];
  departamento: Departamento;
  tiposEmbarazo: TipoEmbarazo[];
  tipoEmbarazo: TipoEmbarazo;
  paqueteDepartamentos: PaqueteDepartamento[];
  paqueteDepartamento: PaqueteDepartamento;
  detallePaquetes: DetallePaquete[];
  paquetes: Paquete[];
  paquete: Paquete[];
  tipoBeneficiario: TipoBeneficiario;
  asignacionTitularSuppv: AsignacionTitularSuppv;
  causas: Causa[];
  causa: Causa;
  causasSeleccionadas: Causa[];
  checkboxes= {};
  animals = [];
  
  buscarBeneficiario: BuscarBeneficiario;
  pipe: DatePipe;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;

  rutaImagenDefault: string = `${environment.host_rrhh}/image/user.png`;
  corresponsabilidadesSuppv: CorresponsabilidadSuppv[];
  paqueteHabilitados: PaqueteHabilitado[];

  /*******Para control de los 4 controles*******/
  paqueteHabilitadoNuevoEdicion: PaqueteHabilitado;
  rangoFechaPaquetes: RangoFechaPaquete[];
  paqueteHabilitado: PaqueteHabilitado;
  paqueteHabilitado2: PaqueteHabilitado;
  paqueteHabilitado3: PaqueteHabilitado;
  paqueteHabilitado4: PaqueteHabilitado;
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

  /*****************************/

  numeroPaqueteHabilitado: number;
  mesGestacionActual: number;
  verControlFechaMedico: boolean = false;
  verControlesModal: boolean = true;
  verControlesSUPPV: boolean = true;
  verControlesHabilitados: boolean = false;
  verTitularSuppv: boolean = true;
  verDatosTitularSuppv: boolean = true;
  verBeneficiariaTitularSuppv: boolean = true;
  verBotonTitularSuppv: boolean = true;

  fechaFUM: NgbDateStruct;
  fechaFUP: NgbDateStruct;
  fechaControlMedico: NgbDateStruct;

  nroEmbarasosLista: string[];
  nroEmbarasoLista: string;
  vistaFUM: string;
  vistaHabilitacion: string;
  totalEmbarazo: number;
  ruta: string;
  rutaTitular: string;
  titular: Titular;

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

  formatdatepicker = formatdatepicker;
  paqueteventana: Variable;

  constructor(private ngModal: NgbModal
    , private departamentoService: DepartamentoService
    , private paqueteDepartamentoService: PaqueteDepartamentoService
    , private detallePaqueteService: DetallePaqueteService
    , private tipoEmbarazoService: TipoEmbarazoService
    , private embarazoService: EmbarazoService
    , private subsidioService: SubsidioService
    , private paqueteHabilitadoService: PaqueteHabilitadoService
    , private paqueteService: PaqueteService
    , private controlSubsidioService: ControlSubsidioService    
    , private corresponsabilidadSuppvService: CorresponsabilidadSuppvService
    , private beneficiarioService: BeneficiarioService
    , private tipoBeneficiarioService: TipoBeneficiarioService
    , private beneficiarioCondicionService: BeneficiarioCondicionService
    , private titularService: TitularSuppvService
    , private router: Router
    , private asignacionTitularSuppvService: AsignacionTitularSuppvService
    , private activateRoute: ActivatedRoute
    , private causaService: CausaService) {
    
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };
      this.modalOptionsGrande = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false,
        size: 'xl'
      };
  }

  ngOnInit() {
    this.pipe = new DatePipe('en-US');
    this.tituloPanel = 'pagina Administrador Beneficiario SUPPV';
    
    this.nroEmbarasosLista = [];
    this.ruta = '/beneficiario';
    this.rutaTitular = "/titularSuppv";

    this.beneficiarioCondicion = new BeneficiarioCondicion();
    this.beneficiarioCondicion.beneficiario = new Beneficiario();
    this.titular = new Titular();
    this.titular.beneficiario = new Beneficiario();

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
      
    this.getAllDepartamentosActivos();
    this.getAllTipoEmbarazo();
    this.getAllTipoBeneficiarios();

    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.beneficiarioCondicionService.getBeneficiarioCondicion(params.ipdersona, 'GESTANTE')
        .subscribe((response) => {
          this.beneficiarioCondicion = response;

          this.getAllPaqueteHabilitado();
        });
      }
    );    
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.embarazoService.createEmbarazo(this.paqueteHabilitado.controlSubsidio.subsidio.embarazo)
      .subscribe((response) => {
        this.paqueteHabilitado.controlSubsidio.subsidio.embarazo = response.embarazo;

        this.subsidioService.createSubsidio(this.paqueteHabilitado.controlSubsidio.subsidio)
        .subscribe((response) => {
          this.paqueteHabilitado.controlSubsidio.subsidio = response.subsidio;
          
          this.controlSubsidioService.createControlSubsidio(this.paqueteHabilitado.controlSubsidio)
          .subscribe((response) => {
            this.paqueteHabilitado.controlSubsidio = response.controlSubsidio;
            
            this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitado)
            .subscribe((response) => {
              this.paqueteHabilitado = response.paqueteHabilitado;

              
              this.close();
              swal.fire({
                title: 'Nuevo Registro',
                html:
                `<b> Formulario ${response.paqueteHabilitado.numeroFormularioSuppv}</b> : ${response.mensaje}`,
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
      });

    }
  }

  getAllPaqueteHabilitado(){
    this.paqueteHabilitadoService.getPaqueteHabilitadoBeneficiario(this.beneficiarioCondicion.beneficiario.idpersona)
    .subscribe((response) => {                            
      this.paqueteHabilitados = response;
      if(response.length == 0){
        this.verBeneficiariaTitularSuppv = true;
        this.verDatosTitularSuppv = true;
        this.verTitularSuppv = false;
        this.verBotonTitularSuppv= true;

        this.verControlesSUPPV = true;

        this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
      }
      else{
        this.verControlesSUPPV = false;
        this.totalEmbarazo = this.paqueteHabilitados.length;
        
        this.nroEmbarasosLista.push('');
        var mayorEmbarazo = this.paqueteHabilitados[0].controlSubsidio.subsidio.embarazo.numeroEmbarazo;
        this.paqueteHabilitados.forEach(element => {
          this.nroEmbarasosLista.push(element.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString());
          if(element.controlSubsidio.subsidio.embarazo.numeroEmbarazo > mayorEmbarazo)
          mayorEmbarazo = element.controlSubsidio.subsidio.embarazo.numeroEmbarazo;
        });

        var idSubsidio = this.paqueteHabilitados
          .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo == mayorEmbarazo)[0].controlSubsidio.subsidio.idSubsidio;

        this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(idSubsidio)
        .subscribe((response) => {
          if(response.mensaje == 'OK'){
            this.titular = response.asignacionTitularSuppv.titular;

            this.verTitularSuppv = true;
            this.verBotonTitularSuppv= true;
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
            this.verBotonTitularSuppv= false;
          }
        });
      }
    });
  }

  getEmabarazo(nroEmbarasoLista) {
    this.paqueteHabilitado = new PaqueteHabilitado();
    this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado2 = new PaqueteHabilitado();
    this.paqueteHabilitado2.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado3 = new PaqueteHabilitado();
    this.paqueteHabilitado3.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado4 = new PaqueteHabilitado();
    this.paqueteHabilitado4.controlSubsidio = new ControlSubsidio();

    if(nroEmbarasoLista != ''){
      var ltControles = this.paqueteHabilitados
          .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo == nroEmbarasoLista);
      if (ltControles.length > 0){
        var auxpaqueteHabilitado = this.paqueteHabilitados
            .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo == nroEmbarasoLista)[0];

        this.vistaFUM = auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion.toString();
        this.vistaHabilitacion = auxpaqueteHabilitado.controlSubsidio.subsidio.fechaHabilitacion.toString();

        this.controlSubsidioService.getGeneraCronogramaSuppv(
          auxpaqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion)
        .subscribe((response) => {
          this.rangoFechaPaquetes = response;
          
          this.rangoFechaPaquetes.forEach(element => {
            if(element.numeroPaquete == 1){
              console.log(element);
              this.fechaDesde = element.fechaDesde;
              this.fechaHasta = element.fechaHasta;              
            }
            if(element.numeroPaquete == 2){
              this.fechaDesde2 = element.fechaDesde;
              this.fechaHasta2 = element.fechaHasta;
            }
            if(element.numeroPaquete == 3){
              this.fechaDesde3 = element.fechaDesde;
              this.fechaHasta3 = element.fechaHasta;
            }
            if(element.numeroPaquete == 4){
              this.fechaDesde4 = element.fechaDesde;
              this.fechaHasta4 = element.fechaHasta;
            }
          });
          
        });

        ltControles.forEach(element => {
          switch (element.numeroPaquete) {
            case 1:
              this.paqueteHabilitado = element;

              var auxTipoPaquete = 0 ;
              if(this.paqueteHabilitado.paquete.tipoPaquete.descripcionTipoPaquete == 'RURAL'){
                auxTipoPaquete = 1;
              }
              this.controlSubsidioService.getcalculaFechaVigencia(auxTipoPaquete, this.paqueteHabilitado.controlSubsidio.fechaControl)
              .subscribe((response) => {
                if(response.mensaje == 'OK'){
                  this.fechaDesdeVigencia = this.paqueteHabilitado.controlSubsidio.fechaControl.toString();
                  this.fechaHastaVigencia = response.fechaHasta;
                }
              });
              break;
            case 2:
              this.paqueteHabilitado2 = element;

              var auxTipoPaquete = 0 ;
              if(this.paqueteHabilitado2.paquete.tipoPaquete.descripcionTipoPaquete == 'RURAL'){
                auxTipoPaquete = 1;
              }
              this.controlSubsidioService.getcalculaFechaVigencia(auxTipoPaquete, this.paqueteHabilitado2.controlSubsidio.fechaControl)
              .subscribe((response) => {
                if(response.mensaje == 'OK'){
                  this.fechaDesdeVigencia2 = this.paqueteHabilitado2.controlSubsidio.fechaControl.toString();
                  this.fechaHastaVigencia2 = response.fechaHasta;
                }
              });
              break;
            case 3:
              this.paqueteHabilitado3 = element;

              var auxTipoPaquete = 0 ;
              if(this.paqueteHabilitado3.paquete.tipoPaquete.descripcionTipoPaquete == 'RURAL'){
                auxTipoPaquete = 1;
              }
              this.controlSubsidioService.getcalculaFechaVigencia(auxTipoPaquete, this.paqueteHabilitado3.controlSubsidio.fechaControl)
              .subscribe((response) => {
                if(response.mensaje == 'OK'){
                  this.fechaDesdeVigencia3 = this.paqueteHabilitado3.controlSubsidio.fechaControl.toString();
                  this.fechaHastaVigencia3 = response.fechaHasta;
                }
              });
              break;
            case 4:
              this.paqueteHabilitado4 = element;

              var auxTipoPaquete = 0 ;
              if(this.paqueteHabilitado4.paquete.tipoPaquete.descripcionTipoPaquete == 'RURAL'){
                auxTipoPaquete = 1;
              }
              this.controlSubsidioService.getcalculaFechaVigencia(auxTipoPaquete, this.paqueteHabilitado4.controlSubsidio.fechaControl)
              .subscribe((response) => {
                if(response.mensaje == 'OK'){
                  this.fechaDesdeVigencia4 = this.paqueteHabilitado4.controlSubsidio.fechaControl.toString();
                  this.fechaHastaVigencia4 = response.fechaHasta;
                }
              });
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
      this.vistaHabilitacion = '';
    }
    
  }

  crearHabilitacion(am, corresponsabilidadSuppv){
    this.paqueteventana = am;
    this.ngModal.open(am, this.modalOptions);
    this.paqueteHabilitado = new PaqueteHabilitado();
    this.paqueteHabilitado.controlSubsidio = new ControlSubsidio();
    this.paqueteHabilitado.controlSubsidio.subsidio = new Subsidio();
    this.paqueteHabilitado.controlSubsidio.subsidio.embarazo = new Embarazo(); 
    this.paqueteHabilitado.paquete = new Paquete();

    if (corresponsabilidadSuppv !== undefined) {
      this.titulomodal = 'Nuevo Registro Obtenido del BJA';
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.estado = '';
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.beneficiarioCondicion = this.beneficiarioCondicion;
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.numeroEmbarazo = corresponsabilidadSuppv.numeroEmbarazo;
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion = corresponsabilidadSuppv.fechaUltimaMenstruacion;
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimoParto = corresponsabilidadSuppv.fechaUltimoParto;
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.aro = corresponsabilidadSuppv.aro;
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.talla = corresponsabilidadSuppv.tallaCm;
      this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.tipoEmbarazo = 
          this.tiposEmbarazo.filter(tipoEmbarazo => tipoEmbarazo.descripcion == corresponsabilidadSuppv.tipoEmbarazo)[0];
      this.paqueteHabilitado.controlSubsidio.fechaControl = corresponsabilidadSuppv.fechaUltimoControl;
      this.paqueteHabilitado.controlSubsidio.subsidio.idCorresponsabilidadMigrado = corresponsabilidadSuppv.id;
      
      var fechaAux = new Date(corresponsabilidadSuppv.fechaUltimoControl + ' 00:00:00');
      this.fechaControlMedico = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };
      var fechaAux = new Date(corresponsabilidadSuppv.fechaUltimaMenstruacion + ' 00:00:00');
      this.fechaFUM = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };
      var fechaAux = new Date(corresponsabilidadSuppv.fechaUltimoParto + ' 00:00:00');
      this.fechaFUP = { year: Number(fechaAux.getFullYear()), month: Number(fechaAux.getMonth()) + 1, day: Number(fechaAux.getDate()) };
      
      this.nuevo = true;
    } else {
      this.titulomodal = 'Nuevo Registro';
      //this.causa = new Causa();
      this.nuevo = true;
    }

  }

  verificarFechaControl(){
    this.paqueteHabilitado.controlSubsidio.fechaControl = formatdatepicker(this.fechaControlMedico);

    if(this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion != null
      && this.paqueteHabilitado.controlSubsidio.fechaControl != null){

        this.controlSubsidioService.getCalculaRangoFechasHabilitacion(
          this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion
          ,this.paqueteHabilitado.controlSubsidio.fechaControl)
        .subscribe((response) => {
          if(response.mensaje == 'OK'){
            this.numeroPaqueteHabilitado = response.nroPaquete;
            this.mesGestacionActual = response.mesGestacion;
            this.fechaDesde = response.fechaDesde;
            this.fechaHasta = response.fechaHasta;

            this.paqueteHabilitado.numeroPaquete = response.nroPaquete;
            this.paqueteHabilitado.controlSubsidio.subsidio.fechaHabilitacion = this.paqueteHabilitado.controlSubsidio.fechaControl;
            this.paqueteHabilitado.controlSubsidio.subsidio.estado = true;

            this.verControlFechaMedico = true;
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
  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }
  getAllListaPorDepartamentos(departamento) {
    this.paqueteDepartamentos = new Array();
    this.paquetes = new Array();
    this.paquete = null;
    this.paqueteDepartamentoService.getAllListaPorDepartamento(departamento.idDepartamento)
    .subscribe((response) => {
      this.paqueteDepartamentos = response.filter(paqueteDepartamentoItem => paqueteDepartamentoItem.estado == true);
      this.paqueteDepartamentos.forEach(element => {
        this.paquetes.push(element.paquete);
      });
    });
  }
  getAlldetallePaquete(paquete){
    this.detallePaqueteService.getAllDetallePaquetes(paquete)
    .subscribe((response) => {
      this.detallePaquetes = response.filter(detallePaqueteItem => detallePaqueteItem.estado == true);
      this.paqueteDepartamento = this.paqueteDepartamentos
        .filter(paqueteDepartamento => paqueteDepartamento.paquete.idPaquete == paquete.idPaquete 
          && paqueteDepartamento.departamento.idDepartamento == this.departamento.idDepartamento)[0];

          this.paqueteHabilitado.paquete = this.paqueteDepartamento.paquete;
          var tipo = 0;
          if(this.paqueteDepartamento.paquete.tipoPaquete.descripcionTipoPaquete == "URBANO"){
            tipo = 0;
          }
          if(this.paqueteDepartamento.paquete.tipoPaquete.descripcionTipoPaquete == "RURAL"){
            tipo = 1;
          }
      
          this.controlSubsidioService.getcalculaFechaVigencia(tipo, this.paqueteHabilitado.controlSubsidio.fechaControl)
            .subscribe((response) => {
              if(response.mensaje == 'OK'){
                this.fechaDesdeVigencia = this.paqueteHabilitado.controlSubsidio.fechaControl.toString();
                this.fechaHastaVigencia = response.fechaHasta;
              }
              else{
                swal.fire(
                  "Alerta!!",
                  `<b>Mensaje:</b> : ${response.mensaje}`,
                  "warning"
                );
              }
            });
    });
  }

  detalleModalPaqueteElegido(paquete, detalleModal){
    this.ngModal.open(detalleModal, this.modalOptionsGrande);
    this.titulomodalDetalle = 'Lista de Productos';
  }

  compararpaquete(o1: Paquete, o2: Paquete): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPaquete === o2.idPaquete;
  }
  compararTipoEmbarazo(o1: TipoEmbarazo, o2: TipoEmbarazo): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  asignarTitular(){

    var lt = this.nroEmbarasosLista.filter(c => c != '');
    var may = lt[0];
    lt.forEach(element => {
      if(element > may)
        may = element;
    });
    var paqueteHabilitadoAux = this.paqueteHabilitados
      .filter(c => c.controlSubsidio.subsidio.embarazo.numeroEmbarazo.toString() == may)[0];

    swal.fire({
      title: 'Pregunta',
      text: '¿Desea asignar como titular al mismo beneficiario?',
      icon: 'question',
      showCancelButton: true,
      cancelButtonColor: '#00acac',
      cancelButtonText: 'No, nuevo titular',
      confirmButtonColor: '#3085d6',
      confirmButtonText: 'Si, el mismo beneficiario'
    })
    .then((result) => {
      if (result.isConfirmed) {

        this.titular.beneficiario = paqueteHabilitadoAux.controlSubsidio.subsidio.embarazo.beneficiarioCondicion.beneficiario;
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

              swal.fire({
                title: 'Nuevo Registro',
                html:
                `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                icon: 'success',
                confirmButtonColor: '#3085d6',
                confirmButtonText: 'Si'
              })
              .then((result) => {
                this.getAllPaqueteHabilitado();
              });
            });
          });
        });
      }
      else{
        this.router.navigate([this.rutaTitular,paqueteHabilitadoAux.controlSubsidio.subsidio.idSubsidio]);
      }
    });

  }


  amPaqueteEdicion(nro, amPaquete){
    this.ngModal.open(amPaquete, this.modalOptions);
    switch (nro) {
      case 1:
        this.numeroPaqueteHabilitado = 1;
        var auxFech = new Date(this.fechaDesde + ' 00:00:00');
        this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
        auxFech = new Date(this.fechaHasta + ' 00:00:00');
        this.fechaLimitFin = { year: Number(auxFech.getFullYear()) 
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };

        if(this.paqueteHabilitado != undefined){
          this.titulomodal = 'Edición De Registro';
          this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado;
          this.nuevo = false;
        }else{
          this.titulomodal = 'Nuevo Registro';
          this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
          this.nuevo = true;
        }
        break;
      case 2:
        this.numeroPaqueteHabilitado = 2;
        var auxFech = new Date(this.fechaDesde2 + ' 00:00:00');
        this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
        auxFech = new Date(this.fechaHasta2 + ' 00:00:00');
        this.fechaLimitFin = { year: Number(auxFech.getFullYear()) 
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };

        if(this.paqueteHabilitado2 != undefined){
          this.titulomodal = 'Edición De Registro';
          this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado2;
          this.nuevo = false;
        }else{
          this.titulomodal = 'Nuevo Registro';
          this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
          this.nuevo = true;
        }
        break;
      case 3:
        this.numeroPaqueteHabilitado = 3;
        var auxFech = new Date(this.fechaDesde3 + ' 00:00:00');
        this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
        auxFech = new Date(this.fechaHasta3 + ' 00:00:00');
        this.fechaLimitFin = { year: Number(auxFech.getFullYear()) 
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };

        if(this.paqueteHabilitado3 != undefined){
          this.titulomodal = 'Edición De Registro';
          this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado3;
          this.nuevo = false;
        }else{
          this.titulomodal = 'Nuevo Registro';
          this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
          this.nuevo = true;
        }
        break;
      case 4:
        this.numeroPaqueteHabilitado = 4;
        var auxFech = new Date(this.fechaDesde4 + ' 00:00:00');
        this.fechaLimitInicio = { year: Number(auxFech.getFullYear())
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate())};
        auxFech = new Date(this.fechaHasta4 + ' 00:00:00');
        this.fechaLimitFin = { year: Number(auxFech.getFullYear()) 
          , month: Number(auxFech.getMonth())+1, day: Number(auxFech.getDate()) };

        if(this.paqueteHabilitado4 != undefined){
          this.titulomodal = 'Edición De Registro';
          this.paqueteHabilitadoNuevoEdicion = this.paqueteHabilitado4;
          this.nuevo = false;
        }else{
          this.titulomodal = 'Nuevo Registro';
          this.paqueteHabilitadoNuevoEdicion = new PaqueteHabilitado();
          this.nuevo = true;
        }
        break;
    
      default:
        break;
    }
  }
  eliminar(nro){

  }

  getAllTipoBeneficiarios() {
    this.tipoBeneficiarioService.getAllTipoBeneficiario().subscribe((response) => {
      this.tipoBeneficiario = response.filter(tipo => tipo.descripcion != 'GESTANTE')[0];
    });
  }

  close() {
    this.ngModal.dismissAll();
    this.verControlFechaMedico = false;
    this.getAllPaqueteHabilitado();
  }

  closeDetalle(){
    this.ngModal.dismissAll();
    this.ngModal.open(this.paqueteventana, this.modalOptions);
  }

  suspencionSusidio(suspencionModal){
    this.ngModal.open(suspencionModal, this.modalOptionsGrande);

    this.getAllCausasActivos();
  }

  getAllCausasActivos() {
    this.causaService.getAllCausaActivos()
    .subscribe((response) => {
      this.causas = response;
      console.log('Causas:', this.causas);
    });
  }

  closeSuspencion() {
    this.ngModal.dismissAll();
  }

  agregarCausa(causa) {

    const index = this.animals.findIndex(causaB => causaB.idParametrica === causa.idParametrica);
    console.log(index);

    if( index != -1 ) {
      this.animals.splice(index, 1);
      
      console.log(this.animals);
    } else {
      this.animals.push(causa);
      console.log(this.animals);
    }
  }
}
