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
import { environment } from '../../../../environments/environment';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { GestionService } from '../gestion/gestion.service';
import { Gestion } from '../../../entities/gestion';
import { tap } from 'rxjs/operators';
import { VerificacionRequisito } from '../../../entities/VerificacionRequisito';
import { DetalleRequisitoService } from '../detalle-requisito/detalle-requisito.service';
import { DetalleRequisito } from '../../../entities/DetalleRequisito';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';

@Component({
  selector: 'app-documento',
  templateUrl: './documento.component.html',
  styleUrls: ["./documento.component.css"],
})
export class DocumentoComponent implements OnInit {

  empleado: Empleado = new Empleado();
  filePersonal: FilePersonal;
  modalOptions: NgbModalOptions;
  requisitos: Requisito[];
  requisito: Requisito;
  condicionLaboral: CondicionLaboral;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;
  gestiones: Gestion[];
  gestion: Gestion = new Gestion();
  requisitosVerificados: VerificacionRequisito[];
  detallesRequisito: DetalleRequisito[];
  verificacionRequisito: VerificacionRequisito = new VerificacionRequisito();
  requisitosAsignados: VerificacionRequisito[];

  tituloPanel: string = 'REQUISITOS PRESENTADOS';
  tituloModal: string;
  total: number;
  mostrarVentana: boolean;
  totalDocumentos: number;
  nuevo: boolean;
  ruta: String = '/filepersonal';
  rutaCurso: string = '/curso';
  rutaTitulo: string = '/titulo';
  rutaCas: string = '/cas';
  rutaDocumento: string = '/documento';
  rutaExperienciaLaboral:  string = '/experiencialaboral';
  rutaArchivos: string = '/gestorarchivos';
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  titulo: string;
  estadoBoton: boolean;
  tipo: string;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

  opciones: Opciones[];

  constructor(
    private activateRoute: ActivatedRoute,
    private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService,
    private ngModal: NgbModal,
    private documentoService: DocumentoService,
    private gestionService: GestionService,
    private detalleRequisitoService: DetalleRequisitoService
    ) {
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
        this.tipo = params.tipo;
        this.getEmpleado(params.idempleado);
      }
    );

    this.getAllRequisitosActivos();
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
    this.getAllGestion();
    this.estadoBoton = true;
    if (this.tipo === 'administrativo') {
      this.opciones = [
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: false},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: false},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: true},
        {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivos, activo: false}
      ];
    } else {
      this.opciones = [
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: false},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'CAS', ruta: this.rutaCas, activo: false},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: false},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: true},
        {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivos, activo: false}
      ];
    }
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getCondicionLaboral();
      });
    });
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if( this.condicionLaboral !== null ) {
        if( this.condicionLaboral.tipo == 'CONTRATO') {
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

  getDocumentosVerificados() {

    this.documentoService.getRequisitosPresentados(
      this.gestion,
      this.filePersonal,
      this.pagina)
    .pipe(
      tap(response => {
        (response.content as VerificacionRequisito[]).forEach(verificacionRequisito => {});
      })
    ).subscribe(response => {
      this.requisitosVerificados = response.content as VerificacionRequisito[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getAllRequisitosActivos() {
    this.documentoService.getAllRequisitosActivos()
    .subscribe((response) => {
      this.requisitos = response;
      this.total = this.requisitos.length;
    });
  }

  agregarDetalleRequisito(modalVerificacion){
    this.getAllRequisitosActivos();
    this.getAllRequisitosSinAsignar();
    this.getRequisitoPresentado();
    this.ngModal.open(modalVerificacion, this.modalOptions);
    this.titulo = `Requisitos presentado en la gestión: ${this.gestion.gestion}`;
  }

  getAllRequisitosSinAsignar() {
    this.detallesRequisito = [];
    this.verificacionRequisito.detalleRequisito = null;

    this.detalleRequisitoService.getRequisitosDisponibles(this.gestion, this.filePersonal)
    .subscribe((response) => {
      this.detallesRequisito = response;
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.verificacionRequisito.estado = true;
      this.verificacionRequisito.gestion = this.gestion;
      this.verificacionRequisito.filePersonal = this.filePersonal;
      this.documentoService.createVerificacion(this.verificacionRequisito)
      .subscribe((response) => {

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${this.verificacionRequisito.detalleRequisito.requisito.descripcion}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
            this.getDocumentosVerificados();
            this.getRequisitoPresentado();
            this.getAllRequisitosSinAsignar();
          }
        });
      });
    }
  }

  darAlta(verificacionRequisito) {
    swal.fire({
      title: "Estás seguro?",
      text: "¡Daras de alta al requisito!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, dar de alta!",
    }).then((result) => {
      if (result.value) {
        verificacionRequisito.estado = true;
        this.documentoService.updateVerificacion(verificacionRequisito).subscribe((response) => {
          this.getAllRequisitosActivos();
          swal.fire("Activado!", `${response.mensaje}`, "success");
        });
      }
    });
  }

  darBaja(getAllRequisitosActivos) {
    swal.fire({
      title: "Estás seguro?",
      text: "¡Daras de baja al requisito!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, dar de baja!",
    }).then((result) => {
      if (result.value) {
        getAllRequisitosActivos.estado = false;
        this.documentoService.updateVerificacion(getAllRequisitosActivos).subscribe((response) => {
          this.getAllRequisitosActivos();
          swal.fire("Inactivado!", `${response.mensaje}`, "success");
        });
      }
    });
  }

  getRequisitoPresentado() {
    this.documentoService.getRequisitosAsignadoByGestionAndFilePersonal(this.gestion, this.filePersonal)
    .subscribe((response) => {
      this.requisitosAsignados = response;
    });
  }

  getAllGestion() {
    this.gestionService.getAllGestion()
    .subscribe((response) => {
      this.gestiones = response;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getDocumentosVerificados();
  };

  cerrarVentana(): void {
    this.mostrarVentana = false;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
