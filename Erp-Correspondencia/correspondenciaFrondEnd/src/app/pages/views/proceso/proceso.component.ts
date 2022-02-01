import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Proceso } from '../../../entities/proceso';
import { ProcesoService } from './proceso.service';
import swal from 'sweetalert2';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';

@Component({
  selector: 'app-proceso',
  templateUrl: './proceso.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class ProcesoComponent implements OnInit {

  proceso: Proceso;
  procesos: Proceso[];
  total: number = 0;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;
  tituloPanel: String = "PROCESOS";

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(private procesoService: ProcesoService, private ngModal: NgbModal, private paginadorService: PaginadorService) {
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'lg',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
  }

  getAllProceso() {
    this.procesoService.getAllProceso()
    .subscribe((response) => {
      this.procesos = response;
      this.total=response.length;
    });
  }

  delete(proceso) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
      .then((result) => {
        if (result.value) {
          this.procesoService.deleteProceso(proceso.idProceso)
            .subscribe((response) => {
              this.procesos = this.procesos.filter(dat => dat !== proceso);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amProceso(proceso,am){
    this.ngModal.open(am,this.modalOptions);

    if(proceso !== undefined){
      this.titulo='Edición de Piso';
      this.proceso = proceso;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo Piso';
      this.proceso = new Proceso();
      this.nuevo = true;
    }
  }

  create(): void {
    this.proceso.estado = 'BORRADOR';
    this.proceso.estadoRegistro = true;
    this.procesoService.createProceso(this.proceso)
    .subscribe((response) => {
      this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
      this.ngModal.dismissAll();
      swal.fire('Nuevo Proceso', `<b>${response.proceso.proceso}</b> : ${response.mensaje}`, 'success');
    });
  }

  update(): void {
    this.procesoService.updateProceso(this.proceso)
    .subscribe((response) => {
      this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Piso', `<b>${response.proceso.proceso}</b> : ${response.mensaje}`, 'success');
    });
  }

  getBuscarProceso(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if (disparador == "paginador") {
      if (
        this.buscar == null ||
        this.buscar === "" ||
        this.buscar === undefined
      ) {
        valor = "*";
      } else {
        valor = this.buscar;
      }
    } else {
      if (valor == null || valor === "" || valor === undefined) {
        valor = "*";
      }
    }

    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }

    if (ejecutarBusqueda == true) {
      this.procesoService
        .getAllCursoByCurso(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Proceso[]).forEach((proceso) => {});
          })
        )
        .subscribe((response) => {
          this.procesos = response.content as Proceso[];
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

  aprobarProceso(proceso) {
    this.proceso = proceso;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, aprobar Proceso!'
    })
    .then((result) => {
      if (result.value) {
        this.proceso.estado = "APROBADO";
        this.procesoService.updateProceso(this.proceso)
        .subscribe((response) => {
          this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
          swal.fire('Aprobado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  ponerVigenteProceso(proceso) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, poner en Vigencia el Proceso!'
    })
    .then((result) => {
      if (result.value) {
        this.proceso = proceso;
        this.proceso.estado = "VIGENTE";
        this.procesoService.updateProceso(this.proceso)
        .subscribe((response) => {
          this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
          swal.fire('Proceso Vigente!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  anularProceso(proceso) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, anular el Proceso!'
    })
    .then((result) => {
      if (result.value) {
        this.proceso = proceso;
        this.proceso.estado = "ANULADO";
        this.procesoService.updateProceso(proceso)
        .subscribe((response) => {
          this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
          swal.fire('Proceso Anulado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  borrarProceso(proceso) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminar el Proceso!'
    })
    .then((result) => {
      if (result.value) {
        this.proceso = proceso;
        this.proceso.estadoRegistro = false;
        this.procesoService.updateProceso(proceso)
        .subscribe((response) => {
          this.getBuscarProceso("proceso", "*", "busqueda", 0, true);
          swal.fire('Proceso Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
