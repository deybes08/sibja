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

@Component({
  selector: 'app-cas',
  templateUrl: './cas.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class CasComponent implements OnInit {

  cas: Cas;
  cases: Cas[];
  empleado: Empleado = new Empleado();
  filePersonal: FilePersonal;
  modalOptions: NgbModalOptions;

  ruta: String = '/filepersonal';
  tituloPanel: string = "CAS";
  titulomodal: string;
  nuevo: boolean;
  total: number;
  btnNuevo: boolean;
  rutaCurso: string = '/curso';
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
    private paginadorService: PaginadorService, private casService: CasService) { 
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
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getBuscarCas("idFilePersonal", this.filePersonal.idFilePersonal, "busqueda", 0, false);
        this.getBuscarCas("codigo", "*", "busqueda", 0, true);
        this.getCasVigente();
      });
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
      this.getBuscarCas("codigo", "*", "busqueda", 0, true);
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
          this.getBuscarCas("codigo", "*", "busqueda", 0, true);
          this.btnNuevo=true;
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  getBuscarCas(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.casService
        .getAllCasByCodigo(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Cas[]).forEach((cas) => {});
          })
        )
        .subscribe((response) => {
          this.cases = response.content as Cas[];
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

  close(): void {
    this.ngModal.dismissAll();
  }
}
