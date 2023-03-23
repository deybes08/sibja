import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { ConvenioSedemService } from './convenio-sedem.service';
import { ConvenioSedem } from './../../../../entities/suppv/convenioSedem';

@Component({
  selector: 'app-convenio-sedem',
  templateUrl: './convenio-sedem.component.html',
  styles: []
})
export class ConvenioSedemComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  conveniosSedem: ConvenioSedem[];
  convenioSedem: ConvenioSedem;
  nuevo: boolean;
  titulomodal: string;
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

  constructor(private convenioSedemService: ConvenioSedemService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina convenio sedem';
    this.buscar = '';
    this.getAllConvenioSedem();
  }
  getAllConvenioSedem() {
      this.convenioSedemService.getAllConveniosSedem(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as ConvenioSedem[]).forEach(convenioSedem => {});
        })
      ).subscribe(response => {
        this.conveniosSedem = response.content as ConvenioSedem[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amConvenioSedem (convenioSedem, am) {
    this.ngModal.open(am, this.modalOptions);
    if (convenioSedem !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.convenioSedem = convenioSedem;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.convenioSedem = new ConvenioSedem();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.convenioSedem.estado = true;
      this.convenioSedemService.createConvenioSedem(this.convenioSedem)
      .subscribe((response) => {
        this.getAllConvenioSedem();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.convenioSedem.descripcionConvenio}</b> : ${response.mensaje}`,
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
    this.convenioSedemService.updateConvenioSedem(this.convenioSedem)
    .subscribe((response) => {
      this.close();
      this.getAllConvenioSedem();
      swal.fire('Actualizacion', `<b>Convenio Sedem</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(convenioSedem) {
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
        convenioSedem.estado = false;
        this.convenioSedemService.updateConvenioSedem(convenioSedem)
        .subscribe((response) => {
          this.getAllConvenioSedem();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(convenioSedem) {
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
        convenioSedem.estado = true;
        this.convenioSedemService.updateConvenioSedem(convenioSedem)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllConvenioSedem();
        })
      }
    });
  }


  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllConvenioSedem();
  }
  close() {
    this.getAllConvenioSedem();
    this.ngModal.dismissAll();
  }
}
