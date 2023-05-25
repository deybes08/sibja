import { Component, OnInit } from '@angular/core';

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
  beneficiarios:any;

  constructor() { }

  ngOnInit() {
  }

  getBeneficiario(){

  }

}
