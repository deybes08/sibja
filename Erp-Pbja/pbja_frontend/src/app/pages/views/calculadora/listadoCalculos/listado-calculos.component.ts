import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Calculo } from '../../../../entities/calculadora/calculo';
import { CalculoService } from './calculo.service';
import { tap } from 'rxjs/operators';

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

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string='';
  estado:string;
  pageSize:number;
  total: number = 0;
  /*****************************/
  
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
   
    this.calculoService.getAllCalculos(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as Calculo[]).forEach(calculo => {});
        })
      ).subscribe(response => {
        this.calculos = response.content as Calculo[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
        this.carga=false;
      });
  }  

  cambioPagina(event) {
    this.pagina = event-1;
    this.listarCalculos();
  }

 /* revisarCalculo(mVerCalculo, item){
    this.calculoElegido= item;
    this.ngModal.open(mVerCalculo, this.modalOptions);
    this.listarResultados();
  }*/

  close() {
    this.ngModal.dismissAll();
  }

 /* listarResultados(){
    this.carga=true;
    this.calculoService.getDetalleCalculoById(this.calculoElegido.idCalculo).subscribe((response) => {
      this.detalleCalculo = response;
      this.carga=false;
    });
  }*/

}
