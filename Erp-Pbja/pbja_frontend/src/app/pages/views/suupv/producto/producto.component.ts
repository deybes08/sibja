import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Producto } from '../../../../entities/suppv/producto';
import { ProductoService } from './producto.service';

@Component({
  selector: 'app-producto',
  templateUrl: './producto.component.html',
  styles: []
})
export class ProductoComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  productos: Producto[];
  producto: Producto;
  nuevo: boolean;
  titulomodal: String;
  modalOptions: NgbModalOptions;
  estadoBoton: boolean = true;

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

  constructor(private productoService: ProductoService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina producto';
    this.buscar = '';
    this.getAllProducto();
  }
  getAllProducto() {
    this.productoService.getAllProductos(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as Producto[]).forEach(producto => {});
        })
      ).subscribe(response => {
        this.productos = response.content as Producto[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amProducto (producto, am) {
    this.ngModal.open(am, this.modalOptions);
    if (producto !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.producto = producto;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.producto = new Producto();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = true;
      this.producto.estado = true;
      this.productoService.createProducto(this.producto)
      .subscribe((response) => {
        this.getAllProducto();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.producto.descripcionProducto}</b> : ${response.mensaje}`,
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
    this.productoService.updateProducto(this.producto)
    .subscribe((response) => {
      this.close();
      this.getAllProducto();
      swal.fire('Actualizacion', `<b>Producto</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(producto) {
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
        producto.estado = false;
        this.productoService.updateProducto(producto)
        .subscribe((response) => {
          this.getAllProducto();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(producto) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        producto.estado = true;
        this.productoService.updateProducto(producto)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllProducto();
        })
      }
    });
  }


  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllProducto();
  }
  close() {
    this.getAllProducto();
    this.ngModal.dismissAll();
  }
}
