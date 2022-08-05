import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { Beneficiario } from '../../../entities/beneficiario';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { GeneroService } from '../genero/genero.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { formatdatepicker } from '../../../config/constantes';
import { TipoBeneficiarioService } from '../tipo-beneficiario/tipo-beneficiario.service';

import { environment } from '../../../../environments/environment';
import { CorresponsabilidadSuppv } from '../../../entitiesSecondary/CorresponsabilidadSuppv';
import { PaqueteHabilitado } from '../../../entities/PaqueteHabilitado';
import { ControlSubsidio } from '../../../entities/ControlSubsidio';
import { Paquete } from '../../../entities/paquete';
import { Subsidio } from '../../../entities/Subsidio';
import { Embarazo } from '../../../entities/Embarazo';
import { ControlSubsidioService } from '../control-subsidio/control-subsidio.service';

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
  estadoBoton: boolean = true;
  modalOptions: NgbModalOptions;
  
  buscarBeneficiario: BuscarBeneficiario;
  pipe: DatePipe;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;

  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  corresponsabilidadesSuppv: CorresponsabilidadSuppv[];
  paqueteHabilitado: PaqueteHabilitado;
  fechaDesde: string;
  fechaHasta: string;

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

  constructor(private ngModal: NgbModal
    , private tipoDocumentoService: TipoDocumentoService
    , private generoService: GeneroService
    , private beneficiarioService: BeneficiarioService
    , private tipoBeneficiarioService: TipoBeneficiarioService
    , private controlSubsidioService: ControlSubsidioService
    , private activateRoute: ActivatedRoute) {
    
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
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

        //this.getEmpleado(params.idempleado);
      }
    );
  }

  crearHabilitacion(am, corresponsabilidadSuppv){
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
      this.controlSubsidioService.getCalculaRangoFechasHabilitacion(
        corresponsabilidadSuppv.fechaUltimaMenstruacion,corresponsabilidadSuppv.fechaUltimoControl)
      .subscribe((response) => {
        if(response.mensaje == ''){
          this.fechaDesde = response.fechaDesde;
          this.fechaHasta = response.fechaHasta;
        }
        else{
          swal.fire(
            "Alerta!!",
            `<b>Mensaje:</b> : ${response.mensaje}`,
            "warning"
          );
        }
      });

      this.nuevo = true;
    } else {
      this.titulomodal = 'Nuevo Registro';
      //this.causa = new Causa();
      this.nuevo = true;
    }

  }


  close() {
    this.ngModal.dismissAll();
  }

}
