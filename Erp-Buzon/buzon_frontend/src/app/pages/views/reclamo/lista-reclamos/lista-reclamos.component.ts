import {Component, OnInit} from '@angular/core';
import {ReclamoBancariaService} from '../reclamo-bancaria.service';
import {ReclamoSedemService} from '../reclamo-sedem.service';
import {catchError, tap} from 'rxjs/operators';
import {ReclamoBancaria} from '../../../../entities/ReclamoBancaria';
import {ReclamoPuntoSedem} from '../../../../entities/ReclamoPuntoSedem';
import {Reclamo} from '../../../../entities/Reclamo';
import {NgbDateStruct, NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {BuscarBeneficiario} from '../../../../parametros/BuscarBeneficiario';
import {formatdatepicker} from '../../../../config/constantes';
import {ReclamoService} from '../reclamo.service';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {environment} from '../../../../../environments/environment';
import {UploadService} from '../../upload/upload.service';
import {HttpEventType} from '@angular/common/http';
import {UsuarioService} from '../../usuario/usuario.service';
import {LoginService} from '../../login/login.service';

@Component({
  selector: 'app-lista-reclamos',
  templateUrl: './lista-reclamos.component.html',
  styleUrls: []
})
export class ListaReclamosComponent implements OnInit {

  tipo: string;
  total = 0;
  totalSedem = 0;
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
  progreso: number;
  carga: boolean;
  imagen1: boolean;
  imagen2: boolean;
  host: string;
  archivo: File;
  dptosUsuario: any;
  idDpto: number;
  tipoArch: string;
  observacion: string;
  cargando: boolean;

  /*******Para paginador bancaria*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina = 0;

  buscar: string;
  estado: string;
  pageSize: number;

  /*****************************/

  /*******Para paginador sedem*******/
  itemsPageSedem: number;
  currenPageSedem: number;
  totalElementsSedem: number;
  totalPagesSedem: number;
  paginaSedem = 0;

  buscarSedem: string;
  estadoSedem: string;
  pageSizeSedem: number;

  /*****************************/

  constructor(
    private reclamoBancariaService: ReclamoBancariaService,
    private reclamoSedemService: ReclamoSedemService,
    private reclamoService: ReclamoService,
    private uploadService: UploadService,
    private usuarioService: UsuarioService,
    private loginService: LoginService,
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
    this.fechaLimitInicio = {year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1};
    this.fechaLimitFin = {year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31};
    this.progreso = 0;
    this.imagen1 = false;
    this.imagen2 = false;
    this.host = `${environment.host}/api/reclamo/mostrararchivo/`;
    this.archivo = null;
    this.idDpto = 1;
    this.observacion = '';
    this.cargando = false;
    this.getMostrarReclamos(this.tipo);
    this.getAllDepartamentosUsuario();
  }

  getAllDepartamentosUsuario() {
    const {idusuario} = this.loginService.usuario;
    this.usuarioService.getAllDepartamentosUsuario(idusuario).subscribe((data) => {
      this.dptosUsuario = data.departamentos;
    });
  }

  getReclamosBancarias() {
    this.cargando = true;
    this.reclamoBancariaService.getAllReclamosBancaria(this.pagina, this.idDpto).pipe(
      tap(response => {
        (response.content as ReclamoBancaria[]).forEach(reclamo => {
        });
      })
    ).subscribe(response => {
      this.cargando = false;
      console.log('bancaria', response);
      this.reclamosBancarios = response.content as ReclamoBancaria[];
      this.total = response.totalElements;
      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber + 1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getReclamosSedem() {
    this.cargando = true;
    this.reclamoSedemService.getAllReclamosPuntoSedem(this.paginaSedem, this.idDpto).pipe(
      tap(response => {
        (response.content as ReclamoPuntoSedem[]).forEach(reclamo => {
        });
      })
    ).subscribe(response => {
      this.cargando = false;
      console.log('sedem', response);
      this.reclamosSedem = response.content as ReclamoPuntoSedem[];
      this.totalSedem = response.totalElements;
      this.itemsPageSedem = response.pageable.pageSize;
      this.currenPageSedem = response.pageable.pageNumber + 1;
      this.totalElementsSedem = response.totalElements;
      this.totalPagesSedem = response.totalPages;
    });
  }

  getMostrarReclamos(tipo: string) {
    if (tipo === 'ENTIDAD BANCARIA') {
      this.getReclamosBancarias();
      this.pagina = 0;
    } else {
      this.getReclamosSedem();
      this.paginaSedem = 0;
    }
  }

  buscarReclamosBeneficiario() {
    this.cargando = true;
    const {nroDocumento, fechaNacimiento} = this.buscarBeneficiario;
    if (nroDocumento !== '') {
      if (this.tipo === 'PUNTO SEDEM') {
        this.reclamoSedemService.buscarReclamoSedem(nroDocumento)
          .subscribe((data: ReclamoPuntoSedem[]) => {
            this.cargando = false;
            this.reclamosSedem = data;
          });
      } else {
        this.reclamoBancariaService.buscarReclamoBancaria(nroDocumento)
          .subscribe((data: ReclamoBancaria[]) => {
            this.cargando = false;
            this.reclamosBancarios = data;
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

  openModalObservacion(reclamo: Reclamo, idModal) {
    this.ngModal.open(idModal, this.modalOptions);
    this.reclamo = reclamo;
    this.observacion = reclamo.atencion;
  }

  guardarObservacion(reclamo: Reclamo) {
    reclamo.atencion = this.observacion;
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

  openModalArchivo(reclamo: Reclamo, idModal, tipo) {
    this.reclamo = reclamo;
    this.tipoArch = tipo;
    this.imagen2 = false;
    this.imagen1 = false;
    this.ngModal.open(idModal, this.modalOptions);
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.paginaSedem = event - 1;
    this.getMostrarReclamos(this.tipo);
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  limpiarBusqueda() {
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.habilitarBusqueda = false;
    this.getMostrarReclamos(this.tipo);
  }

  // Metodos para la imagen
  normal() {
    this.imagen1 = false;
    this.imagen2 = false;
  }

  ampliar(imagen) {
    if (imagen === 'img1') {
      this.imagen2 = true;
    } else {
      this.imagen1 = true;
    }
  }

  // Metodos para cargar el archivo
  seleccionarArchivo(event) {
    console.log(event.target.files[0]);
    this.archivo = event.target.files[0];
    this.progreso = 0;
    const nombreArchivo = event.target.files[0].name;
    const extensionesPermitidas = /(.jpg|.jpeg|.png|.gif)$/i;
    if (!extensionesPermitidas.exec(nombreArchivo)) {
      swal.fire(
        'Error al selecionar el Archivo',
        'El archivo debe pertenecer a uno de los siguientes tipos Imagen',
        'error'
      );
      this.archivo = null;
    }
  }

  subirArchivo(subirArchivoForm, reclamo: Reclamo) {
    if (this.archivo === null) {
      swal.fire('Atencion!', 'Debe selccionar un archivo para poder subir', 'error');
      /*this.archivo = new File(new Array<Blob>(), 'Clear.jpg', {
        type: 'application/jpg',
      });*/
    } else {
      this.uploadService.subirArchivoBancaria(this.archivo, reclamo.idReclamo, this.tipoArch).subscribe((event) => {
        if (event.type === HttpEventType.UploadProgress) {
          this.progreso = Math.round((event.loaded / event.total) * 100);
        } else if (event.type === HttpEventType.Response) {
          const response: any = event.body;
          this.ngModal.dismissAll();
          swal.fire(
            'El archivo se subio correctamente',
            `<b>mensaje</b> : ${response.mensaje}`,
            'success'
          );
          this.archivo = null;
          this.progreso = 0;
          this.getMostrarReclamos(this.tipo);
        }
      });
    }
  }

}
