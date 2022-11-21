import {Component, OnInit} from '@angular/core';
import {TituloService} from '../../titulo/titulo.service';
import {Titulo} from '../../../../entities/titulo';
import {ActivatedRoute, Params} from '@angular/router';
import {CursoService} from '../../curso/curso.service';
import {Curso} from '../../../../entities/curso';
import {ExperienciaLaboralService} from '../experiencia-laboral.service';
import {ExperienciaLaboral} from '../../../../entities/ExperienciaLaboral';
import {environment} from '../../../../../environments/environment';
import {Location} from '@angular/common';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {catchError, delay, finalize} from 'rxjs/operators';
import {throwError} from 'rxjs';
import swal from 'sweetalert2';
import {FilePersonalService} from '../../filepersonal/file-personal.service';
import {LoginService} from '../../login/login.service';
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo, validarTipoArchivoPdf} from '../CalculosUploadFile';
import {HttpEventType} from '@angular/common/http';
import {FilePersonal} from '../../../../entities/filepersonal';

@Component({
  selector: 'app-gestor-archivos',
  templateUrl: './gestor-archivos.component.html',
  styleUrls: ['../../../../app.component.css']
})
export class GestorArchivosComponent implements OnInit {

  grupos = {
    todos: true,
    titulos: false,
    cursos: false,
    experiencialaboral: false
  };

  idEmpleado: number;
  titulos: Titulo[];
  cursos: Curso[];
  experiencias: ExperienciaLaboral[];
  rutaArchivoTitulos: string;
  rutaArchivoCursos: string;
  rutaArchivoExperienciaLaboral: string;
  rutaRetorno: string;
  cargandoReporte: boolean;
  modalOptionsReporte: NgbModalOptions;
  reporteUrl: string;
  idFilePersonal: number;
  tipo: string;
  parametrosReporte =  {
    idFilePersonal: undefined,
    tipo: 'pdf'
  };
  filePersonal: FilePersonal;

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idExperienciaLaboral: number;
  cargando: boolean;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  rutaImagenDefault: string;


  constructor(
    private _activateRoute: ActivatedRoute,
    private _titulosService: TituloService,
    private _cursosService: CursoService,
    private _experienciaLaboralService: ExperienciaLaboralService,
    private _location: Location,
    private ngModal: NgbModal,
    private _filePersonalService: FilePersonalService,
    private _loginService: LoginService,
    private _cursoService: CursoService
  ) {
    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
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
    this.rutaArchivoTitulos = `${environment.host}/api/titulo/uploads/`;
    this.rutaArchivoCursos = `${environment.host}/api/curso/uploads/`;
    this.rutaImagenDefault = `${environment.host}/image/no-image.png`;
    this.rutaArchivoExperienciaLaboral = `${environment.host}/api/experiencia-laboral/uploads/`;
    this._activateRoute.params.subscribe((params: Params) => {
      this.idEmpleado = params.idempleado;
    });
    this._activateRoute.parent.url.subscribe((url) => {
      this.rutaRetorno = url.toString();
    });

    this.filePersonal =  new FilePersonal();
    this.getAllTitulos(this.idEmpleado);
    this.getAllCursos(this.idEmpleado);
    this.getAllExperienciaLaboral(this.idEmpleado);
    this.obtenerFilePersonal();
    this.cargandoReporte = false;
    this.tipo = 'cursos';
  }

  obtenerFilePersonal() {
    this._filePersonalService.getFilePersonalByIdPersona(this.idEmpleado).subscribe((data) => {
      this.idFilePersonal = data.idFilePersonal;
      this.filePersonal = data;
      console.log('idFile:', data);
    });
  }

  getAllTitulos(idEmpleado: number) {
    this._titulosService.obtenerTitulosDelFilepersonal(idEmpleado).subscribe((data: Titulo[]) => {
      this.titulos = data;
    });
  }

  getAllCursos(idEmpleado: number) {
    this._cursosService.obtenerCursosDelFilepersonal(idEmpleado).subscribe((data: Curso[]) => {
      this.cursos = data;
    });
  }

  getAllExperienciaLaboral(idEmpleado: number) {
    this._experienciaLaboralService.obtenerExperienciasDelFilepersonal(idEmpleado).subscribe((data: ExperienciaLaboral[]) => {
      this.experiencias = data;
    });
  }

  mostrar(nombreGrupo) {
    this.grupos.todos = (nombreGrupo === 'todos') ? true : false;
    this.grupos.titulos = (nombreGrupo === 'titulos') ? true : false;
    this.grupos.cursos = (nombreGrupo === 'cursos') ? true : false;
    this.grupos.experiencialaboral = (nombreGrupo === 'experiencialaboral') ? true : false;

    switch (nombreGrupo) {
      case 'cursos': this.tipo = 'cursos';
        break;
      case 'titulos': this.tipo = 'titulos';
        break;
      case 'experiencialaboral': this.tipo = 'experiencialaboral';
        break;
    }

  }

  openModalReporte(reporteRespaldo) {
    this.cargandoReporte = true;
    this.ngModal.open(reporteRespaldo, this.modalOptionsReporte);
    switch (this.tipo) {
      case 'cursos': this.getCargarReporteCursos();
        break;
      case 'titulos': this.getCargarReporteTitulos();
        break;
      case 'experiencialaboral': this.getCargarReporteExperiencias();
        break;
    }
  }

  getCargarReporteExperiencias() {
    this.parametrosReporte.idFilePersonal = this.idFilePersonal;
    this._experienciaLaboralService.getReporteRespaldos(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  getCargarReporteCursos() {
    this.parametrosReporte.idFilePersonal = this.idFilePersonal;
    this._cursosService.getReporteRespaldos(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  getCargarReporteTitulos() {
    this.parametrosReporte.idFilePersonal = this.idFilePersonal;
    this._titulosService.getReporteRespaldos(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }

  volverAtras () {
    this._location.back();
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  /******** METODOS PARA SUBIR ARCHIVOS *******/

  modalUpload (subirArchivo) {
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.archivos = [];
    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
  }

  seleccionarArchivo(event) {
    this.smsArchivoNoValido = '';
    const reader = new FileReader();
    if (event.target.files && event.target.files.length) {
      if (!validarTipoArchivoPdf(event.target.files[0])) {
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
    this._filePersonalService.subirRespaldoPdf(this.archivos[0].archivo, this.idFilePersonal).pipe(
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
          this.obtenerFilePersonal();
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
}
