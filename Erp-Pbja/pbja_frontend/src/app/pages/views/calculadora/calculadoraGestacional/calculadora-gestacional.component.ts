import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import Swal from 'sweetalert2';
import { Calculo } from '../../../../entities/calculadora/calculo';
import { detalleCalculo } from '../../../../entities/calculadora/detalleCalculo';
import { CalculoService } from '../listadoCalculos/calculo.service';
import { calculadoraDto } from '../../../../entities/Dto/Calculadora';
import * as moment from 'moment';

@Component({
  selector: 'app-calculadora-gestacional',
  templateUrl: './calculadora-gestacional.component.html',
  styleUrls: ['./calculadora-gestacional.component.css']
})
export class CalculadoraGestacionalComponent implements OnInit {

  //detalleCalculo:detalleCalculo[]=[];
  detalleCalculo :calculadoraDto[]=[];
  semanaActual:number=0;
  cantidadPaquetes:number=0;
  modalOptions: NgbModalOptions;
  urlListado:string='/listadoCalculos';
  fechaControl: string;
  fechaUltimaMenstruacion: string;
  primerPaqueteEsperado:number=0;
  ejemplos:any=[];
  fechaFum : string;
  primerControl:string;
// calculo:Calculo=new Calculo();
  carga:boolean=false;

