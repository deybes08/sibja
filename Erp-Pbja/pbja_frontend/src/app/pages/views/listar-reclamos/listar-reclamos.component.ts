import { Component, OnInit } from '@angular/core';
import { tap } from 'rxjs/operators';
import { Reclamo } from '../../../entities/Reclamo';
import { ReclamoBancaria } from '../../../entities/ReclamoBancaria';
import { ReclamoPuntoSedem } from '../../../entities/ReclamoPuntoSedem';
import { ReclamoBancariaService } from '../reclamo/reclamo-bancaria.service';
import { ReclamoSedemService } from '../reclamo/reclamo-sedem.service';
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
  tipoReclamo: string;
  reclamosBancaria: ReclamoBancaria[];
  reclamosSedem: ReclamoPuntoSedem[];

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

  constructor(
    private reclamoService: ReclamoService,
    private reclamoSedemService: ReclamoSedemService,
    private reclamoBancariaService: ReclamoBancariaService
    ) { }

  ngOnInit() {
    this.tipoReclamo = 'ENTIDAD BANCARIA';
    this.tituloPanel = 'Lista de Reclamos Registrados';
    this.buscar = '';
    this.getAllReclamos();
    this.getReclamos(this.tipoReclamo);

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

  getReclamosBancaria() {
    // this.reclamosSedem = [];
    this.reclamoBancariaService.getAllReclamosBancaria(this.pagina).subscribe(pResp => {
      this.reclamosBancaria = pResp.content;
      console.log('entidades:', pResp.content);
      
    })
  }

  getReclamosSedem() {
    // this.reclamosBancaria = [];
    this.reclamoSedemService.getAllReclamosSedem(this.pagina).subscribe(pResp => {
      this.reclamosSedem = pResp.content;
    })
  }

  getReclamos(tipo) {

    if(tipo === 'ENTIDAD BANCARIA') {
      this.getReclamosBancaria();
    } else {
      this.getReclamosSedem();
    }

  }

}
