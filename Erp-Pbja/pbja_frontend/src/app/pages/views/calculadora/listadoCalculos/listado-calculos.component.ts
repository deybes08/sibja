import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-listado-calculos',
  templateUrl: './listado-calculos.component.html',
  styleUrls: ['./listado-calculos.component.css']
})
export class ListadoCalculosComponent implements OnInit {

  calculos:any=[];
  calculoElegido:any={};
  urlCalculosGestacional:string = '/calculadora';
  modalOptions: NgbModalOptions;
  
  constructor(
    private ngModal: NgbModal,
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,      
      size: "lg",
    };
   }

  ngOnInit() {
    this.listarCalculos();
  }

  listarCalculos(){
    this.calculos = [
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidad:3, mejor:1},
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidad:3, mejor:1},
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidad:3, mejor:1},
      {idCalculo: 1, fum: '2023-01-04', primerControl:'2023-01-04', primerPaquete:'2do', cantidad:3, mejor:1}
    ];
  }

  revisarCalculo(mVerCalculo, item){
    this.calculoElegido= item;
    this.ngModal.open(mVerCalculo, this.modalOptions);
  }

  close() {
    this.ngModal.dismissAll();
  }
  
}