  constructor(
    private ngModal: NgbModal,
    private router: Router,
    private calculoservice:CalculoService
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,      
      size: "md",
    };
  }

  ngOnInit() {
    this.listarEjemplos();
  }

  confirmar(mConfirmarCalculo){
    this.ngModal.open(mConfirmarCalculo, this.modalOptions);
  }

  calcular(){
    this.close();
    this.generarCronograma();
  }

  close() {
    this.ngModal.dismissAll();
  }

  finalizar(){
    this.router.navigate(
      [this.urlListado]      
    );
  }

  generarCronograma() {

    this.fechaFum=this.fechaUltimaMenstruacion;
    this.primerControl=this.fechaControl;
    this.carga=true;
    this.calculoservice.getCalculoGestograma(this.primerControl,this.fechaFum,).subscribe((response) => {
      if(response.codigo==1){
          this.detalleCalculo = response.cronogramaGestacional;
          this.limpiarParametros();
          this.carga=false;         
      }  
      else{
      this.carga=false;  
      Swal.fire('Atención!', response.mensaje, 'warning');
     }
    console.log("el cronograma es ",response.cronogramaGestacional);
    this.cantidadPaquetes = 4;
    for (let i = 0; i < response.cronogramaGestacional.length; i++) {
    if(response.cronogramaGestacional[i].fechaControl != null){
         this.cantidadPaquetes   = this.cantidadPaquetes-i;
        }
     }
    },(err) => {
      this.carga=false;  
      Swal.fire('Atención!', err.error.mensaje, 'warning');
    });    
  }
  limpiarParametros(){
    this.fechaControl='';
    this.fechaUltimaMenstruacion='';
  }

  ////ayuda///
  listarEjemplos(){
    this.ejemplos=[
      {
       "fum": "2022-08-20",
       "fechaControl": "2023-01-13"
      },
      {
       "fum": "2022-09-10",
       "fechaControl": "2023-05-16"
      },
      {
       "fum": "2022-12-12",
       "fechaControl": "2023-04-06"
      },
      {
       "fum": "2022-11-10",
       "fechaControl": "2023-04-25"
      },
      {
       "fum": "2022-08-15",
       "fechaControl": "2023-03-17"
      },
      {
       "fum": "2022-11-05",
       "fechaControl": "2023-04-20"
      },
      {
       "fum": "2022-07-04",
       "fechaControl": "2023-01-16"
      },
      {
       "fum": "2022-09-23",
       "fechaControl": "2023-02-16"
      },
      {
       "fum": "2022-08-25",
       "fechaControl": "2023-01-25"
      },
      {
       "fum": "2022-11-26",
       "fechaControl": "2023-04-17"
      },
      {
       "fum": "2022-12-05",
       "fechaControl": "2023-05-10"
      },
      {
       "fum": "2022-09-10",
       "fechaControl": "2023-02-16"
      },
      {
       "fum": "2022-09-20",
       "fechaControl": "2023-02-27"
      },
      {
       "fum": "2022-10-09",
       "fechaControl": "2023-03-22"
      },
      {
       "fum": "2022-06-16",
       "fechaControl": "2023-03-03"
      },
      {
       "fum": "2022-10-30",
       "fechaControl": "2023-04-28"
      },
      {
       "fum": "2022-11-08",
       "fechaControl": "2023-04-26"
      },
      {
       "fum": "2022-09-06",
       "fechaControl": "2023-02-09"
      },
      {
       "fum": "2022-08-26",
       "fechaControl": "2023-03-22"
      },
      {
       "fum": "2022-12-09",
       "fechaControl": "2023-05-29"
      },
      {
       "fum": "2022-12-16",
       "fechaControl": "2023-05-22"
      },
      {
       "fum": "2022-09-16",
       "fechaControl": "2023-02-16"
      },
      {
       "fum": "2022-07-16",
       "fechaControl": "2023-01-30"
      },
      {
       "fum": "2022-12-30",
       "fechaControl": "2023-05-24"
      },
      {
       "fum": "2022-10-20",
       "fechaControl": "2023-03-24"
      },
      {
       "fum": "2022-07-08",
       "fechaControl": "2023-01-16"
      },
      {
       "fum": "2022-11-05",
       "fechaControl": "2023-04-05"
      },
      {
       "fum": "2022-05-29",
       "fechaControl": "2023-01-30"
      },
      {
       "fum": "2022-10-05",
       "fechaControl": "2023-03-23"
      },
      {
       "fum": "2022-09-05",
       "fechaControl": "2023-03-24"
      },
      {
       "fum": "2022-10-20",
       "fechaControl": "2023-03-15"
      },
      {
       "fum": "2022-11-22",
       "fechaControl": "2023-05-10"
      },
      {
       "fum": "2022-09-03",
       "fechaControl": "2023-02-08"
      },
      {
       "fum": "2022-10-22",
       "fechaControl": "2023-04-24"
      },
      {
       "fum": "2022-06-07",
       "fechaControl": "2023-01-05"
      },
      {
       "fum": "2022-07-28",
       "fechaControl": "2023-01-20"
      },
      {
       "fum": "2022-12-10",
       "fechaControl": "2023-05-15"
      },
      {
       "fum": "2022-11-27",
       "fechaControl": "2023-03-07"
      },
      {
       "fum": "2022-11-01",
       "fechaControl": "2023-04-06"
      },
      {
       "fum": "2022-11-24",
       "fechaControl": "2023-05-16"
      },
      {
       "fum": "2022-09-18",
       "fechaControl": "2023-01-31"
      },
      {
       "fum": "2022-12-14",
       "fechaControl": "2023-05-05"
      },
      {
       "fum": "2022-09-09",
       "fechaControl": "2023-02-14"
      },
      {
       "fum": "2022-07-23",
       "fechaControl": "2023-01-13"
      },
      {
       "fum": "2022-08-16",
       "fechaControl": "2023-02-09"
      },
      {
       "fum": "2022-08-26",
       "fechaControl": "2023-01-30"
      },
      {
       "fum": "2022-08-14",
       "fechaControl": "2023-01-10"
      },
      {
       "fum": "2022-09-16",
       "fechaControl": "2023-02-23"
      },
      {
       "fum": "2022-11-20",
       "fechaControl": "2023-04-19"
      },
      {
       "fum": "2022-10-01",
       "fechaControl": "2023-02-27"
      },
      {
       "fum": "2022-09-27",
       "fechaControl": "2023-02-21"
      },
      {
       "fum": "2023-01-25",
       "fechaControl": "2023-06-09"
      },
      {
       "fum": "2022-12-15",
       "fechaControl": "2023-05-15"
      },
      {
       "fum": "2022-09-27",
       "fechaControl": "2023-02-27"
      },
      {
       "fum": "2022-10-14",
       "fechaControl": "2023-04-19"
      },
      {
       "fum": "2022-10-26",
       "fechaControl": "2023-03-28"
      },
      {
       "fum": "2022-09-21",
       "fechaControl": "2023-02-13"
      },
      {
       "fum": "2022-11-01",
       "fechaControl": "2023-04-05"
      },
      {
       "fum": "2022-09-25",
       "fechaControl": "2023-03-01"
      },
      {
       "fum": "2022-07-20",
       "fechaControl": "2023-02-24"
      },
      {
       "fum": "2022-08-13",
       "fechaControl": "2023-01-20"
      },
      {
       "fum": "2022-07-23",
       "fechaControl": "2023-04-06"
      },
      {
       "fum": "2022-07-14",
       "fechaControl": "2023-03-24"
      },
      {
       "fum": "2022-12-20",
       "fechaControl": "2023-05-04"
      },
      {
       "fum": "2022-08-15",
       "fechaControl": "2023-02-28"
      },
      {
       "fum": "2022-10-17",
       "fechaControl": "2023-03-21"
      },
      {
       "fum": "2022-10-14",
       "fechaControl": "2023-03-10"
      },
      {
       "fum": "2022-11-25",
       "fechaControl": "2023-04-28"
      },
      {
       "fum": "2022-08-19",
       "fechaControl": "2023-03-02"
      },
      {
       "fum": "2022-11-05",
       "fechaControl": "2023-04-20"
      },
      {
       "fum": "2022-09-16",
       "fechaControl": "2023-03-01"
      },
      {
       "fum": "2022-12-25",
       "fechaControl": "2023-06-05"
      },
      {
       "fum": "2022-07-22",
       "fechaControl": "2023-01-20"
      },
      {
       "fum": "2022-12-15",
       "fechaControl": "2023-05-29"
      },
      {
       "fum": "2022-06-15",
       "fechaControl": "2023-02-24"
      },
      {
       "fum": "2022-09-10",
       "fechaControl": "2023-02-24"
      },
      {
       "fum": "2022-11-03",
       "fechaControl": "2023-04-17"
      },
      {
       "fum": "2022-11-25",
       "fechaControl": "2023-04-25"
      },
      {
       "fum": "2022-09-03",
       "fechaControl": "2023-02-10"
      },
      {
       "fum": "2022-10-09",
       "fechaControl": "2023-03-18"
      },
      {
       "fum": "2022-10-22",
       "fechaControl": "2023-04-06"
      },
      {
       "fum": "2022-11-30",
       "fechaControl": "2023-05-09"
      },
      {
       "fum": "2022-08-28",
       "fechaControl": "2023-01-31"
      },
      {
       "fum": "2022-12-28",
       "fechaControl": "2023-05-23"
      },
      {
       "fum": "2022-09-20",
       "fechaControl": "2023-02-15"
      },
      {
       "fum": "2022-09-16",
       "fechaControl": "2023-03-11"
      },
      {
       "fum": "2022-09-19",
       "fechaControl": "2023-02-28"
      },
      {
       "fum": "2022-07-06",
       "fechaControl": "2023-01-12"
      },
      {
       "fum": "2022-06-04",
       "fechaControl": "2023-01-26"
      },
      {
       "fum": "2022-10-24",
       "fechaControl": "2023-03-27"
      },
      {
       "fum": "2022-08-25",
       "fechaControl": "2023-03-15"
      },
      {
       "fum": "2022-11-20",
       "fechaControl": "2023-04-04"
      },
      {
       "fum": "2022-08-20",
       "fechaControl": "2023-01-10"
      },
      {
       "fum": "2022-08-10",
       "fechaControl": "2023-01-10"
      },
      {
       "fum": "2022-10-28",
       "fechaControl": "2023-03-27"
      },
      {
       "fum": "2022-09-01",
       "fechaControl": "2023-01-24"
      },
      {
       "fum": "2022-11-15",
       "fechaControl": "2023-04-20"
      },
      {
       "fum": "2022-09-11",
       "fechaControl": "2023-03-01"
      },
      {
       "fum": "2022-08-06",
       "fechaControl": "2023-02-05"
      },
      {
       "fum": "2022-08-03",
       "fechaControl": "2023-01-16"
      },
      {
       "fum": "2022-10-07",
       "fechaControl": "2023-03-07"
      },
      {
       "fum": "2022-09-18",
       "fechaControl": "2023-02-24"
      },
      {
       "fum": "2022-09-24",
       "fechaControl": "2023-03-07"
      },
      {
       "fum": "2022-07-04",
       "fechaControl": "2023-01-13"
      },
      {
       "fum": "2022-06-04",
       "fechaControl": "2023-01-26"
      },
      {
       "fum": "2022-11-18",
       "fechaControl": "2023-04-20"
      },
      {
       "fum": "2022-09-20",
       "fechaControl": "2023-03-02"
      },
      {
       "fum": "2022-12-21",
       "fechaControl": "2023-05-25"
      },
      {
       "fum": "2022-10-20",
       "fechaControl": "2023-03-23"
      },
      {
       "fum": "2022-09-25",
       "fechaControl": "2023-02-28"
      },
      {
       "fum": "2022-09-09",
       "fechaControl": "2023-02-13"
      },
      {
       "fum": "2022-07-03",
       "fechaControl": "2023-03-15"
      },
      {
       "fum": "2022-12-21",
       "fechaControl": "2023-05-22"
      },
      {
       "fum": "2018-06-03",
       "fechaControl": "2023-06-23"
      },
      {
       "fum": "2022-12-15",
       "fechaControl": "2023-05-28"
      },
      {
       "fum": "2022-10-05",
       "fechaControl": "2023-03-09"
      },
      {
       "fum": "2022-08-30",
       "fechaControl": "2023-01-12"
      },
      {
       "fum": "2022-08-30",
       "fechaControl": "2023-02-17"
      },
      {
       "fum": "2022-12-13",
       "fechaControl": "2023-05-19"
      }
     ];
  }

  verAyuda(mAyuda){
    this.ngModal.open(mAyuda, this.modalOptions);
  }

  elegirAyuda(item){
    this.fechaControl= item.fechaControl;
    this.fechaUltimaMenstruacion= item.fum;
    this.close();
  }
  //fin ayuda /////

}
