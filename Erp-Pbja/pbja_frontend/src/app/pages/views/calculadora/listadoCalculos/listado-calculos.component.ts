import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Calculo } from '../../../../entities/calculadora/calculo';
import { detalleCalculo } from '../../../../entities/calculadora/detalleCalculo';

@Component({
  selector: 'app-listado-calculos',
  templateUrl: './listado-calculos.component.html',
  styleUrls: ['./listado-calculos.component.css']
})
export class ListadoCalculosComponent implements OnInit {

  calculos:Calculo[];
  calculoElegido:Calculo;
  urlCalculosGestacional:string = '/calculadora';
  modalOptions: NgbModalOptions;
  detalleCalculo:detalleCalculo[];
  semanaActual:number=0;
  cantidadPaquetes:number=0;
  
  constructor(
    private ngModal: NgbModal,
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,      
      size: "xl",
    };
   }

  ngOnInit() {
    this.listarCalculos();
  }

  listarCalculos(){
    this.calculos = [
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidadPaquetes:3, semanaActual:0},
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidadPaquetes:3, semanaActual:0},
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidadPaquetes:3, semanaActual:0},
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidadPaquetes:3, semanaActual:0}
    ];
  }

  revisarCalculo(mVerCalculo, item){
    this.calculoElegido= item;
    this.ngModal.open(mVerCalculo, this.modalOptions);
    this.listarResultados();
  }

  close() {
    this.ngModal.dismissAll();
  }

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

}
