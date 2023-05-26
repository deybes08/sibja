import { Component, OnInit } from '@angular/core';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import swal from "sweetalert2";

@Component({
  selector: 'app-servicio-sedem',
  templateUrl: './servicio-sedem.component.html',
  styleUrls: ['./servicio-sedem.component.css']
})
export class ServicioSedemComponent implements OnInit {

  tituloPanel:string='Test Servicio SEDEM';
  buscarBeneficiario:any={};
  total:number=0;
  carga:boolean=false;
  paquetes:any;
  beneficiario:any={};

  constructor(
    private paqueteHabilitadoService:PaqueteHabilitadoService
  ) { }

  ngOnInit() {
    this.buscarBeneficiario.nroDocumento = "9095580";
    this.buscarBeneficiario.fechaNacimiento = "1990-12-01";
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

}
