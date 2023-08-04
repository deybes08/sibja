import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Calculo } from '../../../../entities/calculadora/calculo';
import { detalleCalculo } from '../../../../entities/calculadora/detalleCalculo';
import { CalculoService } from './calculo.service';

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
  detalleCalculo:any=[];
  semanaActual:number=0;
  cantidadPaquetes:number=0;
  carga:boolean=false;
  
  constructor(
    private ngModal: NgbModal,
    private calculoService: CalculoService,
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
    this.carga=true;
    this.calculoService.getAllCalculos().subscribe((response) => {
      this.calculos = response;
      this.carga=false;
    });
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
    this.carga=true;
    this.calculoService.getDetalleCalculoById(this.calculoElegido.idCalculo).subscribe((response) => {
      this.detalleCalculo = response;
      this.carga=false;
    });
  }

}
