import { Component, OnInit } from '@angular/core';
import { Gestion } from '../../../../entities/bja/Gestion';
import { GestionService } from '../../services/gestion/gestion.service';
import { ActivacionSubsidio } from '../../../../entities/suppv/ActivacionSubsidio';
import { ActivacionSubsidioService } from './activacion-subsidio.service';
import { tap } from 'rxjs/operators';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
@Component({
  selector: 'app-activacion-subsidio',
  templateUrl: './activacion-subsidio.component.html',
  styleUrls: ['./activacion-subsidio.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class ActivacionSubsidioComponent implements OnInit {

  tituloPanel: string = 'Activaciones de SUPPV';
  total: number = 0;
  titulo: string;
  nuevo: boolean = false;
  modalOptions: NgbModalOptions;

  gestion: Gestion = new Gestion();
  gestiones: Gestion[];
  activaciones: ActivacionSubsidio[];
  activacion: ActivacionSubsidio;
  meses: any;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string = '';
  estado:string;
  pageSize:number;
  /*****************************/

  constructor(
    private gestionService: GestionService,
    private activacionService: ActivacionSubsidioService,
    private ngModal:NgbModal
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      size: 'xl',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllGestion();

    this.meses = [
      {"descripcion": "ENERO"},
      {"descripcion": "FEBRERO"},
      {"descripcion": "MARZO"},
      {"descripcion": "ABRIL"},
      {"descripcion": "MAYO"},
      {"descripcion": "JUNIO"},
      {"descripcion": "JULIO"},
      {"descripcion": "AGOSTO"},
      {"descripcion": "SEPTIEMBRE"},
      {"descripcion": "OCTUBRE"},
      {"descripcion": "NOVIEMBRE"},
      {"descripcion": "DICIEMBRE"}
    ]
  }

  getAllGestion() {
    this.gestionService.getAllGestion()
    .subscribe((response) => {
      this.gestiones = response;
      if(this.gestiones.length!=0) {
        this.gestion = this.gestiones[0];
        this.getFindActivaciones();
      }
    });
  }

  getFindActivaciones() {
    this.activacionService.getFindActivaciones(
      this.pagina,
      this.gestion.idGestion,
      this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as ActivacionSubsidio[]).forEach(institucion => {});
      })
    ).subscribe(response => {
      this.activaciones = response.content as ActivacionSubsidio[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amActivacionSubsidio(activacion, am){
    this.ngModal.open(am, this.modalOptions);
    if (activacion !== undefined) {
      this.titulo = 'Editar activación subsidio';
      this.activacion = activacion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo registro de activación';
      this.activacion = new ActivacionSubsidio();
      this.activacion.gestion = this.gestion;
      this.nuevo = true;
    }
  }

  create(): void {
    this.activacionService.createActivacionSubsidio(this.activacion)
    .subscribe((response) => {

      if( response.status == 200) {
        swal.fire('Alerta!', `${response.mensaje}`, 'warning');
      } else if (response.status == 201) {
        this.getFindActivaciones();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.activacionSubsidio.descripcionActivacion}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
      } else {
        swal.fire('Error al Editar', response.mensaje, 'error');
      }
    });
  }

  update(): void {
    this.activacionService.updateActivacionSubsidio(this.activacion)
    .subscribe((response) => {
      this.close();
      this.getFindActivaciones();
      swal.fire('Actualizacion', `<b>Activación subsidio</b> : ${response.mensaje}`, 'success');
    });
  }

  calcel(activacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De anular la activación!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, anular!'
    })
    .then((result) => {
      if (result.value) {
        this.activacionService.cancelActivacionSubsidio(activacion)
        .subscribe((response) => {
          this.getFindActivaciones();
          swal.fire('Baja!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
