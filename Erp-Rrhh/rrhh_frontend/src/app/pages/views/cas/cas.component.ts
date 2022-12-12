import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Cas } from '../../../entities/cas';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { CasService } from './cas.service';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';

@Component({
  selector: 'app-cas',
  templateUrl: './cas.component.html',
  styleUrls: ['cas.component.css'],
})
export class CasComponent implements OnInit {

  cas: Cas;
  cases: Cas[];
  empleado: Empleado = new Empleado();
  filePersonal: FilePersonal;
  modalOptions: NgbModalOptions;
  condicionLaboral: CondicionLaboral;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;

  ruta: String = '/filepersonal';
  tituloPanel: string = "CAS";
  titulomodal: string;
  nuevo: boolean;
  total: number;
  btnNuevo: boolean;
  rutaCurso: string = '/curso';
  rutaTitulo: string = '/titulo';
  rutaDocumento: string = '/documento';
  rutaExperienciaLaboral:  string = '/experiencialaboral';
  rutaArchivos: string = '/gestorarchivos';
  rutaCas: string = '/cas';
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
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
    private paginadorService: PaginadorService,
    private casService: CasService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
      }
    );
    this.buscar = '';
    this.tipo = 'medico';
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
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: false},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'CAS', ruta: this.rutaCas, activo: true},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: false},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: false},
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
        this.getBuscarCas();
        this.getCasVigente();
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

  amCas (cas, am) {
    this.ngModal.open(am, this.modalOptions);
    if (cas !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.cas = cas;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.cas = new Cas();
      this.nuevo = true;
    }
  }

  create(): void {
    this.cas.filePersonal = this.filePersonal;
    this.cas.estado = true;
    this.casService.createCas(this.cas)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getBuscarCas();
      this.btnNuevo = false;
      swal.fire('Nuevo Registro', `<b>${response.cas.codigo}</b> : ${response.mensaje}`, 'success');
    });
  }

  deleteCas(cas) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Anular Registro de Cas!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Anular!'
    })
    .then((result) => {
      if (result.value) {
        this.cas = cas;
        this.cas.estado = false;
        this.casService.updateCas(this.cas)
        .subscribe((response) => {
          this.getBuscarCas();
          this.btnNuevo=true;
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  getBuscarCas() {
    this.casService
    .getAllCasByCodigo(
      this.pagina,
      this.filePersonal.idFilePersonal,
      this.buscar == '' ? '*' : this.buscar
      )
    .pipe(
      tap((response) => {
        (response.content as Cas[]).forEach((cas) => {});
      })
    )
    .subscribe((response) => {
      this.cases = response.content as Cas[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getCasVigente() {
    this.casService.getCasVigente(this.filePersonal).subscribe((response) => {
      this.cas = response;
      if(this.cas){
        this.btnNuevo = false;
      }else{
        this.btnNuevo = true;
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarCas();
  };

  close(): void {
    this.ngModal.dismissAll();
  }
}
