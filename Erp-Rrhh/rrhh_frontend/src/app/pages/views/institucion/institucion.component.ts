import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Institucion } from '../../../entities/institucion';
import { InstitucionService } from './institucion.service';
import swal from 'sweetalert2';
import { PaisService } from '../pais/pais.service';
import { Pais } from '../../../entities/Pais';
import { tap } from 'rxjs/operators';

@Component({
  selector: 'app-institucion',
  templateUrl: './institucion.component.html'
})
export class InstitucionComponent implements OnInit {

  tituloPanel: string = "INSTITUCIONES";
  instituciones: Institucion[];
  institucion: Institucion;
  paises: Pais[];
  pais: Pais;

  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  estadoBoton: boolean;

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
    private institucionService: InstitucionService, 
    private ngModal:NgbModal,
    private paisService: PaisService
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.estadoBoton = true;
    this.getBuscarInstitucion();
    this.getAllPaisesHabilitados();
  }

  getBuscarInstitucion() {
    this.institucionService.getFindInsitucion(
      this.pagina,this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as Institucion[]).forEach(institucion => {});
      })
    ).subscribe(response => {
      this.instituciones = response.content as Institucion[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getAllPaisesHabilitados() {
    this.paisService.getAllPaisHabilitados()
    .subscribe((response) => {
      this.paises = response;
    });
  }

  amInstitucion(institucion, am){
    this.ngModal.open(am, this.modalOptions);    
    if (institucion !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.institucion = institucion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.institucion = new Institucion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.institucionService.createInstitucion(this.institucion)
      .subscribe((response) => {
        this.close();
        this.getBuscarInstitucion();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.institucion.institucion}</b> : ${response.mensaje}`,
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
    this.institucionService.updateInstucion(this.institucion)
    .subscribe((response) => {
      this.close();
      this.getBuscarInstitucion();
      swal.fire('Actualizacion', `<b>${response.institucion.institucion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(genero) {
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
        this.institucionService.deleteInstitucion(this.institucion)
        .subscribe((response) => {
          this.getBuscarInstitucion();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  compararPais(o1: Pais, o2: Pais): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPais === o2.idPais;
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarInstitucion();
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
