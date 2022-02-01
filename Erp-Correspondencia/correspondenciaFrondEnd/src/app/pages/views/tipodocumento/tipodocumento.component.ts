import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { TipodocumentoService } from './tipodocumento.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipodocumento',
  templateUrl: './tipodocumento.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class TipodocumentoComponent implements OnInit {

  tipoDocumento: TipoDocumento;
  tipoDocumentos: TipoDocumento[];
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

  constructor(private tipoDocumentoService: TipodocumentoService, private ngModal: NgbModal, private paginadorService: PaginadorService) {
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'lg',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
  }

  delete(tipoDocumento) {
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
          this.tipoDocumentoService.deleteTipoDocumento(tipoDocumento.idTipoDocumento)
            .subscribe((response) => {
              this.tipoDocumentos = this.tipoDocumentos.filter(dat => dat !== tipoDocumento);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amTipoDocumento(proceso,am){
    this.ngModal.open(am,this.modalOptions);

    if(proceso !== undefined){
      this.titulo='Edición de Piso';
      this.tipoDocumento = proceso;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo Registro';
      this.tipoDocumento = new TipoDocumento();
      this.nuevo = true;
    }
  }

  create(): void {
    this.tipoDocumento.estado = 'BORRADOR';
    this.tipoDocumento.estadoRegistro = true;
    this.tipoDocumentoService.createTipoDocumento(this.tipoDocumento)
    .subscribe((response) => {
      this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
      this.ngModal.dismissAll();
      swal.fire('Nuevo Proceso', `<b>${response.tipoDocumento.tipo}</b> : ${response.mensaje}`, 'success');
    });
  }

  update(): void {
    this.tipoDocumentoService.updateTipoDocumento(this.tipoDocumento)
    .subscribe((response) => {
      this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Piso', `<b>${response.tipoDocumento.tipo}</b> : ${response.mensaje}`, 'success');
    });
  }

  getBuscarTipoDocumento(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.tipoDocumentoService
        .getAllTipoDocumentoByTipo(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as TipoDocumento[]).forEach((tipoDocumento) => {});
          })
        )
        .subscribe((response) => {
          this.tipoDocumentos = response.content as TipoDocumento[];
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

  aprobarTipoDocumento(tipoDocumento) {
    this.tipoDocumento = tipoDocumento;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, aprobar Tipo Documento!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoDocumento.estado = "APROBADO";
        this.tipoDocumentoService.updateTipoDocumento(this.tipoDocumento)
        .subscribe((response) => {
          this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
          swal.fire('Aprobado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  ponerVigenteTipoDocumento(tipoDocumento) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, poner en Vigencia!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoDocumento = tipoDocumento;
        this.tipoDocumento.estado = "VIGENTE";
        this.tipoDocumentoService.updateTipoDocumento(this.tipoDocumento)
        .subscribe((response) => {
          this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
          swal.fire('Tipo Documento Vigente!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  anularTipoDocumento(tipoDocumento) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, anular el Tipo de Documento!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoDocumento = tipoDocumento;
        this.tipoDocumento.estado = "ANULADO";
        this.tipoDocumentoService.updateTipoDocumento(this.tipoDocumento)
        .subscribe((response) => {
          this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
          swal.fire('Tipo Documento Anulado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  borrarTipoDocumento(tipoDocumento) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminar el Tipo Documento!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoDocumento = tipoDocumento;
        this.tipoDocumento.estadoRegistro = false;
        this.tipoDocumentoService.updateTipoDocumento(this.tipoDocumento)
        .subscribe((response) => {
          this.getBuscarTipoDocumento("tipo", "*", "busqueda", 0, true);
          swal.fire('Tipo Documento Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
