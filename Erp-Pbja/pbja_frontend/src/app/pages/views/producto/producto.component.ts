import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { Producto } from '../../../entities/producto';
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

  constructor(private productoService: ProductoService, private ngModal: NgbModal) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina producto';
    this.getAllProducto();
  }

  getAllProducto() {
    this.productoService.getAllProducto()
    .subscribe((response) => {
      this.productos = response;
      console.log('causas:', this.productos);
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
      this.estadoBoton = false;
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
      swal.fire('Actualizacion', `<b>Causa</b> : ${response.mensaje}`, 'success');
    });
  }
  delete(producto) {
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
        this.productoService.deleteProducto(producto)
        .subscribe((response) => {
          this.getAllProducto();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close() {
    this.getAllProducto();
    this.ngModal.dismissAll();
  }

}
