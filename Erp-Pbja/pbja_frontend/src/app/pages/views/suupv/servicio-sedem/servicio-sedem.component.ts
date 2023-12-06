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
  buscarBeneficiario:any={
    nroDocumento:'12380211',
    fechaNacimiento:'1994-06-13'
  };
  total:number=0;
  carga:boolean=false;
  paquetes:any;
  beneficiario:any={};
  paqueteElegido:any={};
  modalOptions: NgbModalOptions;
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
      size: 'md'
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
      "fechaEntrega":this.formatoFecha(new Date()),
      "horaEntrega":this.formatoHora(new Date()),
      "nroDistribucion":1,
      "entregadoBrigada":false,
      "idPaqueteHabilitado":item.codigo_paquete_habilitado,
      "idPuntoDistribucionSedem":1
    };
    this.ngModal.open(mEntregaPaquete, this.modalOptions);   
  }

  entregarPaquete(){    
    this.entregaPaqueteService.entregarPaquete(this.paqueteElegido).subscribe((response) => {        
      swal.fire('Entregado', `Paquete entregado`, 'success');
      this.close();
      this.getServicio();
    });
  }

  close() {
    this.ngModal.dismissAll();
  }

  formatoFecha(fecha:Date){
    let dia = (fecha.getDate()).toString().padStart(2, '0');  
    let mes = (fecha.getMonth()+1).toString().padStart(2, '0');
    let anio = fecha.getFullYear();
    return `${anio}-${mes}-${dia}`;
  }

  formatoHora(fecha:Date){
    let hora = (fecha.getHours()).toString().padStart(2, '0');
    let minuto = (fecha.getMinutes()).toString().padStart(2, '0');
    let segundo = (fecha.getSeconds()).toString().padStart(2, '0');
    return `${hora}:${minuto}:${segundo}`;
  }

}
