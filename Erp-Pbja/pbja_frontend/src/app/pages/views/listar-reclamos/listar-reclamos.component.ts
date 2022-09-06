import { Component, OnInit } from '@angular/core';
import { tap } from 'rxjs/operators';
import { Reclamo } from '../../../entities/Reclamo';
import { ReclamoService } from '../reclamo/reclamo.service';

@Component({
  selector: 'app-listar-reclamos',
  templateUrl: './listar-reclamos.component.html',
  styleUrls: []
})
export class ListarReclamosComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  reclamos: Reclamo[];

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

  constructor(private reclamoService: ReclamoService) { }

  ngOnInit() {
    this.tituloPanel = 'Lista de Reclamos Registrados';
    this.buscar = '';
    this.getAllReclamos();

  }

  getAllReclamos() {
    this.reclamoService.getAllReclamos(this.pagina).pipe(
      tap(response => {
        (response.content as Reclamo[]).forEach(paquete => {});
      })
    ).subscribe(response => {
      this.reclamos = response.content as Reclamo[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllReclamos();
  }

}
