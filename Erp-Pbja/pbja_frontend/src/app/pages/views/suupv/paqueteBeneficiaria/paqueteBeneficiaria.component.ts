import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from "sweetalert2";
import { PaqueteEliminado } from '../../../../entities/suppv/paqueteEliminado';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import { PaqueteEliminadoService } from '../../services/paqueteEliminado/paqueteEliminado.service';
import { PaqueteService } from '../paquete/paquete.service';

@Component({
  selector: 'app-paqueteBeneficiaria',
  templateUrl: './paqueteBeneficiaria.component.html',
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class PaqueteBeneficiariaComponent implements OnInit {

  tituloPanel:string='Paquetes Beneficiaria';
  buscarBeneficiario:any={
    nroDocumento:'',
    fechaNacimiento:''
  };
  total:number=0;
  carga:boolean=false;
  paquetes:any;
  paqueteEliminado: PaqueteEliminado;
  paquetesEliminados: PaqueteEliminado[];
  modalOptions: NgbModalOptions;

  constructor(
    private paqueteHabilitadoService:PaqueteHabilitadoService,
    private paqueteEliminadoService: PaqueteEliminadoService,
    private paqueteService: PaqueteService,
    private ngModal:NgbModal
  ) { 
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size: 'md'
    };
  }

  ngOnInit() {
  }

  getPaquetesBeneficiaria(){
    this.carga= true;
    if(this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined){
      this.paqueteHabilitadoService.servicioSedem(this.buscarBeneficiario).subscribe((response) => {   
        this.paquetes=response;
        this.total= this.paquetes.length;
        this.carga= false;
      });

      this.paqueteEliminadoService.getAllPaqueteEliminado(this.buscarBeneficiario).subscribe((response) => {
        this.paquetesEliminados = response;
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

  eliminarPaquete(paquete) {

    this.paqueteService.getPaquete(paquete.codigo_paquete_habilitado)
    .subscribe((response) => {
      console.log(response)
      if(response.estado !== 'ENTREGADO' ){
        swal.fire({
          title: 'Estás seguro?',
          text: '¡No podrás revertir esto!',
          icon: 'warning',
          showCancelButton: true,
          confirmButtonColor: '#00acac',
          cancelButtonColor: '#d33',
          confirmButtonText: 'Si, eliminar Paquete!'
        })
        .then((result) => {
          if (result.value) {        
            this.paqueteEliminadoService.createPaqueteEliminado(paquete)
            .subscribe((response) => {
              this.getPaquetesBeneficiaria();
              swal.fire('Eliminado!', `${response.mensaje}`, 'success');
            });
          }
        });
      }else{
        swal.fire('Atencion!', `No se puede eliminar el Paquete debido a que fue entregado por SEDEM`, 'warning');
      }
    });
  }



  close() {
    this.ngModal.dismissAll();
  }


}
