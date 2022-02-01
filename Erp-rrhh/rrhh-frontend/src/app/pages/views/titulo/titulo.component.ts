import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { CentroFormacion } from '../../../entities/centroformacion';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Titulo } from '../../../entities/titulo';
import { CentroformacionService } from '../centroformacion/centroformacion.service';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { TituloService } from './titulo.service';
import swal from 'sweetalert2';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';

@Component({
  selector: 'app-titulo',
  templateUrl: './titulo.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class TituloComponent implements OnInit {

  empleado: Empleado = new Empleado;
  titulo: Titulo;
  titulos: Titulo[];
  filePersonal: FilePersonal;
  centroFormaciones: CentroFormacion[];
  modalOptions: NgbModalOptions;

  tituloPanel: String = "TITULOS";
  ruta: String = '/filepersonal';
  titulomodal: String;
  nuevo: boolean;
  total: number;
  rutaCurso: string = '/curso';
  rutaCas: string = '/cas';
  rutaDocumento: string = '/documento';
  
  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(private activateRoute: ActivatedRoute, private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService, private ngModal: NgbModal,
    private centroFormacionService: CentroformacionService, private tituloService: TituloService,
    private paginadorService: PaginadorService) {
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

    this.getAllCentroFormaciones();
  }

  getBuscarTitulo(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.tituloService
        .getAllTituloByTitulo(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Titulo[]).forEach((titulo) => {});
          })
        )
        .subscribe((response) => {
          this.titulos = response.content as Titulo[];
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

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getBuscarTitulo("idFilePersonal", this.filePersonal.idFilePersonal, "busqueda", 0, false);
        this.getBuscarTitulo("titulo", "*", "busqueda", 0, true);
      });
    });
  }

  amTitulo (titulo, am) {
    this.ngModal.open(am, this.modalOptions);
    if (titulo !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.titulo = titulo;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.titulo = new Titulo();
      this.nuevo = true;
    }
  }

  getAllCentroFormaciones() {
    this.centroFormacionService.getAllCentroFormacion()
    .subscribe((response) => {
      this.centroFormaciones = response;
    });
  }

  create(): void {
    this.titulo.filePersonal = this.filePersonal;
    this.titulo.estado = 'ENTREGADO';
    this.tituloService.createTitulo(this.titulo)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getBuscarTitulo("titulo", "*", "busqueda", 0, true);
      swal.fire('Nuevo Registro', `<b>${response.titulo.titulo}</b> : ${response.mensaje}`, 'success');
    });
  }

  update(): void {
    this.tituloService.updateTitulo(this.titulo)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Actualizacion', `<b>${response.titulo.titulo}</b> : ${response.mensaje}`, 'success');
    });
  }

  verificarTitulo(titulo) {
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
        this.titulo = titulo;
        this.titulo.estado = 'VERIFICADO';
        this.tituloService.updateTitulo(this.titulo)
        .subscribe((response) => {
          this.getBuscarTitulo("titulo", "*", "busqueda", 0, true);
          swal.fire('VERIFICADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  anularTitulo(titulo) {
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
        this.titulo = titulo;
        this.titulo.estado = 'ANULADO';
        this.tituloService.updateTitulo(this.titulo)
        .subscribe((response) => {
          this.getBuscarTitulo("titulo", "*", "busqueda", 0, true);
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  comprarCentroFormacion(o1: CentroFormacion, o2: CentroFormacion): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined ? false : o1.idCentroFormacion === o2.idCentroFormacion;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
