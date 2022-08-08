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
  nuevo: boolean;
  titulomodal: string;
  titulomodalDetalle: string;
  estadoBoton: boolean = true;
  modalOptions: NgbModalOptions;
  modalOptionsGrande: NgbModalOptions;
  departamentos: Departamento[];
  departamento: Departamento;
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
  paqueteHabilitado: PaqueteHabilitado;
  fechaDesde: string;
  fechaHasta: string;
  numeroPaqueteHabilitado: number;
  verControlFechaMedico: boolean = false;
  fechaDesdeVigencia: string;
  fechaHastaVigencia: string;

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
    , private paqueteService: PaqueteService
    , private controlSubsidioService: ControlSubsidioService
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
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };
    
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.corresponsabilidadesSuppv= new Array();
        this.corresponsabilidadesSuppv.push(params as CorresponsabilidadSuppv);
      }
    );

    this.getAllDepartamentosActivos();
  }

  crearHabilitacion(am, corresponsabilidadSuppv){
    this.paqueteventana = am;
    this.ngModal.open(am, this.modalOptions);
    this.paqueteHabilitado = new PaqueteHabilitado();
    this.paqueteHabilitado.controSubsidio = new ControlSubsidio();
    this.paqueteHabilitado.controSubsidio.subsidio = new Subsidio();
    this.paqueteHabilitado.controSubsidio.subsidio.embarazo = new Embarazo(); 
    this.paqueteHabilitado.paquete = new Paquete();

    if (corresponsabilidadSuppv !== undefined) {
      this.titulomodal = 'Nuevo Registro Obtenido del BJA';
      this.paqueteHabilitado.controSubsidio.subsidio.embarazo.numeroEmbarazo = corresponsabilidadSuppv.numeroEmbarazo;
      this.paqueteHabilitado.controSubsidio.subsidio.embarazo.fechaUltimaMenstruacion = corresponsabilidadSuppv.fechaUltimaMenstruacion;
      this.paqueteHabilitado.controSubsidio.subsidio.embarazo.fechaUltimoParto = corresponsabilidadSuppv.fechaUltimoParto;
      this.paqueteHabilitado.controSubsidio.fechaControl = corresponsabilidadSuppv.fechaUltimoControl;

      this.nuevo = true;
    } else {
      this.titulomodal = 'Nuevo Registro';
      //this.causa = new Causa();
      this.nuevo = true;
    }

  }

  verificarFechaControl(){
    if(this.paqueteHabilitado.controSubsidio.subsidio.embarazo.fechaUltimaMenstruacion != null
      && this.paqueteHabilitado.controSubsidio.fechaControl != null){
        this.controlSubsidioService.getCalculaRangoFechasHabilitacion(
          this.paqueteHabilitado.controSubsidio.subsidio.embarazo.fechaUltimaMenstruacion
          ,this.paqueteHabilitado.controSubsidio.fechaControl)
        .subscribe((response) => {
          if(response.mensaje == 'OK'){
            this.numeroPaqueteHabilitado = response.nroPaquete;
            this.fechaDesde = response.fechaDesde;
            this.fechaHasta = response.fechaHasta;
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

          var tipo = 0;
          if(this.paqueteDepartamento.paquete.tipoPaquete.descripcionTipoPaquete == "URBANO"){
            tipo = 0;
          }
          if(this.paqueteDepartamento.paquete.tipoPaquete.descripcionTipoPaquete == "RURAL"){
            tipo = 1;
          }
      
          this.controlSubsidioService.getcalculaFechaVigencia(tipo, this.paqueteHabilitado.controSubsidio.fechaControl)
            .subscribe((response) => {
              if(response.mensaje == 'OK'){
                this.fechaDesdeVigencia = this.paqueteHabilitado.controSubsidio.fechaControl.toString();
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

  close() {
    this.ngModal.dismissAll();
    this.verControlFechaMedico = false;
  }
  closeDetalle(){
    this.ngModal.dismissAll();
    this.ngModal.open(this.paqueteventana, this.modalOptions);
  }
}
