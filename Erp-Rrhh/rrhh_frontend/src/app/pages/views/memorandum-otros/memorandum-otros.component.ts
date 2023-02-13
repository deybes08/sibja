import { Component, OnInit } from '@angular/core';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';
import {ActivatedRoute, Params} from '@angular/router';
import {EmpleadoService} from '../empleado/empleado.service';
import {Empleado} from '../../../entities/empleado';
import {FilePersonal} from '../../../entities/filepersonal';
import {CondicionLaboral} from '../../../entities/condicionlaboral';
import {TipoMemorandum} from '../../../entities/tipomemorandum';
import {Memorandum} from '../../../entities/memorandum';
import {CondicionlaboralService} from '../condicionlaboral/condicionlaboral.service';
import {OrganigramaDetalle} from '../../../entities/organigramadetalle';
import {MemorandumService} from '../memorandum/memorandum.service';
import {delay, finalize, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {TipomemorandumService} from '../tipomemorandum/tipomemorandum.service';
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo} from '../experiencia-laboral/CalculosUploadFile';
import {HttpEventType} from '@angular/common/http';

@Component({
  selector: 'app-memorandum-otros',
  templateUrl: './memorandum-otros.component.html',
  styleUrls: ['./memorandum-otros.component.css']
})
export class MemorandumOtrosComponent implements OnInit {

  rutaMemorandum: string;
  rutaMemorandumOtros: string;
  rutaArchivosMemorandum: string;
  opciones: Opciones[];
  tipo: string;
  empleado: Empleado = new Empleado();
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;
  filePersonal: FilePersonal;
  condicionLaboral: CondicionLaboral;
  tipoMemorandums: TipoMemorandum[];
  tipoMemorandum: TipoMemorandum;
  memorandums: Memorandum[];
  memorandum: Memorandum;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  total: number;
  titulo: string;
  modalOptions: NgbModalOptions;

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;

  buscar: string;
  estado: string;
  pageSize: number;
  /*****************************/

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idMemorandum: number;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  cargando: boolean;
  constructor(
    private activeRoute: ActivatedRoute,
    private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService,
    private memorandumService: MemorandumService,
    private tipoMemorandumService: TipomemorandumService,
    private ngModal: NgbModal,
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
    this.modalUploadOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.total = 0;
    this.buscar = '';
    this.pagina = 0;
    this.activeRoute.params.subscribe((params: Params) => {
        this.tipo = params.tipo;
        this.getEmpleado(params.idempleado);
      }
    );

    this.rutaMemorandum = '/memorandum';
    this.rutaMemorandumOtros = '/memorandumotros';
    this.rutaArchivosMemorandum = '/gestorarchivosmemorandum';
    this.cargarOpciones();
    this.getAllTipoMemorandumsGrupoFalse();
  }

