import { Component, OnInit } from '@angular/core';
import {TipoPermisoService} from './tipo-permiso.service';
import {TipoPermiso} from '../../../entities/TipoPermiso';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import {tap} from 'rxjs/operators';


@Component({
  selector: 'app-tipo-permiso',
  templateUrl: './tipo-permiso.component.html',
  styleUrls: []
})
export class TipoPermisoComponent implements OnInit {

  tituloPanel: string;
  tituloModal: string;
  cargando: boolean;
  tipoPermisos: TipoPermiso[];
  tipoPermiso: TipoPermiso;
  modalOptions: NgbModalOptions;
  nuevo: boolean;
  objTipoPermisoClonado: any;
  total: number;

  /********** paginador **************/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;
  buscar: string;
  pageSize: number;

  constructor(
    private tipoPermisosService: TipoPermisoService,
    private ngModal: NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      size: 'lg',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'GESTIONAR TIPO DE PERMISOS';
    this.cargando = false;
    this.pagina = 0;
    // this.getAllTipoPersmisos();
    this.getAllTipoPermisosPaginados(this.pagina);
  }

  getAllTipoPersmisos() {
    this.cargando = true;
    this.tipoPermisosService.getAllTipoPermisos().subscribe((data: TipoPermiso[]) => {
      this.tipoPermisos = data;
      this.cargando = false;
    });
  }

  getAllTipoPermisosPaginados(pagina: number) {
    this.tipoPermisosService.getAllTipoPermisosPaginados(pagina)
      .pipe(
        tap(response => {
          (response.content as TipoPermiso[]).forEach(tipopermiso => {});
        })
      ).subscribe((data) => {
        this.tipoPermisos = data.content as TipoPermiso[];
        this.total = data.totalElements;
        this.itemsPage = data.pageable.pageSize;
        this.currenPage = data.pageable.pageNumber + 1;
        this.totalElements = data.totalElements;
        this.totalPages = data.totalPages;
        this.cargando = false;
    });
  }

  validar(valor: number) {
    if (valor <= 0) {
      swal.fire('Error', 'El valor para este campo debe ser mayor a 0', 'error')
        .then(() => this.objTipoPermisoClonado.cantidadMaxima = 1);
    }
  }

  amTipoPermisos(tipoPermiso, am) {
    this.ngModal.open(am, this.modalOptions);
    if (tipoPermiso !== undefined) {
      this.tituloModal = 'Editar registro';
      this.objTipoPermisoClonado = JSON.parse(JSON.stringify(tipoPermiso));
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nuevo registro';
      this.objTipoPermisoClonado = {};
      this.objTipoPermisoClonado.cantidadMaxima = 1;
      this.nuevo = true;
    }
  }

  crearTipoPermiso(tipoPermiso: TipoPermiso) {
    this.tipoPermisosService.create(tipoPermiso).subscribe((data: TipoPermiso) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Tipo permiso</b>: Se ha creado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getAllTipoPersmisos();
      });
    });
  }

  actualizarTipoPermiso(tipoPermiso: TipoPermiso) {
    this.tipoPermisosService.update(tipoPermiso).subscribe((data: TipoPermiso) => {
      swal.fire({
        title: 'Editar Registro',
        html: `<b>Tipo permiso</b>: Se ha actualizado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getAllTipoPersmisos();
      });
    });
  }

  eliminarTipoPermiso(id: number) {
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
        this.tipoPermisosService.delete(id).subscribe((data) => {
          swal.fire('Eliminado!', `${data.mensaje}`, 'success');
          this.getAllTipoPersmisos();
        });
      }
    });
  }
  cambioPagina(event) {
    this.pagina = event - 1;
    this.getAllTipoPermisosPaginados(this.pagina);
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
