import { Component, OnInit } from '@angular/core';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import swal from "sweetalert2";
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { EntregaPaqueteService } from '../../services/entrega-paquete/entrega-paquete.service';
import { TipoPuntoDistribucion } from '../../../../entities/suppv/tipo-punto-distribucion';
import { PuntoDistribucionService } from '../punto-distribucion/punto-distribucion.service';

@Component({
  selector: 'app-servicio-sedem',
  templateUrl: './servicio-sedem.component.html',
  styleUrls: ['./servicio-sedem.component.css'],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class ServicioSedemComponent implements OnInit {

  tituloPanel:string='Test Servicio SEDEM';
  buscarBeneficiario:any={};
  total:number=0;
  carga:boolean=false;
  paquetes:any;
  beneficiario:any={};
  paqueteElegido:any={};
  modalOptions: NgbModalOptions;
  fechaEntrega: Date = new Date();
  puntosDistribucion : TipoPuntoDistribucion[];
  idPuntoDistribucionSedem: number = 0;

  constructor(
    private paqueteHabilitadoService:PaqueteHabilitadoService,
    private entregaPaqueteService: EntregaPaqueteService,
    private ngModal:NgbModal,
    private puntosDistribucionService: PuntoDistribucionService
  ) { 
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.getAllPuntosDistribucion();
  }

  getServicio(){
    this.carga= true;
    if(this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined){
      this.paqueteHabilitadoService.servicioSedem(this.buscarBeneficiario).subscribe((response) => {   
        this.paquetes=response;
        this.total= this.paquetes.length;
        this.carga= false;
      });
    }else{
      swal.fire(
        "Alerta!!",
        `<b>Los campos</b> : Número de documento y Fecha de nacimiento no deben estar vacios`,
        "warning"
      );
      this.carga= false;
    }    
  }

  getAllPuntosDistribucion() {
    this.puntosDistribucionService.getAllPuntoDistribucion()
    .subscribe((response) => {
      this.puntosDistribucion = response;
    });
  }

  modalEntrega(item, mEntregaPaquete){
    this.paqueteElegido= {
      "fechaEntrega":"2023-05-31",
      "horaEntrega":"10:00",
      "nroDistribucion":1,
      "entregadoBrigada":false,
      "idPaqueteHabilitado":item.codigo_paquete_habilitado,
      "idPuntoDistribucionSedem":1
    };
    this.ngModal.open(mEntregaPaquete, this.modalOptions);   
  }

  entregarPaquete(){
    this.paqueteElegido.idPuntoDistribucionSedem = this.idPuntoDistribucionSedem;
    this.entregaPaqueteService.entregarPaquete(this.paqueteElegido).subscribe((response) => {  
      swal.fire('Entregado', `Paquete entregado`, 'success');
      this.close();
      this.getServicio();
    });      
  }

  close() {
    this.ngModal.dismissAll();
  }

}
