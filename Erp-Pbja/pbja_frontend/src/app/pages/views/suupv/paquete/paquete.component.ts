import { Variable } from '@angular/compiler/src/render3/r3_ast';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { ConvenioSedem } from '../../../../entities/suppv/convenioSedem';
import { DetallePaquete } from '../../../../entities/suppv/detallePaquete';
import { Paquete } from '../../../../entities/suppv/paquete';
import { Producto } from '../../../../entities/suppv/producto';
import { TipoPaquete } from '../../../../entities/suppv/tipoPaquete';
import { DetallePaqueteService } from '../../services/detalle-paquete/detalle-paquete.service';
import { ConvenioSedemService } from '../convenio-sedem/convenio-sedem.service';
import { ProductoService } from '../producto/producto.service';
import { TipoPaqueteService } from '../tipo-paquete/tipo-paquete.service';
import { PaqueteService } from './paquete.service';

@Component({
  selector: 'app-paquete',
  templateUrl: './paquete.component.html',
  styleUrls: ["./paquete.component.css"]
})
export class PaqueteComponent implements OnInit {

  tituloPanel: string= 'Paquete';
  total: number = 0;
  paquetes: Paquete[];
  paquete: Paquete;
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
  estadoBoton: boolean = true;

  tipoPaquetes: TipoPaquete[];
  tipoPaquete: TipoPaquete;
  conveniosSedem: ConvenioSedem[];
  convenioSedem: ConvenioSedem;
  productos: Producto[];
  producto: Producto;
  modalOptionsCantidadProducto: NgbModalOptions;
  titulomodalCantidad: string;
  detallePaquetes: DetallePaquete[];
  detallePaquete: DetallePaquete;
  totalProductosAsignados: number = 0;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string='';
  estado:string;
  pageSize:number;
  /*****************************/

  /*******Para paginador Producto*******/
  itemsPagePro:number;
  currenPagePro:number;
  totalElementsPro:number;
  totalPagesPro:number;
  paginaPro:number=0;

  buscarPro:string='';
  estadoPro:string;
  pageSizePro:number;
  /*****************************/

  paqueteventana: Variable;

