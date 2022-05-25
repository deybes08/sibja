import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { ConvenioSedem } from '../../../entities/convenioSedem';
import { DetallePaquete } from '../../../entities/detallePaquete';
import { Paquete } from '../../../entities/paquete';
import { Producto } from '../../../entities/producto';
import { TipoPaquete } from '../../../entities/tipoPaquete';
import { ConvenioSedemService } from '../convenio-sedem/convenio-sedem.service';
import { TipoPaqueteService } from '../tipo-paquete/tipo-paquete.service';
import { PaqueteService } from './paquete.service';

@Component({
  selector: 'app-paquete',
  templateUrl: './paquete.component.html',
  styles: []
})
export class PaqueteComponent implements OnInit {

  tituloPanel: string;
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
  detallePaquetes: DetallePaquete[];
  detallePaquete: DetallePaquete;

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

  constructor(private paqueteService: PaqueteService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute
    , private tipoPaqueteService: TipoPaqueteService
    , private convenioSedemService: ConvenioSedemService
     ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina paquete';
    this.buscar = '';
    //carga los combos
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
    this.ngModal.open(am, this.modalOptions);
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
  //amDetallePaquete (paquete, paquetemenu) {
  //  this.ngModal.open(paquetemenu, this.modalOptions);
  //  if (paquete !== undefined) {
  //    this.titulomodal = 'Detalle Paquete';
  //    //this.detallePaquete = detallePaquete;
  //    this.nuevo = false;
  //  }
  //}


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.paquete.estado = true;
      console.log(this.paquete.tipoPaquete);
      console.log(this.paquete.convenioSedem);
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
  deshabilitar(paquete) {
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
        paquete.estado = false;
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
    this.getAllPaquete();
    this.ngModal.dismissAll();
  }
}
