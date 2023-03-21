import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoBeneficiarioService } from './tipo-beneficiario.service';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoBeneficiario } from '../../../../entities/suppv/tipoBeneficiario';

@Component({
  selector: 'app-tipo-beneficiario',
  templateUrl: './tipo-beneficiario.component.html'
})
export class TipoBeneficiarioComponent implements OnInit {

  tiposBeneficiario: TipoBeneficiario[];
  tipoBeneficiario: TipoBeneficiario;

  tituloPanel: string = 'REGISTRO DE TIPOS DE BENEFICIARIOS';
  total: number = 0;
  titulo: string;
  nuevo: boolean;
  estadoBoton: boolean;

  modalOptions: NgbModalOptions;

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
    private tipoBeneficiarioService: TipoBeneficiarioService, 
    private ngModal:NgbModal
  ) { }

  ngOnInit() {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };

    this.buscar = '';
    this.estadoBoton = true;
    this.getBuscarTipoBeneficiario();
  }

  getBuscarTipoBeneficiario() {

    this.tipoBeneficiarioService.getTipoBeneficiario(
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap(response => {
        (response.content as TipoBeneficiario[]).forEach(tipoBeneficiario => {});
      })
    ).subscribe(response => {
      this.tiposBeneficiario = response.content as TipoBeneficiario[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    }); 
  }

  amTipoBeneficiario(tipoBeneficiario, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoBeneficiario !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoBeneficiario = tipoBeneficiario;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoBeneficiario = new TipoBeneficiario();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true ){
      this.estadoBoton = false;
      this.tipoBeneficiario.estado = true;
      this.tipoBeneficiarioService.createTipoBeneficiario(this.tipoBeneficiario)
      .subscribe((response) => {
        this.close();
        this.getBuscarTipoBeneficiario();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoBeneficiario.descripcion}</b> : ${response.mensaje}`,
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
    this.tipoBeneficiarioService.updateTipoBeneficiario(this.tipoBeneficiario)
    .subscribe((response) => {
      this.close();
      this.getBuscarTipoBeneficiario();
      swal.fire('Actualizacion', `<b>${response.tipoBeneficiario.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(tipoBeneficiario) {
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
        tipoBeneficiario.estado = false;
        this.tipoBeneficiarioService.updateTipoBeneficiario(tipoBeneficiario)
        .subscribe((response) => {
          this.getBuscarTipoBeneficiario();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(tipoBeneficiario) {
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
        tipoBeneficiario.estado = true;
        this.tipoBeneficiarioService.updateTipoBeneficiario(tipoBeneficiario)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getBuscarTipoBeneficiario();
        })
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarTipoBeneficiario();
  };

  close(): void {
    this.ngModal.dismissAll();
  }
}
