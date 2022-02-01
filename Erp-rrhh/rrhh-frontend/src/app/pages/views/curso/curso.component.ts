import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Curso } from '../../../entities/curso';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Institucion } from '../../../entities/institucion';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { InstitucionService } from '../institucion/institucion.service';
import { CursoService } from './curso.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-curso',
  templateUrl: './curso.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class CursoComponent implements OnInit {

  curso: Curso;
  cursos: Curso[];
  empleado: Empleado = new Empleado();
  filePersonal: FilePersonal;
  instituciones: Institucion[];
  modalOptions: NgbModalOptions;

  ruta: String = '/filepersonal';
  tituloPanel: string = "CURSOS";
  titulomodal: string;
  nuevo: boolean;
  total: number;
  rutaCas: string = '/cas';
  rutaTitulo: string = '/titulo';
  rutaDocumento: string = '/documento';

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(private activateRoute: ActivatedRoute, private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService, private ngModal: NgbModal,
    private paginadorService: PaginadorService, private institucionService: InstitucionService,
    private cursoService: CursoService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };
    }

  ngOnInit() {
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
      }
    );

    this.getAllInstituciones();
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getBuscarCurso("idFilePersonal", this.filePersonal.idFilePersonal, "busqueda", 0, false);
        this.getBuscarCurso("tematica", "*", "busqueda", 0, true);
      });
    });
  }

  amCurso (curso, am) {
    this.ngModal.open(am, this.modalOptions);
    if (curso !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.curso = curso;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.curso = new Curso();
      this.nuevo = true;
    }
  }

  getAllInstituciones() {
    this.institucionService.getAllInstitucion()
    .subscribe((response) => {
      this.instituciones = response;
    });
  }

  create(): void {
    this.curso.filePersonal = this.filePersonal;
    this.curso.estado = 'ENTREGADO';
    this.cursoService.createCurso(this.curso)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getBuscarCurso("tematica", "*", "busqueda", 0, true);
      swal.fire('Nuevo Registro', `<b>${response.curso.tematica}</b> : ${response.mensaje}`, 'success');
    });
  }

  getBuscarCurso(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if (disparador == "paginador") {
      if (
        this.buscar == null ||
        this.buscar === "" ||
        this.buscar === undefined
      ) {
        valor = "*";
      } else {
        valor = this.buscar;
      }
    } else {
      if (valor == null || valor === "" || valor === undefined) {
        valor = "*";
      }
    }

    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }

    if (ejecutarBusqueda == true) {
      this.cursoService
        .getAllCursoByCurso(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Curso[]).forEach((curso) => {});
          })
        )
        .subscribe((response) => {
          this.cursos = response.content as Curso[];
          this.total = response.numberOfElements;

          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(
            pagina,
            response.totalPages
          );
          this.paginas.reverse(); // Correccion para problema con Nginx
        });
    }
  }

  verificarCurso(curso) {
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
        this.curso = curso;
        this.curso.estado = 'VERIFICADO';
        this.cursoService.updateCurso(this.curso)
        .subscribe((response) => {
          this.getBuscarCurso("tematica", "*", "busqueda", 0, true);
          swal.fire('VERIFICADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  anularCurso(curso) {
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
        this.curso = curso;
        this.curso.estado = 'ANULADO';
        this.cursoService.updateCurso(this.curso)
        .subscribe((response) => {
          this.getBuscarCurso("tematica", "*", "busqueda", 0, true);
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  compararInstitucion(o1: Institucion, o2: Institucion): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined ? false : o1.idInstitucion === o2.idInstitucion;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
