import { Component, OnInit } from '@angular/core';
import { TipoEdadGestacional } from '../../../../entities/suppv/TipoEdadGestacional';
import { TipoEdadGestacionalService } from './tipo-edad-gestacional.service';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipo-edad-gestacional',
  templateUrl: './tipo-edad-gestacional.component.html',
  styleUrls: ['./tipo-edad-gestacional.component.css']
})
export class TipoEdadGestacionalComponent implements OnInit {

  modalOptions: NgbModalOptions;
  tituloPanel: string = 'TIPOS DE EDAD GESTACIONAL';
  tituloModal: string;
  nuevo: boolean;

  tipoEdadesGestacionales: TipoEdadGestacional[];
  tipoEdadGestacional: TipoEdadGestacional;

  constructor(
    private tipoEdadGestacionalService: TipoEdadGestacionalService,
    private ngModal: NgbModal,
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoEdadGestacionalActivos();
  }

  getAllTipoEdadGestacionalActivos() {
    this.tipoEdadGestacionalService.getAllTipoEdadGestacionalActivos()
    .subscribe((response) => {
      this.tipoEdadesGestacionales = response;
    });
  }

  amTipoEdadGEstacional (tipoEdadGestacional, am) {
    this.ngModal.open(am, this.modalOptions);
    if (tipoEdadGestacional !== undefined) {
      this.tituloModal = 'Edición De Registro';
      this.tipoEdadGestacional = tipoEdadGestacional;
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nuevo Registro';
      this.tipoEdadGestacional = new TipoEdadGestacional();
      this.nuevo = true;
    }
  }

  create(): void {
    this.tipoEdadGestacionalService.createTipoEdadGestacional(this.tipoEdadGestacional)
    .subscribe((response) => {

      if( response.status == 200) {
        swal.fire('Alerta!', `${response.mensaje}`, 'warning');
      } else if (response.status == 201) {
        this.getAllTipoEdadGestacionalActivos();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoEdadGestacional.nombreTipo}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
      } else {
        swal.fire('Error al Editar', response.mensaje, 'error');
      }
    });
  }

  update(): void {
    this.tipoEdadGestacionalService.updateTipoEdadGestacional(this.tipoEdadGestacional)
    .subscribe((response) => {
      this.close();
      this.getAllTipoEdadGestacionalActivos();
      swal.fire('Actualizacion', `Tipo área <b>${this.tipoEdadGestacional.nombreTipo}</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(tipoEdadGestacional) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De dar de Baja!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoEdadGestacionalService.updateTipoEdadGestacionalBaja(tipoEdadGestacional)
        .subscribe((response) => {
          this.getAllTipoEdadGestacionalActivos();
          swal.fire('Baja!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(tipoEdadGestacional) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoEdadGestacionalService.updateTipoEdadGestacionalAlta(tipoEdadGestacional)
        .subscribe((response) => {
          if( response.status == 200) {
            swal.fire('Alerta!', `${response.mensaje}`, 'warning');
          } else if (response.status == 201) {
            swal.fire('Habilitado!', `${response.mensaje}`, 'success')
            this.getAllTipoEdadGestacionalActivos();
          } else {
            swal.fire('Error al Editar', response.mensaje, 'error');
          }
        })
      }
    });
  }

  delete(tipoEdadGestacional) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Eliminar!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminar registro!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoEdadGestacionalService.updateTipoEdadGestacionalDelete(tipoEdadGestacional)
        .subscribe((response) => {
          if( response.status == 200) {
            swal.fire('Alerta!', `${response.mensaje}`, 'warning');
          } else if (response.status == 201) {
            swal.fire('Correcto!', `${response.mensaje}`, 'success');
            this.getAllTipoEdadGestacionalActivos();
          } else {
            swal.fire('Error al Editar', response.mensaje, 'error');
          }
          
        })
      }
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
