import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Oficina } from '../../../entities/oficina';
import { Piso } from '../../../entities/piso';
import { PisoService } from '../piso/piso.service';
import { OficinaService } from './oficina.service';
import swal from 'sweetalert2';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { Infraestructura } from '../../../entities/infraestructura';
import { tap } from 'rxjs/operators';
import { ParametrosReporteOficina } from '../../../parametros/ParametrosReporteOficina';

@Component({
  selector: 'app-oficina',
  templateUrl: './oficina.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class OficinaComponent implements OnInit {

  parametrosReportePersonal: ParametrosReporteOficina =  new ParametrosReporteOficina();
  oficina: Oficina;
  oficinas: Oficina[];
  pisos: Piso[];
  piso: Piso;
  infraestructuras: Infraestructura[];
  infraestructura: Infraestructura;
  modalOptions: NgbModalOptions;
  tituloPanel: string = "OFICINAS";

  titulomodal: string;
  nuevo: boolean;
  total: number;
  estadoBoton: boolean = true;

  buscar: any; 
  parametrosBusqueda: object = {};

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  
  estado:string;
  pageSize:number;
  /*****************************/

  constructor(private activateRoute: ActivatedRoute,  private ngModal: NgbModal,
    private paginadorService: PaginadorService, private oficinaService: OficinaService,
    private pisoService: PisoService, private infraestructuraService: InfraestructuraService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };
  }

  ngOnInit() {
    this.getAllInfraestructura();
  }

  amOficina (oficina, am) {
    this.ngModal.open(am, this.modalOptions);
    if (oficina !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.oficina = oficina;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.oficina = new Oficina();
      this.nuevo = true;
    }
  }

  getAllInfraestructura() {
    this.infraestructuraService.getAllInfraestructura()
    .subscribe((response) => {
      this.infraestructuras = response;
    });
  }

  getAllPiso(infraestructura) {
    this.pisoService.getAllPiso(infraestructura)
    .subscribe((response) => {
      this.pisos = response;
      this.getBuscarOficina('idPiso',this.pisos[0].idPiso,'busqueda', 0, true);
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.oficina.piso = this.piso;
      this.oficina.estado = true;
      this.oficinaService.createOficina(this.oficina)
      .subscribe((response) => {
        this.getBuscarOficina('idPiso',this.piso.idPiso,'busqueda', 0, true)
        this.close();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.oficina.descripcion}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });
      });
    }
  }

  update(): void {
    this.oficinaService.updateOficina(this.oficina)
    .subscribe((response) => {
      this.getBuscarOficina('idPiso',this.piso.idPiso,'busqueda', 0, true)
      this.close();
      swal.fire('Actualizacion', `<b>${response.oficina.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(oficina) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
    .then((result) => {
      if (result.value) {
        this.oficina = oficina;
        this.oficina.estado = false;
        this.oficinaService.updateOficina(oficina)
        .subscribe((response) => {
          this.getBuscarOficina('idPiso',this.piso.idPiso,'busqueda', 0, true)
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  getBuscarOficina(clave, valor, disparador, pagina, ejecutarBusqueda) {

    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }

    if (ejecutarBusqueda == true) {
      this.oficinaService
        .getAllOficinaByPiso(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Oficina[]).forEach((oficina) => {});
          })
        )
        .subscribe((response) => {
          this.oficinas = response.content as Oficina[];
          this.total = response.totalElements;

          this.itemsPage = response.pageable.pageSize;
          this.currenPage = response.pageable.pageNumber+1;
          this.totalElements = response.totalElements;
          this.totalPages = response.totalPages;

        });
    }
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarOficina('idPiso',this.piso,'busqueda', this.pagina, true);
  };

  close() {
    this.ngModal.dismissAll();
  }

}
