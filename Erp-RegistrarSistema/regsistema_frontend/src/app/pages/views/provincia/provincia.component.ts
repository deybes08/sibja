import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Departamento } from '../../../entities/deparatmento';
import { Provincia } from '../../../entities/provincia';
import { DepartamentoService } from '../departamento/departamento.service';
import { ProvinciaService } from './provincia.service';
import swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { tap } from 'rxjs/operators';

@Component({
  selector: 'app-provincia',
  templateUrl: './provincia.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class ProvinciaComponent implements OnInit {

  tituloPanel: string = 'PROVINCIAS POR DEPARTAMENTO';
  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  estadoBoton: boolean;

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService, 
    private ngModal:NgbModal,
    private paginadorService: PaginadorService) {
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

  getBuscarProvincia(clave, valor, disparador, pagina, ejecutarBusqueda) {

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
      this.provinciaService.getByDescripcionAndDepartamento(pagina, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Provincia[]).forEach(provincia => {});
        })
      ).subscribe(response => {
        this.provincias = response.content as Provincia[];
        this.total = response.totalPages;
        
        this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
        this.paginas = new Array();
        this.paginas = this.paginadorService.ordenarPaginador(pagina, this.total);
      });
    }
  }
  
  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
      this.departamento = this.departamentos[0];
      this.getBuscarProvincia("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
      this.total = this.departamentos.length;
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.provincia.estado = true;
      this.provincia.departamento = this.departamento;
      this.provinciaService.createProvincia(this.provincia)
      .subscribe((response) => {
        this.close();
        this.getBuscarProvincia("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.provincia.descripcion}</b> : ${response.mensaje}`,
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
    this.provinciaService.updateProvincia(this.provincia)
    .subscribe((response) => {
      this.close();
      this.getBuscarProvincia("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
      swal.fire('Actualizacion', `<b>${response.provincia.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(provincia) {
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
        this.provinciaService.deleteProvincia(provincia.idProvincia)
        .subscribe((response) => {
          this.getBuscarProvincia("idDepartamento", this.departamento.idDepartamento, "busqueda", 0, true);
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  amProvincia(provincia, departamento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (provincia !== undefined) {      
      this.titulo = `Edicion de Registro - ${departamento.descripcion}`;
      this.provincia = provincia;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro - ${departamento.descripcion}`;
      this.provincia = new Provincia();
      this.nuevo = true;
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
