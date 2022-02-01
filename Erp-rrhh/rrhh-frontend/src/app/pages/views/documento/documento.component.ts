import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Documento } from '../../../entities/documento';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Requisito } from '../../../entities/requisito';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { DocumentoService } from './documento.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-documento',
  templateUrl: './documento.component.html'
})
export class DocumentoComponent implements OnInit {

  documento: Documento = new Documento();
  documentos: Documento[];
  empleado: Empleado = new Empleado();
  filePersonal: FilePersonal;
  modalOptions: NgbModalOptions;
  requisitos: Requisito[];
  requisito: Requisito;

  tituloPanel: string = 'DOCUMENTOS';
  tituloModal: string;
  total: number;
  mostrarVentana: boolean;
  totalDocumentos: number;
  nuevo: boolean;
  ruta: String = '/filepersonal';
  rutaCurso: string = '/curso';
  rutaTitulo: string = '/titulo';
  rutaCas: string = '/cas';

  constructor(private activateRoute: ActivatedRoute, private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService, private ngModal: NgbModal,
    private documentoService: DocumentoService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false,
        size: 'lg'
      };
    }

  ngOnInit() {
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
      }
    );

    this.getAllRequisitosActivos();
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
      });
    });
  }

  getAllRequisitosActivos() {
    this.documentoService.getAllRequisitosActivos()
    .subscribe((response) => {
      this.requisitos = response;
      this.total = this.requisitos.length;
    });
  }

  amDocumento (requisito, am) {
    this.ngModal.open(am, this.modalOptions);
    this.tituloModal = requisito.descripcion;
    this.getDocumentos(requisito);
    this.requisito = requisito;
    this.mostrarVentana = false;
  }

  getDocumentos(requisito) {
    this.documentoService.getAllDocumentoByRequisito(requisito)
    .subscribe((response) => {
      this.documentos = response;
      this.totalDocumentos = this.documentos.length;
    });
  }

  validarVentana(documento) {
    this.mostrarVentana = true;
    if (documento !== undefined) {
      this.documento = documento;
      this.nuevo = false;
    } else {
      this.nuevo = true;
      this.documento = new Documento;
    }
  }

  create(): void {
    this.documento.filePersonal = this.filePersonal;
    this.documento.requisito = this.requisito;
    this.documento.estado = 'ENTREGADO';
    this.documentoService.createDocumento(this.documento)
    .subscribe((response) => {
      this.getDocumentos(this.requisito);
      this.mostrarVentana = false;
      swal.fire('Nuevo Registro', `<b>${this.requisito.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  verificarDocumento(documento) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podra revertir este proceso!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Verificar!'
    })
    .then((result) => {
      if (result.value) {
        this.documento = documento;
        this.documento.estado = "VERIFICADO";
        this.documentoService.updateDocumento(this.documento)
        .subscribe((response) => {
          this.getDocumentos(this.requisito);
          swal.fire('VERIFICADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  anularDocumento(documento) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Anular Registro de Documento!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Anular!'
    })
    .then((result) => {
      if (result.value) {
        this.documento = documento;
        this.documento.estado = 'ANULADO';
        this.documentoService.updateDocumento(this.documento)
        .subscribe((response) => {
          this.getDocumentos(this.requisito);
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  cerrarVentana(): void {
    this.mostrarVentana = false;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
