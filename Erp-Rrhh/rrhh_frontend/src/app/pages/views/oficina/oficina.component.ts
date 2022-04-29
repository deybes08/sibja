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

@Component({
  selector: 'app-oficina',
  templateUrl: './oficina.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class OficinaComponent implements OnInit {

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

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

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
          this.total = response.numberOfElements;

          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(
            pagina,
            response.totalPages
          );
          this.paginas.reverse(); // Correccion para problema con Nginx
        });
    }
  }

  close() {
    this.ngModal.dismissAll();
  }

}
