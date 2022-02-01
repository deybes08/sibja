import { Component, OnInit } from '@angular/core';
import { NgModel } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Categoria } from '../../../entities/categoria';
import { CategoriaService } from './categoria.service';

@Component({
  selector: 'app-categoria',
  templateUrl: './categoria.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class CategoriaComponent implements OnInit {
  categorias:     Categoria[];
  categoria:      Categoria = new Categoria;
  total:          number;
  modalOptions:   NgbModalOptions;
  titulo:         String;
  nuevo:          Boolean;
  tituloPanel:    String = "CATEGORIAS";
  estadoBoton:    Boolean;

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(
    private categoriaService: CategoriaService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private activateRoute: ActivatedRoute
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false
    };
   }

  ngOnInit() {
    this.getBuscarCategoria("descripcion", "*", "busqueda", 0, true); //Parametros para paginador
    this.estadoBoton = true;
  }

  getBuscarCategoria(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.categoriaService
        .getAllCategoriaPage(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Categoria[]).forEach((categoria) => {});
          })
        )
        .subscribe((response) => {
          this.categorias = response.content as Categoria[];
          this.total = this.categorias.length;
          this.botonActivoPaginador = pagina + 1;
          this.paginas = this.paginadorService.ordenarPaginador(pagina,response.totalPages);
          this.paginas.reverse();
        });
    }
  }

  amCategoria(dcategoria, amcategoria) {
    this.ngModal.open(amcategoria, this.modalOptions);
    if (dcategoria !== undefined) {
      this.titulo = "Edicion de Categoria";
      this.categoria = dcategoria;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Categoria";
      this.categoria = new Categoria();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false;      
      this.categoriaService.createCategoria(this.categoria).subscribe((response) => {
        this.close();
        this.getBuscarCategoria("descripcion", "*", "busqueda", 0, true);
        Swal.fire({
          title: "Nuevo Registro",
          html: `<b>${response.Categorias.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
          icon: "success",
          confirmButtonColor: "#3085d6",
          confirmButtonText: "Si",
        }).then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });
      });
    }
  }

  update(): void {
    this.categoriaService.updateCategoria(this.categoria).subscribe((response) => {
      this.close();
      this.getBuscarCategoria("descripcion", "*", "busqueda", 0, true);
      Swal.fire(
        `Actualizacion`,
        `<b>${response.Categorias.descripcion}</b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  delete(categoria) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, elimínalo!",
    }).then((result) => {
      if (result.value) {
        categoria.estadoRegistro = false;
        this.categoriaService
          .updateCategoria(categoria)
          .subscribe((response) => {
            this.getBuscarCategoria("", "*", "busqueda", 0, true);
            Swal.fire("Eliminado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  aprobarCategoria(categoria) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Aprobar Categoria!",
    }).then((result) => {
      if (result.value) {
        this.categoria = categoria;
        this.categoria.estado = "APROBADO";
        console.log(this.categoria);
        this.categoriaService
          .updateCategoria(this.categoria)
          .subscribe((response) => {
            this.getBuscarCategoria("", "*", "busqueda", 0, true);
            Swal.fire("Aprobado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  anularCategoria(categoria) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Anular Categoria!",
    }).then((result) => {
      if (result.value) {
        this.categoria = categoria;
        this.categoria.estado = "ANULADO";
        this.categoriaService
          .updateCategoria(this.categoria)
          .subscribe((response) => {
            this.getBuscarCategoria("", "*", "busqueda", 0, true);
            Swal.fire("Anulado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  ponerVigenteCategoria(categoria) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Poner en Vigencia la Categoria!",
    }).then((result) => {
      if (result.value) {
        this.categoria = categoria;
        this.categoria.estado = "VIGENTE";
        this.categoriaService
          .updateCategoria(this.categoria)
          .subscribe((response) => {
            this.getBuscarCategoria("", "*", "busqueda", 0, true);
            Swal.fire("Vigente!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
