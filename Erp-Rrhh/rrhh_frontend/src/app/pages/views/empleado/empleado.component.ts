import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Administrativo } from '../../../entities/Administrativo';
import { Departamento } from '../../../entities/departamento';
import { Empleado } from '../../../entities/empleado';
import { Genero } from '../../../entities/genero';
import { Infraestructura } from '../../../entities/infraestructura';
import { Medico } from '../../../entities/Medico';
import { Municipio } from '../../../entities/Municipio';
import { Oficina } from '../../../entities/oficina';
import { Piso } from '../../../entities/piso';
import { Provincia } from '../../../entities/Provincia';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { GeneroService } from '../genero/genero.service';
import { TipodocumentoService } from '../tipodocumento/tipodocumento.service';
import { EmpleadoService } from './empleado.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import { ParametrosReporteEmpleados } from '../../../entities/ParametrosReporteEmpleados';
import { getArchivoTamanioUnidad, getTamanioArchivo, validarArchivoXlsx } from '../experiencia-laboral/CalculosUploadFile';

@Component({
  selector: "app-empleado",
  templateUrl: "./empleado.component.html"
})
export class EmpleadoComponent implements OnInit {
  tituloPanel: string = "EMPLEADOS";
  empleados: Empleado[];
  empleado: Empleado;
  generos: Genero[];
  genero: Genero = new Genero();
  tipoDocumentos: TipoDocumento[];
  administrativos: Administrativo[];
  administrativo: Administrativo;
  medicos: Medico[];
  medico: Medico;

  total: number;
  modalOptions: NgbModalOptions;
  modalOptionsReporte: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrarCampos: Boolean;
  tipoPersonal: string;
  verDescripcionMunicipio: Boolean = true;
  verDatoInfraestructura: Boolean = true;
  verTercerApellido: Boolean = true;

  //progreso: number = 0;
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;

  progreso: number = 0;

  //generos: Object[];
  extension: Object[];
  documentoYaExiste: boolean = false;
  complementoYaExiste: boolean = false;

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number = 0;

  buscar: string;
  estado: string;
  pageSize: number;
  /****************************/
  reporteUrl: string;
  cargando: boolean;
  nombreReporte: string;

  filtroNumeros: RegExp = /^[0-9]/;
  estadoBoton: boolean;
  date = new Date();
  clonado: boolean;
  estadoEmpleados: string = 'T';

  maxDate = new Date(
    this.date.getFullYear() -
    16 +
    "/" +
    (this.date.getMonth() + 1) +
    "/" +
    this.date.getDay()
  );

  private fotoSeleccionada: File;
  private archivoSeleccionada: File | null = null;;


  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  //progreso: number;
  archivos: any[] = [];
  idExperienciaLaboral: number;
  //cargando: boolean;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  //rutaImagenDefault: string;


  constructor(
    private empleadoService: EmpleadoService,
    private ngModal: NgbModal,
    private tipoDocumentoService: TipodocumentoService,
    private generoService: GeneroService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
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
    this.recuperaTipoPersonal();

    this.getAllTipoDocumentos();
    this.getAllGenero();

    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.empleadoService.notificarUpload.subscribe((administrativo) => {
      this.administrativos = this.administrativos.map((administrativoOriginal) => {
        if (administrativo.idpersona === administrativoOriginal.idpersona) {
          administrativoOriginal.foto = administrativo.foto;
        }
        return administrativoOriginal;
      });
    });

    this.empleadoService.notificarUploadMedico.subscribe((medico) => {
      this.medicos = this.medicos.map((medicoOriginal) => {
        if (medico.idpersona === medicoOriginal.idpersona) {
          medicoOriginal.foto = medico.foto;
        }
        return medicoOriginal;
      });
    });

    this.buscar = '';
    this.estadoBoton = true;
    this.getEmpleados(this.tipoPersonal);
    this.nombreReporte = this.tituloPanel;
  }

  recuperaTipoPersonal() {
    if (localStorage.getItem('tp') == 'null' || localStorage.getItem('tp') == undefined) {
      this.tipoPersonal = 'ADMINISTRATIVO';
    } else {
      this.tipoPersonal = localStorage.getItem('tp');
    }
  }

