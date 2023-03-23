import { Component, OnInit } from "@angular/core";
import { ActivatedRoute, Params } from "@angular/router";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { CentroFormacion } from "../../../entities/centroformacion";
import { Empleado } from "../../../entities/empleado";
import { FilePersonal } from "../../../entities/filepersonal";
import { Titulo } from "../../../entities/titulo";
import { CondicionlaboralService } from "../condicionlaboral/condicionlaboral.service";
import { EmpleadoService } from "../empleado/empleado.service";
import { TituloService } from "./titulo.service";
import swal from "sweetalert2";
import {delay, finalize, tap} from 'rxjs/operators';
import { environment } from "../../../../environments/environment";
import { CondicionLaboral } from "../../../entities/condicionlaboral";
import { OrganigramaDetalle } from "../../../entities/organigramadetalle";
import { InstitucionService } from "../institucion/institucion.service";
import { Institucion } from "../../../entities/institucion";
import { ModalidadService } from "../modalidad/modalidad.service";
import { Modalidad } from "../../../entities/Modalidad";
import { PaisService } from "../pais/pais.service";
import { Pais } from "../../../entities/Pais";
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo} from '../experiencia-laboral/CalculosUploadFile';
import {HttpEventType} from '@angular/common/http';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';

@Component({
  selector: "app-titulo",
  templateUrl: "./titulo.component.html",
  styleUrls: ["titulo.component.css"],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class TituloComponent implements OnInit {
  empleado: Empleado = new Empleado();
  titulo: Titulo;
  titulos: Titulo[];
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;
  filePersonal: FilePersonal;
  centroFormaciones: CentroFormacion[];
  modalOptions: NgbModalOptions;
  condicionLaboral: CondicionLaboral;
  instituciones: Institucion[];
  modalidades: Modalidad[];
  paises: Pais[];

  tituloPanel: String = "TITULOS";
  ruta: String = "/filepersonal";
  titulomodal: String;
  nuevo: boolean;
  total: number;
  rutaCurso: string = '/curso';
  rutaTitulo: string = '/titulo';
  rutaCas: string = '/cas';
  rutaDocumento: string = '/documento';
  rutaExperienciaLaboral: string = '/experiencialaboral';
  rutaArchivos: string = '/gestorarchivos';
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  tipo: string;

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number = 0;

  buscar: string;
  estado: string;
  pageSize: number;
  /*****************************/

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idTitulo: number;
  cargando: boolean;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  opciones: Opciones[];

  constructor(
    private activateRoute: ActivatedRoute,
    private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService,
    private ngModal: NgbModal,
    private tituloService: TituloService,
    private institucionService: InstitucionService,
    private modalidadService: ModalidadService,
    private paisService: PaisService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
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
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.tipo = params.tipo;
      }
    );

    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.activateRoute.params.subscribe((params: Params) => {
      this.getEmpleado(params.idempleado);
    });

    this.buscar = "";
    this.getInstitucionesCentroFormacion();
    this.getModalidadActivos();
    this.getAllPaisesHabilitados();

    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
    if (this.tipo === 'administrativo') {
      this.opciones = [
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: true},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: false},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: false},
        {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivos, activo: false}
      ];
    } else {
      this.opciones = [
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: true},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'CAS', ruta: this.rutaCas, activo: false},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: false},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: false},
        {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivos, activo: false}
      ];
    }
  }

  getBuscarTitulo() {
    this.tituloService
      .getAllTituloByTitulo(
        this.pagina,
        this.filePersonal.idFilePersonal,
        this.buscar == "" ? "*" : this.buscar
      )
      .pipe(
        tap((response) => {
          (response.content as Titulo[]).forEach((titulo) => {});
        })
      )
      .subscribe((response) => {
        this.titulos = response.content as Titulo[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber + 1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService
        .getFilePersonal(this.empleado)
        .subscribe((filepersonal) => {
          this.filePersonal = filepersonal;
          this.getCondicionLaboral();
          this.getBuscarTitulo();
        });
    });
  }

  getCondicionLaboral() {
    this.condicionLaboralService
      .getCondicionLaboral(this.filePersonal)
      .subscribe((condicionlaboral) => {
        this.condicionLaboral = condicionlaboral;

        if (this.condicionLaboral !== null) {
          if (this.condicionLaboral.tipo == "CONTRATO") {
            this.condicionLaboralService
              .getCondicionLaboralVigente(this.condicionLaboral)
              .subscribe((response) => {
                this.contratoInformacion = response;
                this.verContrato = true;
                this.verItem = false;
                this.verInactivo = false;
              });
          } else {
            this.condicionLaboralService
              .getCondicionLaboralVigente(this.condicionLaboral)
              .subscribe((response) => {
                this.plantaInformacion = response;

                this.condicionLaboralService
                  .getDetalleOrganigramaById(
                    this.plantaInformacion.organigramaDetalle
                      .idorganigramadetalle
                  )
                  .subscribe((response) => {
                    this.itemInformacion = response;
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

  amTitulo(titulo, am) {
    this.ngModal.open(am, this.modalOptions);
    if (titulo !== undefined) {
      this.titulomodal = "Editar Título";
      this.titulo = titulo;
      this.nuevo = false;
    } else {
      this.titulomodal = "Nuevo Título";
      this.titulo = new Titulo();
      this.nuevo = true;
    }
  }

  create(): void {
    this.titulo.filePersonal = this.filePersonal;
    this.titulo.estado = "ENTREGADO";
    this.tituloService.createTitulo(this.titulo).subscribe((response) => {
      this.ngModal.dismissAll();
      this.getBuscarTitulo();
      swal.fire(
        "Nuevo Registro",
        `<b>${response.titulo.titulo}</b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  update(): void {
    this.tituloService.updateTitulo(this.titulo).subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire(
        "Actualizacion",
        `<b>${response.titulo.titulo}</b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  verificarTitulo(titulo) {
    swal
      .fire({
        title: "Estás seguro?",
        text: "¡No podra revertir este proceso!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Si, Verificar!",
      })
      .then((result) => {
        if (result.value) {
          this.titulo = titulo;
          this.titulo.estado = "VERIFICADO";
          this.tituloService.updateTitulo(this.titulo).subscribe((response) => {
            this.getBuscarTitulo();
            swal.fire("VERIFICADO!", `${response.mensaje}`, "success");
          });
        }
      });
  }

  anularTitulo(titulo) {
    swal
      .fire({
        title: "Estás seguro?",
        text: "¡Anular Registro de Documento!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Si, Anular!",
      })
      .then((result) => {
        if (result.value) {
          this.titulo = titulo;
          this.titulo.estado = "ANULADO";
          this.tituloService.updateTitulo(this.titulo).subscribe((response) => {
            this.getBuscarTitulo();
            swal.fire("ANULADO!", `${response.mensaje}`, "success");
          });
        }
      });
  }

  getInstitucionesCentroFormacion() {
    this.institucionService
      .getAllInstitucionCentroFormacion()
      .subscribe((response) => {
        this.instituciones = response;
      });
  }

  getModalidadActivos() {
    this.modalidadService.getModalidadesActivos().subscribe((response) => {
      this.modalidades = response;
    });
  }

  getAllPaisesHabilitados() {
    this.paisService.getAllPaisHabilitados()
    .subscribe((response) => {
      this.paises = response;
    });
  }

  comprarInstitucion(o1: Institucion, o2: Institucion): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInstitucion === o2.idInstitucion;
  }

  comprarModalidad(o1: Modalidad, o2: Modalidad): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararPais(o1: Pais, o2: Pais): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPais === o2.idPais;
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getBuscarTitulo();
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  /// METDOS PARA SUBIR RESPALDO ////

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
    this.tituloService.subirRespaldo(this.archivos[0].archivo, this.idTitulo).pipe(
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

  cancelarTodasLasCargar() {
    this.archivos.splice(0, this.archivos.length);
    this.smsArchivoNoValido = '';
  }

  modalUpload (titulo: Titulo, subirArchivo) {
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.idTitulo =  titulo.idTitulo;
    this.archivos = [];
    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
  }
}