  constructor(
      private paqueteService: PaqueteService,
      private ngModal: NgbModal,
      private ngModalDetalle: NgbModal,
      private tipoPaqueteService: TipoPaqueteService,
      private convenioSedemService: ConvenioSedemService,
      private productoService: ProductoService,
      private detallePaqueteService: DetallePaqueteService,
    ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
    this.modalOptionsCantidadProducto = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoPaquete();
    this.getAllConvenioSedem();
    this.getAllPaquete();
  }
  getAllPaquete() {
      this.paqueteService.getAllPaquetes(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as Paquete[]).forEach(paquete => {});
        })
      ).subscribe(response => {
        this.paquetes = response.content as Paquete[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amPaquete (paquete, am) {
    this.ngModalDetalle.open(am, this.modalOptionsCantidadProducto);
    if (paquete !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.paquete = paquete;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.paquete = new Paquete();
      this.nuevo = true;
    }
  }
  paqueteventanaDetallePaquete (paquete, paqueteventana) {
    this.paqueteventana = paqueteventana;
    this.ngModalDetalle.open(paqueteventana, this.modalOptions);
    this.getAllProductos();
    if (paquete !== undefined) {
      this.getAllDetallePaquete(paquete);
      this.titulomodal = paquete.descripcionPaquete;
      this.paquete = paquete;
      this.nuevo = false;
    }
  }
  listDetallePaquete (paquete, paqueteventanalectura) {
    this.ngModalDetalle.open(paqueteventanalectura, this.modalOptions);
    if (paquete !== undefined) {
      this.getAllDetallePaquete(paquete);
      this.titulomodal = paquete.descripcionPaquete;
      this.paquete = paquete;
      this.nuevo = false;
    }
  }
  asignarProductoAlPaquete(detallePaquete, producto,cantidadMod) {
    this.ngModalDetalle.open(cantidadMod, this.modalOptionsCantidadProducto);
    if (detallePaquete !== undefined) {
      this.detallePaquete = detallePaquete;
      this.nuevo = false;

      this.producto = detallePaquete.producto;
      this.titulomodalCantidad = 'Edición Producto Asignado';
    } else {
      this.detallePaquete = new DetallePaquete();
      this.nuevo = true;

      this.producto = producto;
      this.detallePaquete.producto = producto;
      this.titulomodalCantidad = 'Nuevo Producto Para Asignar';
    }
  }
  createDetallePaquete(): void {
    if (this.estadoBoton ) {
      this.estadoBoton = false;

      this.detallePaquete.estado = true;
      this.detallePaquete.producto = this.producto;
      this.detallePaquete.paquete = this.paquete;
      this.detallePaqueteService.createDetallePaquete(this.detallePaquete)
      .subscribe((response) => {
        this.close();
        this.paqueteventanaDetallePaquete(this.detallePaquete.paquete, this.paqueteventana);

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${this.producto.descripcionProducto}</b> : ${response.mensaje}`,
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
  updateDetallePaquete(): void {
    this.detallePaqueteService.updateDetallePaquete(this.detallePaquete)
    .subscribe((response) => {
      this.close();
      this.paqueteventanaDetallePaquete(this.detallePaquete.paquete, this.paqueteventana);
      swal.fire('Actualizacion', `<b>Paquete</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitarDetallePaquete(detallePaquete) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De dar de Baja!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        detallePaquete.estado = false;
        this.detallePaqueteService.updateDetallePaquete(detallePaquete)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
          this.close();
          this.paqueteventanaDetallePaquete(this.paquete, this.paqueteventana);
        });
      }
    });
  }
  habilitarDetallePaquete(detallePaquete) {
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
        detallePaquete.estado = true;
        this.detallePaqueteService.updateDetallePaquete(detallePaquete)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.close();
          this.paqueteventanaDetallePaquete(this.paquete, this.paqueteventana);
        })
      }
    });
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.paquete.estado = true;
      this.paquete.estadoPaquete = 'BORRADOR';
      this.paqueteService.createPaquete(this.paquete)
      .subscribe((response) => {
        this.getAllPaquete();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.paquete.descripcionPaquete}</b> : ${response.mensaje}`,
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
    this.paqueteService.updatePaquete(this.paquete)
    .subscribe((response) => {
      this.close();
      this.getAllPaquete();
      swal.fire('Actualizacion', `<b>Paquete</b> : ${response.mensaje}`, 'success');
    });
  }
  putEstadoPaquete(paquete, estadoPaquete) {
    let estadoMensaje = "";
    if (estadoPaquete === "APROBADO") estadoMensaje = "Aprobar";

    if (estadoPaquete === "VIGENTE") estadoMensaje = "Poner en Vigencia";

    if (estadoPaquete === "BORRADOR") estadoMensaje = "Desaprobar";

    swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: `Si, ${estadoMensaje}!`,
    }).then((result) => {
      if (result.value) {
        this.paquete = paquete;
        this.paquete.estadoPaquete = estadoPaquete;
        this.update();
      }
    });
  }
  deshabilitar(paquete) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        paquete.estado = false;
        paquete.estadoPaquete = 'ELIMINAR';
        this.paqueteService.updatePaquete(paquete)
        .subscribe((response) => {
          this.getAllPaquete();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(paquete) {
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
        paquete.estado = true;
        this.paqueteService.updatePaquete(paquete)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllPaquete();
        })
      }
    });
  }

  getAllTipoPaquete() {
    this.tipoPaqueteService.getAllTipoPaquete()
    .subscribe((response) => {
      this.tipoPaquetes = response.filter(tipoPaq => tipoPaq.estado == true);
    });
  }
  getAllPaqueteTipoPaquete(tipoPaquete){
    this.paquete.tipoPaquete = tipoPaquete;
  }

  getAllConvenioSedem() {
    this.convenioSedemService.getAllConvenioSedem()
    .subscribe((response) => {
      this.conveniosSedem = response.filter(convenioSed => convenioSed.estado == true);
    });
  }
  getAllPaqueteConvenioSedem(convenioSedem){
    this.paquete.convenioSedem = convenioSedem;
  }

  getAllProductos() {
    this.productoService.getAllProductos(this.paginaPro,this.buscarPro == '' ? '*' : this.buscarPro)
      .pipe(
        tap(response => {
          (response.content as Producto[]).forEach(producto => {});
        })
      ).subscribe(response => {
        this.productos = response.content as Producto[];
        this.productos = this.productos.filter(productoItem => productoItem.estado == true);

        this.itemsPagePro = response.pageable.pageSize;
        this.currenPagePro = response.pageable.pageNumber+1;
        this.totalElementsPro = response.totalElements;
        this.totalPagesPro = response.totalPages;
      });
  }

  getAllDetallePaquete(paquete) {
    this.detallePaqueteService.getAllDetallePaquetes(paquete)
    .subscribe((response) => {
      this.detallePaquetes = response.filter(productoItem => productoItem.estado == true);
      this.totalProductosAsignados = this.detallePaquetes.length;
    });
  }

  compararTipoPaquete(o1: TipoPaquete, o2: TipoPaquete): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoPaquete === o2.idTipoPaquete;
  }
  compararConvenioSedem(o1: ConvenioSedem, o2: ConvenioSedem): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idConvenioSedem === o2.idConvenioSedem;
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllPaquete();
  }
  close() {
    //this.getAllPaquete();
    this.ngModal.dismissAll();
  }
  cambioPaginaProducto(event) {
    this.paginaPro = event-1;
    this.getAllProductos();
  }
  closeCantidad() {
    this.ngModalDetalle.dismissAll();
    //this.paqueteventanaDetallePaquete(this.detallePaquete.paquete, this.paqueteventana);
  }

}
