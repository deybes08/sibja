import { Component, OnInit } from '@angular/core';
import { GestionService } from '../../services/gestion/gestion.service';
import { Gestion } from '../../../../entities/bja/Gestion';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { Municipio } from '../../../../entities/municipio';
import { EntregaBrigadasService } from './entrega-brigadas.service';
import { Actividad } from '../../../../entities/brigadas/actividad';
import { ResponseActividad } from '../../../../entities/Dto/ResponseActividad';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ResponseActividadBeneficiaria } from '../../../../entities/Dto/ResponseActividadBeneficiaria';
import { PaqueteHabilitadoDTO } from '../../../../entities/suppv/paqueteHabilitadoDTO';
import { PuntoDistribucionService } from '../../suupv/punto-distribucion/punto-distribucion.service';
import { TipoPuntoDistribucion } from '../../../../entities/suppv/tipo-punto-distribucion';
import { EntregaPaqueteService } from '../../services/entrega-paquete/entrega-paquete.service';
import swal from "sweetalert2";

@Component({
  selector: 'app-entrega-brigadas',
  templateUrl: './entrega-brigadas.component.html',
  styleUrls: ['./entrega-brigadas.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class EntregaBrigadasComponent implements OnInit {

  tituloModal: string = 'Detalle brigada';
  tituloPanel: string = 'Brigadas';
  total: number = 0;
  fechaEntrega: Date = new Date();
  id_brigada: number;

  responseActividades: ResponseActividad;
  responseActividadesBeneficiaria: ResponseActividadBeneficiaria;
  paqueteHabilitadosDto: PaqueteHabilitadoDTO[];

  actividades: any;
  actividad: any;
  municipios: Municipio[];
  municipio: Municipio;
  gestiones: Gestion[];
  gestion: Gestion;
  puntosDistribucion : TipoPuntoDistribucion[];
  meses: any;
  mes: any;
  codigo_paquete_habilitado: number = 0;
  paqueteElegido:any={};
  carga: Boolean = false;

  modalOptions: NgbModalOptions;

  constructor(
    private gestionService: GestionService,
    private municipioService: MunicipioService,
    private entregaBrigada: EntregaBrigadasService,
    private ngModal:NgbModal,
    private puntosDistribucionService: PuntoDistribucionService,
    private entregaPaqueteService: EntregaPaqueteService
  ) { 
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.getAllGestion();
    this.meses = [
      {id: 1, descripcion: 'Enero'},
      {id: 2, descripcion: 'Febrero'},
      {id: 3, descripcion: 'Marzo'},
      {id: 4, descripcion: 'Abril'},
      {id: 5, descripcion: 'Mayo'},
      {id: 6, descripcion: 'Junio'},
      {id: 7, descripcion: 'Julio'},
      {id: 8, descripcion: 'Agosto'},
      {id: 9, descripcion: 'Septiembre'},
      {id: 10, descripcion: 'Octubre'},
      {id: 11, descripcion: 'Noviembre'},
      {id: 12, descripcion: 'Diciembre'}
    ];
    this.getAllMunicipios();
    this.getAllPuntosDistribucion();

    this.paqueteElegido= {
      "fechaEntrega":"2023-05-31",
      "horaEntrega":"10:00",
      "nroDistribucion":1,
      "entregadoBrigada":true,
      "idPaqueteHabilitado": 0,
      "idPuntoDistribucionSedem":0
    };
  }

  getAllGestion() {
    this.gestionService.getAllGestion()
    .subscribe((response) => {
      this.gestiones = response;
      if(this.gestiones.length!=0) {
        this.gestion = this.gestiones[0];
      }
    });
  }

  getAllMunicipios() {
    this.municipioService.getAllMunicipiosActivosBolivia()
    .subscribe((response) => {
      this.municipios = response;
    });
  }

  buscarBrigada() {
    this.entregaBrigada.getBrigada(this.municipio.codigo, this.mes, this.gestion.gestion)
    .subscribe((response) => {
      this.responseActividades = response;
      this.actividades = this.responseActividades.actividad;
    });
  }

  getDetailBrigada(id) {
    this.id_brigada = id;
    this.carga = true;
    this.paqueteHabilitadosDto = [];
    this.entregaBrigada.getDetailBrigada(this.id_brigada)
    .subscribe((response) => {
      this.responseActividadesBeneficiaria = response;
      this.paqueteHabilitadosDto = this.responseActividadesBeneficiaria.actividadBeneficiara;
      this.carga = false;
    });
  }

  modalDetalleBrigada(id, mBrigada) {
    this.ngModal.open(mBrigada, this.modalOptions);
    this.getDetailBrigada(id);
  }

  getAllPuntosDistribucion() {
    this.puntosDistribucionService.getAllPuntoDistribucion()
    .subscribe((response) => {
      this.puntosDistribucion = response;
    });
  }

  seleccionar(id) {
    this.paqueteElegido.idPaqueteHabilitado = id;
  }

  entregarPaquete(){
    
    if(this.paqueteElegido.idPaqueteHabilitado==0 || this.paqueteElegido.idPuntoDistribucionSedem == 0) {
      swal.fire('Alerta', `Debe seleccionar un paquete para realizar la entrega`, 'warning');
    } else {

      this.entregaPaqueteService.entregarPaquete(this.paqueteElegido).subscribe((response) => {  
        swal.fire('Entregado', `Paquete entregado`, 'success');
        this.getDetailBrigada(this.id_brigada);
        this.paqueteElegido.idPaqueteHabilitado = 0;
      });      
    }
  }

  close() {
    this.ngModal.dismissAll();
  }
}
