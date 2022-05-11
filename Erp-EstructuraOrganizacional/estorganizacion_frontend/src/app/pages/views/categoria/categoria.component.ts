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
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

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
    this.buscar = '';
    this.getBuscarCategoria(); //Parametros para paginador
    this.estadoBoton = true;
  }

  getBuscarCategoria() {

    this.categoriaService.getAllCategoriaPage(
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as Categoria[]).forEach((categoria) => {});
      })
    )
    .subscribe((response) => {
      this.categorias = response.content as Categoria[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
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
        this.getBuscarCategoria();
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
      this.getBuscarCategoria();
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
            this.getBuscarCategoria();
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
            this.getBuscarCategoria();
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
            this.getBuscarCategoria();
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
            this.getBuscarCategoria();
            Swal.fire("Vigente!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarCategoria();
  };
}
