import { Component, OnInit, Input, OnChanges, SimpleChanges, AfterViewInit } from '@angular/core';

@Component({
  selector: 'paginator-nav',
  templateUrl: './paginator.component.html'
})
export class PaginatorComponent implements OnInit, OnChanges  {

  @Input() paginador: any;
  @Input() ruta: any;
  @Input() buscar: any;

  paginas: number[];

  desde: number;
  hasta: number;
  primeraVez:boolean=true;

  constructor() { }

  ngOnInit() { 
    this.initPaginator()
  }

  ngOnChanges(changes: SimpleChanges){
    let buscarActualizado= changes['buscar'];
    let paginadorActualizado = changes['paginador'];
  
       if(paginadorActualizado && buscarActualizado===undefined){
         this.initPaginator();
         //paginadorActualizado=null;
    }
  }

  private initPaginator(): void{
   
   if (this.paginador.totalPages < 10 && this.paginador.number<10) {
      this.desde=this.paginador.number + 1;
      this.paginas = new Array(this.paginador.totalPages).fill(0).map((_valor, indice) => indice + this.desde);    
    }
    else if (this.paginador.totalPages >10 && (this.paginador.totalPages-this.paginador.number <= 10) ) {
        this.desde = this.paginador.totalPages - 9 ; 
        this.paginas = new Array(10).fill(0).map((_valor, indice) => indice + this.desde);

      }
      else if (this.paginador.totalPages >=10 && this.paginador.totalPages-this.paginador.number >= 10) {
        //this.desde =  this.paginador.number;
        this.desde = Math.min(Math.max(1, this.paginador.number - 4), this.paginador.totalPages - 5);
        this.paginas = new Array(10).fill(0).map((_valor, indice) => indice + this.desde); 
      }
    
  }
}
