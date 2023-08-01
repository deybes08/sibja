import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { detalleCalculo } from '../../../../entities/calculadora/detalleCalculo';

@Component({
  selector: 'app-calculadora-gestacional',
  templateUrl: './calculadora-gestacional.component.html',
  styleUrls: ['./calculadora-gestacional.component.css']
})
export class CalculadoraGestacionalComponent implements OnInit {

  detalleCalculo:detalleCalculo[]=[];
  semanaActual:number=0;
  cantidadPaquetes:number=0;
  modalOptions: NgbModalOptions;
  urlListado:string='/listadoCalculos';

  constructor(
    private ngModal: NgbModal,
    private router: Router,
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,      
      size: "md",
    };
  }

  ngOnInit() {}

  listarResultados(){
    this.detalleCalculo= [
      {idDetalle:1, desde:'04/05/2023', hasta:'04/06/2023', primerPaquete:'1', cantidad:0},
      {idDetalle:2, desde:'05/06/2023', hasta:'04/07/2023', primerPaquete:'2', cantidad:0},
      {idDetalle:3, desde:'05/07/2023', hasta:'03/08/2023', primerPaquete:'3', cantidad:1},
      {idDetalle:4, desde:'04/08/2023', hasta:'15/09/2023', primerPaquete:'4', cantidad:1}
    ];
    this.semanaActual= 21.5;
    this.cantidadPaquetes=2;
  }

  confirmar(mConfirmarCalculo){
    this.ngModal.open(mConfirmarCalculo, this.modalOptions);
  }

  calcular(){
    this.close();
    this.listarResultados();
  }

  close() {
    this.ngModal.dismissAll();
  }

  finalizar(){
    this.router.navigate(
      [`${this.urlListado}`]      
    );
  }

}
