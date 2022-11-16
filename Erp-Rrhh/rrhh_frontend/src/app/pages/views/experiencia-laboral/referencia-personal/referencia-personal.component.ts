import {Component, Input, OnInit} from '@angular/core';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {ReferenciaPersonal} from '../../../../entities/ReferenciaPersonal';
import {ReferenciaPersonalService} from './referencia-personal.service';
import swal from 'sweetalert2';
import {ExperienciaLaboralComponent} from '../experiencia-laboral.component';

@Component({
  selector: 'app-referencia-personal',
  templateUrl: './referencia-personal.component.html',
  styleUrls: ['./referencia-personal.component.css']
})
export class ReferenciaPersonalComponent implements OnInit {

  @Input() referencias: any;
  @Input() experienciaLaboral: any;

  modalOptions: NgbModalOptions;
  referenciaPersonal: ReferenciaPersonal;
  tituloModal: string;
  nuevo: boolean;
  objReferenciaPersonalClonado: any;

  constructor(
    private ngModal: NgbModal,
    private _referenciaPersonalService: ReferenciaPersonalService,
    private _experienciaLaboralComponent: ExperienciaLaboralComponent
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg',
      centered: true
    };
  }

  ngOnInit() {
  }

  amReferenciaPersonal(referencia, am) {
    this.ngModal.open(am, this.modalOptions);
    if (referencia !== undefined) {
      this.tituloModal = 'Editar Referencia Personal';
      // this.referenciaPersonal = referencia;
      this.objReferenciaPersonalClonado = JSON.parse(JSON.stringify(referencia));
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nueva Referencia Personal';
      this.objReferenciaPersonalClonado = {};
      // this.referenciaPersonal = new ReferenciaPersonal();
      this.nuevo = true;
    }
  }

  guardarRegistro(referenciaPersonal: ReferenciaPersonal) {
    console.log(referenciaPersonal);
    // delete this.experienciaLaboral.referenciaPersonal;
    referenciaPersonal.idExperienciaLaboral = this.experienciaLaboral.idExperienciaLaboral;
    console.log('data', referenciaPersonal);
    this._referenciaPersonalService.create(referenciaPersonal).subscribe((data: ReferenciaPersonal) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Referencia Personal</b>: Se ha creado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this._experienciaLaboralComponent.getBuscarExperienciaLaboral();
      });
    });
  }

  editarRegistro(referenciaPersonal: ReferenciaPersonal) {
    this._referenciaPersonalService.update(referenciaPersonal.idReferenciaPersonal, referenciaPersonal).subscribe((data: ReferenciaPersonal) => {
      swal.fire({
        title: 'Editar Registro',
        html: `<b>Referencia Personal</b>: Se ha actualizado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this._experienciaLaboralComponent.getBuscarExperienciaLaboral();
      });
    });
  }

  eliminarRegistro(id: number) {
    swal.fire({
      title: 'Esta seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminalo!'
    }).then((result) => {
      if (result.value) {
        this._referenciaPersonalService.delete(id).subscribe((data) => {
          swal.fire('Eliminado!', `${data.mensaje}`, 'success');
          this._experienciaLaboralComponent.getBuscarExperienciaLaboral();
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
