import { Component, OnInit } from '@angular/core';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import swal from "sweetalert2";
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { EntregaPaqueteService } from '../../services/entrega-paquete/entrega-paquete.service';

@Component({
  selector: 'app-ampliacion',
  templateUrl: './ampliacion.component.html',
  styleUrls: ['./ampliacion.component.css']
})
export class AmpliacionComponent implements OnInit {

  tituloPanel:string='Test Servicio SEDEM';
  buscarBeneficiario:any={
    nroDocumento: '8558768',
    fechaNacimiento: '1988-08-15'
  };
  total:number=0;
  carga:boolean=false;
  paquetes:any;
  beneficiario:any={};
  paqueteElegido:any={};
  modalOptions: NgbModalOptions;

  constructor(
    private paqueteHabilitadoService:PaqueteHabilitadoService,
    private entregaPaqueteService: EntregaPaqueteService,
    private ngModal:NgbModal,
  ) { 
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size:'lg'
    };
  }

  ngOnInit() {
    this.getServicio();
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

  modalEntrega(item, mEntregaPaquete){
    this.paqueteElegido= item;
    this.ngModal.open(mEntregaPaquete, this.modalOptions);   
  }

  ampliarPaquete(){

    // this.entregaPaqueteService.entregarPaquete(this.paqueteElegido).subscribe((response) => {  
    //   swal.fire('Entregado', `Paquete entregado`, 'success');
    //   this.close();
    //   this.getServicio();
    // });      
  }

  close() {
    this.ngModal.dismissAll();
  }

}
