import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Departamento } from '../../../entities/deparatmento';
import { RedSalud } from '../../../entities/red-salud';
import { DepartamentoService } from '../departamento/departamento.service';
import { RedSaludService } from './red-salud.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-red-salud',
  templateUrl: './red-salud.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"]
})
export class RedSaludComponent implements OnInit {

  tituloPanel: string = "REDES DE SALUD";
  total: number;

  departamentos: Departamento[];
  departamento: Departamento;
  redesSalud: RedSalud[];
  redSalud: RedSalud;
  titulo: string;
  nuevo: boolean;
  estadoBoton: boolean;

  modalOptions: NgbModalOptions;

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(private departamentoService: DepartamentoService,
    private ngModal:NgbModal,
    private paginadorService: PaginadorService,
    private redSaludService: RedSaludService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };
    }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getBuscarRedSalud(clave, valor, disparador, pagina, ejecutarBusqueda) {

    /*******************************************/
    if(disparador == "paginador"){
      if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
        valor = '*';
      }else{
        valor = this.buscar;
      }
    }else{
      if (valor == null || valor === '' || valor === undefined) {
        valor = '*';
      }
    }

    if(disparador != "disparador"){
      this.parametrosBusqueda[clave] = valor;
    }
    /*******************************************/
    if(ejecutarBusqueda == true){
      //console.log(Object.keys(this.parametrosBusqueda).length);
      this.redSaludService.getByDescripcionAndDepartamento(pagina, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as RedSalud[]).forEach(redSalud => {});
        })
      ).subscribe(response => {
        this.redesSalud = response.content as RedSalud[];
        this.total = response.totalPages;
        
        this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
        this.paginas = new Array();
        this.paginas = this.paginadorService.ordenarPaginador(pagina, this.total);
      });
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.redSalud.estado = true;
      this.redSalud.departamento = this.departamento;
      this.redSaludService.createRedSalud(this.redSalud)
      .subscribe((response) => {
        this.close();
        this.getBuscarRedSalud("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.redSalud.nombreRedSalud}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });
      });
    }
  }

  update(): void {
    this.redSaludService.updateRedSalud(this.redSalud)
    .subscribe((response) => {
      this.close();
      this.getBuscarRedSalud("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
      swal.fire('Actualizacion', `<b>${response.redSalud.nombreRedSalud}</b> : ${response.mensaje}`, 'success');
    });
  }

  darBaja(redSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de baja a la red de salud ${redSalud.nombreRedSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        redSalud.estado = false;
        this.redSaludService.updateRedSalud(redSalud)
        .subscribe((response) => {
          this.getBuscarRedSalud("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
          swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  darAlta(redSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de alta a la red de salud ${redSalud.nombreRedSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        redSalud.estado = true;
        this.redSaludService.updateRedSalud(redSalud)
        .subscribe((response) => {
          this.getBuscarRedSalud("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
          swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  delete(redSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
    .then((result) => {
      if (result.value) {
        this.redSaludService.deleteRedSalud(redSalud.idRedSalud)
        .subscribe((response) => {
          this.getBuscarRedSalud("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  amRedSalud(redSalud, departamento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (redSalud !== undefined) {      
      this.titulo = `Edicion de Registro - ${departamento.descripcion}`;
      this.redSalud = redSalud;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro - ${departamento.descripcion}`;
      this.redSalud = new RedSalud();
      this.nuevo = true;
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