  getAllTipoMemorandumsGrupoFalse() {
    this.tipoMemorandumService.getTipoMemorandumGrupoFalse(this.tipo)
    .subscribe((response) => {
      this.tipoMemorandums = response;
      console.log('TipoOtros:', this.tipo);
      console.log('Memorandums:', this.tipoMemorandums);
    });
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;

      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        //this.getAllTipoMemorandumsAdministrativo();
        this.getCondicionLaboral();
        this.getMemorandums();
      });
    });
  }

  getAllTipoMemorandumsAdministrativo() {
    this.tipoMemorandumService.getAllTipoMemorandumAdministrativo()
      .subscribe((response) => {
        this.tipoMemorandums = response;
      });
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if (this.condicionLaboral !== null) {
        if (this.condicionLaboral.tipo === 'CONTRATO') {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
            .subscribe((response) => {
              this.contratoInformacion = response;
              this.verContrato = true;
              this.verItem = false;
              this.verInactivo = false;
            });
        } else {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
            .subscribe((response) => {
              this.plantaInformacion = response;

              this.condicionLaboralService.getDetalleOrganigramaById(this.plantaInformacion.organigramaDetalle.idorganigramadetalle)
                .subscribe((resp) => {
                  this.itemInformacion = resp;
                  this.verContrato = false;
                  this.verItem = true;
                  this.verInactivo = false;
                });
            });
        }
      } else {
        this.verContrato = false;
        this.verItem = false;
        this.verInactivo = true;
      }
    });
  }

  getMemorandums() {
    this.memorandumService.findByMemorandumsByFilePersonal(
      this.pagina,
      this.filePersonal.idFilePersonal,
      this.buscar === '' ? '*' : this.buscar,
    )
      .pipe(
        tap(response => {
          (response.content as Memorandum[]).forEach(memorandum => {
          });
        })
      ).subscribe(response => {
      this.memorandums = response.content as Memorandum[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber + 1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amMemorandum(memorandum, am) {
    if ( this.condicionLaboral !== null ) {
      this.memorandum = memorandum;
      this.ngModal.open(am, this.modalOptions);
      this.titulo = `Nuevo Memorandum`;
      this.memorandum = new Memorandum();
    } else {
      swal.fire('Alerta', `<b>No puede realizar un registro, por que no tiene un Item o contrato VIGENTE</b>`, 'warning');
    }
  }
  getTipoListaMemorandums() {
    this.getMemorandums();
  }
  cargarOpciones() {
    // if (this.tipo === 'administrativo') {
    //   this.opciones = [
    //     {nombre: 'OTROS MEMORANDUMS', ruta: this.rutaMemorandum, activo: true},
    //     {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivosMemorandum, activo: false}
    //   ];
    // } else {
    //   this.opciones = [
    //     {nombre: 'MEMORANDUMS ASIGNACION', ruta: this.rutaMemorandum, activo: false},
    //     {nombre: 'OTROS MEMORANDUMS', ruta: this.rutaMemorandumOtros, activo: true},
    //     {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivosMemorandum, activo: false}
    //   ];
    // }

    this.opciones = [
      {nombre: 'MEMORANDUMS ASIGNACION', ruta: this.rutaMemorandum, activo: false},
      {nombre: 'OTROS MEMORANDUMS', ruta: this.rutaMemorandumOtros, activo: true},
      {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivosMemorandum, activo: false}
    ];
  }

  create(memorandum: Memorandum): void {
    this.memorandum.tipoMemorandum = memorandum.tipoMemorandum;
    this.memorandum.condicionLaboral = this.condicionLaboral;
    this.memorandum.empleado = this.empleado;

    this.memorandumService.createMemorandumLlamadaFelicitacion(this.memorandum)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        this.getMemorandums();
        swal.fire('Nuevo Registro', `<b>${response.memorandum.nroMemorandum}</b> : ${response.mensaje}`, 'success');
      });
  }
  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getMemorandums();
  }

  compararTipoMemorandum(o1: TipoMemorandum, o2: TipoMemorandum): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoMemorandum === o2.idTipoMemorandum;
  }

  /****** METODOS PARA CARGA DE ARCHIVOS ******/
  modalUpload (memorandumDesignacion: any, subirArchivo) {
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.idMemorandum =  memorandumDesignacion.idMemorandum;
    this.archivos = [];
    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
  }

  seleccionarArchivo(event) {
    this.smsArchivoNoValido = '';
    const reader = new FileReader();
    if (event.target.files && event.target.files.length) {
      if (!validarTipoArchivo(event.target.files[0])) {
        this.smsArchivoNoValido = 'El tipo de archivo no esta permitido';
        // return;
      }
      const { name, size, type } = event.target.files[0];
      const [file] = event.target.files;
      reader.readAsDataURL(file);
      reader.onload = () => {
        this.archivos.push({
          nombre: name,
          tamanio: getTamanioArchivo(size) + ' ' + getArchivoTamanioUnidad(size),
          tipo: type,
          progreso: 0,
          img: this.smsArchivoNoValido.length > 0 ? '' :  reader.result as string,
          archivo: event.target.files[0],
          error: this.smsArchivoNoValido
        });
      };
    }
  }

  iniciarCarga() {
    this.cargando = true;
    this.estaDesabilitado = true;
    this.memorandumService.subirRespaldo(this.archivos[0].archivo, this.idMemorandum).pipe(
      delay(2000),
      finalize(() => {
        // Do some work after complete...
        this.cargando = false;
        // this.archivos = [];
        // this.idExperienciaLaboral = null;
        // this.progreso = 0;
        // this.getBuscarExperienciaLaboral();
      })
    )
      .subscribe((event) => {
        if (event.type === HttpEventType.UploadProgress) {
          this.progreso = Math.round((event.loaded / event.total) * 100);
        } else if (event.type === HttpEventType.Response) {
          const response: any = event.body;
          // this.ngModal.dismissAll();
          swal.fire(
            'El archivo se subio correctamente',
            `<b>mensaje</b> : ${response.mensaje}`,
            'success'
          ).then(() => this.ngModal.dismissAll());
        }
      });
  }

  cancelarCarga(index: number) {
    this.archivos.splice(index, 1);
    this.progreso = 0;
    this.smsArchivoNoValido = '';
  }

  cancelarTodasLasCargas() {
    this.archivos.splice(0, this.archivos.length);
    this.smsArchivoNoValido = '';
  }
  /**** FIN METODOS PARA CARGA DE ARCHIVOS ****/
}
