import { Component, OnInit } from '@angular/core';
import {ReclamoBancariaService} from '../reclamo-bancaria.service';
import {ReclamoSedemService} from '../reclamo-sedem.service';
import {catchError, tap} from 'rxjs/operators';
import {ReclamoBancaria} from '../../../../entities/ReclamoBancaria';
import {ReclamoPuntoSedem} from '../../../../entities/ReclamoPuntoSedem';
import {Reclamo} from '../../../../entities/Reclamo';
import {NgbDateStruct, NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {BuscarBeneficiario} from '../../../../parametros/BuscarBeneficiario';
import {fecha, formatdatepicker} from '../../../../config/constantes';
import {ReclamoService} from '../reclamo.service';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';

@Component({
  selector: 'app-lista-reclamos',
  templateUrl: './lista-reclamos.component.html',
  styleUrls: []
})
export class ListaReclamosComponent implements OnInit {

  tipo: string;
  total = 0;
  tituloPanel: string;
  verLinkModal: boolean;
  modalOptions: NgbModalOptions;
  reclamosBancarios: ReclamoBancaria[];
  reclamosSedem: ReclamoPuntoSedem[];
  motivo: string;
  habilitarBusqueda: boolean;
  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  detalle: any;
  reclamo: Reclamo;

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina = 0;

  buscar: string;
  estado: string;
  pageSize: number;
  /*****************************/

  constructor(
    private reclamoBancariaService: ReclamoBancariaService,
    private reclamoSedemService: ReclamoSedemService,
    private reclamoService: ReclamoService,
    private ngModal: NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.tituloPanel = 'Lista de Reclamos Registrados';
    this.tipo = 'ENTIDAD BANCARIA';
    this.verLinkModal = true;
    this.habilitarBusqueda = false;
    this.motivo = '';
    const fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };
    this.getMostrarReclamos(this.tipo);
  }

  getReclamosBancarias () {
    this.reclamoBancariaService.getAllReclamosBancaria(this.pagina).pipe(
      tap(response => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {});
      })
    ).subscribe(response => {
      this.reclamosBancarios = response.content as ReclamoBancaria[];
      this.total = response.totalElements;
      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber + 1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getReclamosSedem () {
    this.reclamoSedemService.getAllReclamosPuntoSedem(this.pagina).pipe(
      tap(response => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {});
      })
    ).subscribe(response => {
      this.reclamosSedem = response.content as ReclamoPuntoSedem[];
      this.total = response.totalElements;
      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber + 1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getMostrarReclamos (tipo: string) {
    if (tipo === 'ENTIDAD BANCARIA') {
      this.getReclamosBancarias();
    } else {
      this.getReclamosSedem();
    }
  }

  buscarReclamosBeneficiario () {
    const { nroDocumento, fechaNacimiento } = this.buscarBeneficiario;
    if (nroDocumento !== '' && fechaNacimiento !== '') {
      if (this.tipo === 'PUNTO SEDEM') {
        this.reclamoSedemService.buscarReclamoSedem(nroDocumento, formatdatepicker(fechaNacimiento))
          .subscribe((data: ReclamoPuntoSedem[]) => {
            this.reclamosSedem =  data;
          });
      } else {
        this.reclamoBancariaService.buscarReclamoBancaria(nroDocumento, formatdatepicker(fechaNacimiento))
          .subscribe((data: ReclamoBancaria[]) => {
            this.reclamosBancarios =  data;
          });
      }
    } else {
      swal.fire({
        title: 'Error al enviar la información',
        html:
          `<b>Verifique que los datos esten correctamente llenados`,
        icon: 'error',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Ok'
      });
    }
  }

  mostrarModalMotivo(detalle: any, idModal, tipo: string) {
    this.ngModal.open(idModal, this.modalOptions);
    this.detalle = detalle;
  }

  openModalObservacion (reclamo: Reclamo, idModal) {
    this.modalOptions.size = 'xs';
    this.ngModal.open(idModal, this.modalOptions);
    this.reclamo = reclamo;
  }

  guardarObservacion (reclamo: Reclamo) {
    this.reclamoService.updateReclamo(reclamo).pipe(
      catchError(e => {
        swal.fire('Error al Actualizar la información', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe((data: Reclamo) => {
      swal.fire({
        title: 'Registro de Observación',
        html:
          `<b>Datos enviado correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
      });
    });
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getMostrarReclamos(this.tipo);
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  limpiarBusqueda () {
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.habilitarBusqueda = false;
    this.getMostrarReclamos(this.tipo);
  }
}
