import { Component, OnInit } from '@angular/core';
import { Madre } from '../../../../entities/madre';
import { ReporteService } from '../reporte.service';

@Component({
  selector: 'app-planificacion',
  templateUrl: './planificacion.component.html'
})
export class PlanificacionComponent implements OnInit {

  tituloPanel :String = "Reportes Planificacion";
  dmadres: Madre[];
  ddepartamentos = [];
  departamento: string;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  

  buscar:string;
  estado:boolean;
  pageSize:number;
  /****************************/  

  constructor(private reporteService: ReporteService) { }

  ngOnInit() {
    this.ddepartamentos = [{id:'*',desc:'TODOS'},{id:'CHUQUISACA',desc:'CHUQUISACA'},{id:'LA PAZ',desc:'LA PAZ'},{id:'COCHABAMBA',desc:'COCHABAMBA'},
    {id:'ORURO',desc:'ORURO'},{id:'POTOSI',desc:'POTOSI'},{id:'TARIJA',desc:'TARIJA'},{id:'SANTA CRUZ',desc:'SANTA CRUZ'},{id:'BENI',desc:'BENI'},{id:'PANDO',desc:'PANDO'}];

  }

  verificarBusqueda(){
    let valor;
    if (this.buscar == null || this.buscar === "" || this.buscar === undefined) {
      valor = "*";
    } else {
      valor = this.buscar;
    }

    return valor;
  }

  getMadrePaginado(buscar:string,departamento:string) {
    
    this.buscar = this.verificarBusqueda();

    this.reporteService.getMadresInscritasPaginado(this.pagina,buscar.toUpperCase(),departamento)
    .subscribe((response) => {
      this.dmadres = response.content;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getMadrePaginado(this.buscar,this.departamento);
  };

}
