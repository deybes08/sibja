import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-listado-calculos',
  templateUrl: './listado-calculos.component.html',
  styleUrls: ['./listado-calculos.component.css']
})
export class ListadoCalculosComponent implements OnInit {

  calculos:any=[];
  calculoElegido:any={};
  urlCalculosGestacional:string = '/calculadora';
  
  constructor() { }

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
  }

}
