import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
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

@Component({
  selector: 'app-administrador-suppv',
  templateUrl: './administrador-suppv.component.html',
  styles: []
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
  
  buscarBeneficiario: BuscarBeneficiario;
  pipe: DatePipe;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;

  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  corresponsabilidadesSuppv: CorresponsabilidadSuppv[];
  paqueteHabilitados: PaqueteHabilitado[];
  paqueteHabilitado: PaqueteHabilitado;
  fechaDesde: string;
  fechaHasta: string;
  numeroPaqueteHabilitado: number;
  mesGestacionActual: number;
  verControlFechaMedico: boolean = false;
  fechaDesdeVigencia: string;
  fechaHastaVigencia: string;
  verControlesModal: boolean = true;
  verControlesSUPPV: boolean = true;

  fechaFUM: NgbDateStruct;
  fechaFUP: NgbDateStruct;
  fechaControlMedico: NgbDateStruct;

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
    , private beneficiarioCondicionService: BeneficiarioCondicionService
    , private activateRoute: ActivatedRoute) {
    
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
    
    let fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 10, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) 
      , month: Number(fechaActual.getMonth())+1, day: Number(fechaActual.getDate()) };
        
    this.activateRoute.params.subscribe(
      (params: Params) => {
        console.log(params.ipdersona);
        this.beneficiarioCondicionService.getBeneficiarioCondicion(params.ipdersona)
        .subscribe((response) => {
          this.beneficiarioCondicion = response;

        this.paqueteHabilitadoService.getPaqueteHabilitadoBeneficiario(this.beneficiarioCondicion.beneficiario.idpersona)
            .subscribe((response) => {
              this.paqueteHabilitados = response;
              if(response.length == 0){
                this.verControlesSUPPV = true;

                this.buscarCorresponsabilidad(this.beneficiarioCondicion.beneficiario);
              }
              else{

              }
            });
        });
      }
    );

    this.getAllDepartamentosActivos();
    this.getAllTipoEmbarazo();
    this.getAllPaqueteHabilitado();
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
    //this.paqueteHabilitadoService.getPaqueteHabilitado(this.paqueteHabilitado.idPaqueteHabilitado)
    this.paqueteHabilitadoService.getPaqueteHabilitado(6)
    .subscribe((response) => {
        console.log(response);
    });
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
        console.log(this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion);
        console.log(this.paqueteHabilitado.controlSubsidio.fechaControl);

        this.controlSubsidioService.getCalculaRangoFechasHabilitacion(
          this.paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion
          ,this.paqueteHabilitado.controlSubsidio.fechaControl)
        .subscribe((response) => {
          if(response.mensaje == 'OK'){
            this.numeroPaqueteHabilitado = response.nroPaquete;
            this.mesGestacionActual = response.mesGestacion;
            this.fechaDesde = response.fechaDesde;
            this.fechaHasta = response.fechaHasta;

            this.paqueteHabilitado.numeroPaquete = response.mesGestacion;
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

  close() {
    this.ngModal.dismissAll();
    this.verControlFechaMedico = false;
  }
  closeDetalle(){
    this.ngModal.dismissAll();
    this.ngModal.open(this.paqueteventana, this.modalOptions);
  }
}