  getAllEmpleados() {
    this.empleadoService.getAllEmpleados().subscribe((response) => {
      this.empleados = response;
      this.total = this.empleados.length;
    });
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response;
    });
  }

  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }

  amAdministrativo(administrativo, amAdmin) {
    this.documentoYaExiste = false;
    if (administrativo !== undefined) {

      this.titulo = "Editar Empleado";

      this.empleadoService.getEmpleado(administrativo.idpersona).subscribe((response) => {
        this.ngModal.open(amAdmin, this.modalOptions);
        this.administrativo = response;
        this.nuevo = false;

        if (administrativo.extension != "") {
          this.mostrarCampos = true;
        } else {
          this.mostrarCampos = false;
        }

        this.verificarCampoTercerApellido();
        this.verDatoInfraestructura = false;

      });

    } else {
      this.titulo = "Nuevo Empleado";
      this.administrativo = new Administrativo();
      this.nuevo = true;
      this.ngModal.open(amAdmin, this.modalOptions);
    }
  }

  amMedico(medico, amMedico) {

    if (medico !== undefined) {

      this.titulo = "Editar Médico";

      this.empleadoService.getEmpleado(medico.idpersona).subscribe((response) => {
        this.ngModal.open(amMedico, this.modalOptions);
        this.medico = response;
        this.nuevo = false;
        this.verDescripcionMunicipio = false;

        if (medico.extension != "") {
          this.mostrarCampos = true;
        } else {
          this.mostrarCampos = false;
        }
        this.verificarCampoTercerApellidoMedico();
      });
    } else {
      this.titulo = "Nuevo Médico";
      this.medico = new Medico();
      this.nuevo = true;
      this.ngModal.open(amMedico, this.modalOptions);
    }
  }

  validarCampos(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      this.mostrarCampos = true;
    } else {
      this.mostrarCampos = false;
      this.administrativo.complemento = "";
      this.administrativo.extension = null;
    }
    this.administrativo.codigo = null;
  }

  validarCamposMedico(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      this.mostrarCampos = true;
    } else {
      this.mostrarCampos = false;
      this.medico.complemento = "";
      this.medico.extension = null;
    }
    this.medico.codigo = null;
  }

  generarCodigoA() {
    this.empleadoService
      .getDocumentoByNroDocumento(this.administrativo.nroDocumento)
      .subscribe((response) => {
        if (response == 1) {
          this.documentoYaExiste = true;
        } else {
          this.documentoYaExiste = false;
        }
      });

    try {
      if (this.administrativo.tipoDocumento.idTipoDocumento == 1) {
        try {
          if (this.filtroNumeros.test(this.administrativo.nroDocumento)) {
            this.administrativo.codigo = parseInt(this.administrativo.nroDocumento);
          }
        } catch (err2) {
          //Ignorar
        }
      } else if (this.administrativo.tipoDocumento.idTipoDocumento > 1) {
        let cadenaCodigo = "";
        this.empleadoService.getByIdTipoDocumento(this.administrativo.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {

            cadenaCodigo += (80000000 + response + 1).toString();
            this.administrativo.codigo = parseInt(cadenaCodigo);
          });
      }
    } catch (err1) {
      console.log(err1);
    }
  }

  generarCodigoAMedico() {
    this.empleadoService
      .getDocumentoByNroDocumento(this.medico.nroDocumento)
      .subscribe((response) => {
        if (response == 1) {
          this.documentoYaExiste = true;
        } else {
          this.documentoYaExiste = false;
        }
      });

    try {
      if (this.medico.tipoDocumento.idTipoDocumento == 1) {
        try {
          if (this.filtroNumeros.test(this.medico.nroDocumento)) {
            this.medico.codigo = parseInt(this.medico.nroDocumento);
          }
        } catch (err2) {
          console.log(err2);
        }
      } else if (this.medico.tipoDocumento.idTipoDocumento > 1) {
        let cadenaCodigo = "";
        this.empleadoService.getByIdTipoDocumento(this.medico.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {

            cadenaCodigo += (80000000 + response + 1).toString();
            this.medico.codigo = parseInt(cadenaCodigo);
          });
      }
    } catch (err1) {
      console.log(err1);
    }
  }

  generarCodigoB() {
    if (this.administrativo.complemento.length > 0) {
      let cadenaCodigo = "";

      this.empleadoService.getDocumentoByNroDocumentoAndComplemento(this.administrativo.nroDocumento, this.administrativo.complemento)
        .subscribe((response) => {
          if (response == 1) {
            this.complementoYaExiste = true;
          } else {
            this.complementoYaExiste = false;
          }
        });


      this.empleadoService.getByIdTipoDocumento(this.administrativo.tipoDocumento.idTipoDocumento)
        .subscribe((response) => {

          cadenaCodigo += (80000000 + response + 1).toString();
          this.administrativo.codigo = parseInt(cadenaCodigo);
        });
    } else {
      this.administrativo.codigo = parseInt(this.administrativo.nroDocumento);
    }
  }

  createAdministrativo(): void {

    if (this.estadoBoton == true) {
      if (
        this.administrativo.extension == null ||
        this.administrativo.extension == undefined
      ) {
        this.administrativo.extension = "";
      }

      this.empleadoService
        .createAdministrativo(this.administrativo)
        .subscribe((response) => {
          this.close();
          this.buscar = "";
          this.getEmpleados(this.tipoPersonal);
          swal
            .fire({
              title: "Nuevo Registro",
              html: `<b>${response.administrativo.nombres} ${response.administrativo.primerApellido} ${response.administrativo.segundoApellido}</b> : ${response.mensaje}`,
              icon: "success",
              confirmButtonColor: "#3085d6",
              confirmButtonText: "Si",
            })
            .then((result) => {
              if (result.value) {
                this.estadoBoton = true;
              }
            });
        });
    }
  }

  createMedico(): void {

    if (this.estadoBoton == true) {
      if (
        this.medico.extension == null ||
        this.medico.extension == undefined
      ) {
        this.medico.extension = "";
      }

      this.empleadoService
        .createMedico(this.medico)
        .subscribe((response) => {
          this.close();
          this.buscar = "";
          this.getEmpleados(this.tipoPersonal);
          swal
            .fire({
              title: "Nuevo Registro",
              html: `<b>${response.medico.nombres} ${response.medico.primerApellido} ${response.medico.segundoApellido}</b> : ${response.mensaje}`,
              icon: "success",
              confirmButtonColor: "#3085d6",
              confirmButtonText: "Si",
            })
            .then((result) => {
              if (result.value) {
                this.estadoBoton = true;
              }
            });
        });
    }
  }

  updateAdministrativo(): void {

    this.empleadoService
      .updateAdministrativo(this.administrativo)
      .subscribe((response) => {
        this.close();
        this.buscar = "";
        this.getEmpleados(this.tipoPersonal);
        swal.fire(
          "Actualizacion",
          `<b>${response.administrativo.nombres}</b> : ${response.mensaje}`,
          "success"
        );
      });
    this.verDatoInfraestructura = true;
  }

  updateMedico(): void {

    this.empleadoService
      .updateMedico(this.medico)
      .subscribe((response) => {
        this.close();
        this.buscar = "";
        this.getEmpleados(this.tipoPersonal);
        swal.fire(
          "Actualizacion",
          `<b>${response.medico.nombres}</b> : ${response.mensaje}`,
          "success"
        );
      });
    this.verDescripcionMunicipio = true;
  }

  modalSubir(administrativo, modalSubir) {
    this.empleadoService.getEmpleado(administrativo.idpersona).subscribe((response) => {
      this.administrativo = response;
      this.ngModal.open(modalSubir, this.modalOptions);
      this.titulo = "Subir Foto";
      this.progreso = 0;
    });

  }

  modalSubirFotoMedico(medico, modalSubir) {
    this.empleadoService.getEmpleado(medico.idpersona).subscribe((response) => {
      this.ngModal.open(modalSubir, this.modalOptions);
      this.medico = response;
      this.titulo = "Subir Foto";
      this.progreso = 0;
    });
  }

  seleccionarFoto(event) {
    this.fotoSeleccionada = event.target.files[0];
    if (this.fotoSeleccionada.type.indexOf("image") < 0) {
      swal.fire(
        "Error Seleccionar Imagen: ",
        "El archivo debe ser del tipo imagen",
        "error"
      );
      this.fotoSeleccionada = null;
    }
  }

  subirFoto() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFoto(this.fotoSeleccionada, this.empleado.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.empleado = response.empleado as Empleado;

            this.empleadoService.notificarUpload.emit(this.empleado);
            swal.fire(
              "La foto se ha subido completamente!",
              response.mensaje,
              "success"
            );
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  subirFotoAdministrativo() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFotoAdministrativo(this.fotoSeleccionada, this.administrativo.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.administrativo = response.administrativo as Administrativo;

            this.empleadoService.notificarUpload.emit(this.administrativo);
            swal.fire(
              "La foto se ha subido completamente!",
              response.mensaje,
              "success"
            );
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  subirFotoMedico() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFotoMedico(this.fotoSeleccionada, this.medico.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.medico = response.medico as Medico;

            this.empleadoService.notificarUploadMedico.emit(this.medico);
            swal.fire(
              "La foto se ha subido completamente!",
              response.mensaje,
              "success"
            );
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  getEmpleados(tipo) {
    localStorage.setItem('tp', tipo);
    if (tipo == 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.getEmpleadoMedicoByDescripcion();
    }
  }

  getEmpleadoAdminstrativoByDescripcion() {

    this.administrativos = [];

    this.empleadoService.getEmpleadoAdministrativoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina, this.estadoEmpleados)
      .subscribe((response) => {
        this.administrativos = response.content;

        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber + 1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  getEmpleadoMedicoByDescripcion() {

    this.medicos = [];

    this.empleadoService.getEmpleadoMedicoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina, this.estadoEmpleados)
      .subscribe((response) => {
        this.medicos = response.content;

        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber + 1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  verificarCampoTercerApellido() {
    if (this.administrativo.genero.idParametrica == 1) {
      this.verTercerApellido = false;
    } else {
      this.verTercerApellido = true;
      this.administrativo.tercerApellido = '';
    }
  }

  verificarCampoTercerApellidoMedico() {
    if (this.medico.genero.idParametrica == 1) {
      this.verTercerApellido = false;
    } else {
      this.verTercerApellido = true;
      this.medico.tercerApellido = '';
    }
  }

  cambioPagina(event) {
    this.pagina = event - 1;

    if (this.tipoPersonal === 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.getEmpleadoMedicoByDescripcion();
    }
  };

  compararTipoDocumento(o1: TipoDocumento, o2: TipoDocumento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoDocumento === o2.idTipoDocumento;
  }

  compararGenero(o1: Genero, o2: Genero): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararInfraestructura(o1: Infraestructura, o2: Infraestructura): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInfraestructura === o2.idInfraestructura;
  }

  compararPiso(o1: Piso, o2: Piso): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPiso === o2.idPiso;
  }

  compararOficina(o1: Oficina, o2: Oficina): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idOficina === o2.idOficina;
  }

  compararDepartamento(o1: Departamento, o2: Departamento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idDepartamento === o2.idDepartamento;
  }

  compararProvincia(o1: Provincia, o2: Provincia): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idProvincia === o2.idProvincia;
  }

  compararMunicipio(o1: Municipio, o2: Municipio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idMunicipio === o2.idMunicipio;
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  getCargarReporte(tipoPersonal, reporteModal, tipo) {
    if (tipo === 'pdf') {
      this.ngModal.open(reporteModal, this.modalOptionsReporte);
      this.deletehijo(tipo, tipoPersonal);
    } else {
      this.getReportePersonal(tipo, tipoPersonal);
    }
  }

  getReportePersonal(tipo, tipoPersonal) {
    this.cargando = true;
    this.empleadoService.getReporteEmpleados(tipo, tipoPersonal, this.estadoEmpleados).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], { type: 'application/' + tipo });
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte(tipo);
    });
  }

  deletehijo(tipo, tipoPersonal) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReportePersonal(tipo, tipoPersonal);
  }

  visualizarReporte(tipo) {
    if (tipo == 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = 'reporteEmpleados' + this.tipoPersonal + '.xlsx';
      reporte.click();
    }
  }

  closeReporte(): void {
    this.ngModal.dismissAll();
  }

  // reporte excel crudo
  getCargarReporteExcel(tipoPersonal: string) {

    const parametrosReporte = new ParametrosReporteEmpleados();
    parametrosReporte.tipoPersonal = tipoPersonal;
    parametrosReporte.formato = 'xlsx';
    this.cargando = true;

    this.empleadoService.getReporteEmpleadosExcel(parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], { type: 'application/xlsx' });
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte('xlsx');
    });

  }

  clonarMedico(medico, clonaMedico) {

    this.titulo = "Clonar Personal Médico a Personal Administrativo";

    this.empleadoService.getEmpleado(medico.idpersona).subscribe((response) => {
      this.ngModal.open(clonaMedico, this.modalOptions);
      this.administrativo = response;

      if (medico.extension != "") {
        this.mostrarCampos = true;
      } else {
        this.mostrarCampos = false;
      }

      this.empleadoService.getCodigoMaximoAdministrativo(this.administrativo.nroDocumento).subscribe((response) => {
        this.administrativo.codigo = response.codigo;
        if (response.codigo !== 0) {
          this.clonado = false;
        } else {
          this.clonado = true;
        }

      });

    });

  }

  registrarClonadoMedico() {
    console.log(this.medico.idpersona);

  }

  clonarAdministrativo(administrativo, clonarAdmin) {

    this.titulo = "Clonar Personal Administrativo a Personal Médico";

    this.empleadoService.getEmpleado(administrativo.idpersona).subscribe((response) => {
      this.ngModal.open(clonarAdmin, this.modalOptions);
      this.medico = response;

      if (administrativo.extension != "") {
        this.mostrarCampos = true;
      } else {
        this.mostrarCampos = false;
      }

      this.empleadoService.getCodigoMaximoMedico(this.medico.nroDocumento).subscribe((response) => {
        this.medico.codigo = response.codigo;
        if (response.codigo !== 0) {
          this.clonado = false;
        } else {
          this.clonado = true;
        }

      });

    });

  }

  registrarClonadoAdministrativo() {
    console.log(this.medico.idpersona);

    if (
      this.medico.extension == null ||
      this.medico.extension == undefined
    ) {
      this.medico.extension = "";
    }

    this.empleadoService
      .createMedico(this.medico)
      .subscribe((response) => {
        this.close();
        this.buscar = "";
        this.getEmpleados(this.tipoPersonal);
        swal
          .fire({
            title: "Nuevo Registro",
            html: `<b>${response.medico.nombres} ${response.medico.primerApellido} ${response.medico.segundoApellido}</b> : ${response.mensaje}`,
            icon: "success",
            confirmButtonColor: "#3085d6",
            confirmButtonText: "Si",
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
            }
          });
      });
  }

  /******** METODOS PARA SUBIR ARCHIVOS *******/

  modalUpload(subirArchivo) {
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
      if (!validarArchivoXlsx(event.target.files[0])) {
        this.smsArchivoNoValido = 'El tipo de archivo no esta permitido';
        // return;
      }
      const { name, size, type } = event.target.files[0];
      const [file] = event.target.files;
      reader.readAsDataURL(file);
      // 
      this.archivoSeleccionada = event.target.files[0];
      
      reader.onload = () => {
        this.archivos.push({
          nombre: name,
          tamanio: getTamanioArchivo(size) + ' ' + getArchivoTamanioUnidad(size),
          tipo: type,
          progreso: 0,
          img: this.smsArchivoNoValido.length > 0 ? '' : reader.result as string,
          file: event.target.files[0],
          error: this.smsArchivoNoValido
        });
      };
    }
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

  subirArchivoImportacion() {
      if (!this.archivoSeleccionada) {
    swal.fire("Error Upload", "Debe Seleccionar un archivo", "error");
  } else {
    this.empleadoService
      .subirArchivoImportacion(this.archivoSeleccionada).subscribe({
        next: (res:any) => {
         /* swal.fire(
            "Subida exitosa",
            res.mensaje,
            "success"
          );*/

          this.empleadoService
             // .importacionDatosDependiente(this.archivoSeleccionada).subscribe({
              .importacionDatosAdministrativos(this.archivoSeleccionada).subscribe({
                next: (res:any) => {
                 swal.fire(
                    "Importación de datos exitosa",
                    res.mensaje,
                    "success"
                  );

                 this.archivoSeleccionada = null;
                },
                error: (err) => {
                    swal.fire("Error!", err.mensaje, "error");
                }
              });
        },
        error: (err) => {
            swal.fire("Error!", err.mensaje, "error");
        }
      });
      
    }
  }

}
