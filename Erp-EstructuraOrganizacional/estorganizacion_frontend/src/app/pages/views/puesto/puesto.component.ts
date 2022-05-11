import { Component, OnInit } from '@angular/core';
import { FormControl } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Puesto } from '../../../entities/puesto';
import { PuestoService } from './puesto.service';

@Component({
  selector: 'app-puesto',
  templateUrl: './puesto.component.html',
  styleUrls: ['../../../components/paginador/paginador.component.css']
})
export class PuestoComponent implements OnInit {

  puestos:      Puesto[];
  puesto:       Puesto;
  total:        number;
  modalOptions: NgbModalOptions;
  titulo:       String;
  nuevo:        Boolean;
  tituloPanel:  String = "PUESTOS";   
  estadoBoton:  Boolean;
  startDate   = new FormControl(new Date());
  endDate     = new FormControl(new Date());
  filtroNumeros: RegExp = /^[0-9]/;
  validacionNumero: boolean = false;
  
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

  constructor(private puestoService: PuestoService,private paginadorService: PaginadorService, private ngModal:NgbModal, private activateRoute: ActivatedRoute) {
    this.modalOptions={
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
   }

  ngOnInit() {
    this.buscar = '';
    this.getBuscarPuesto();//Parametros para paginador
    this.estadoBoton = true;
  }
  
  getAllPuestos() {
    this.puestoService.getAllPuestos()
    .subscribe((response) => {
      this.puestos = response;
      this.total = this.puestos.length;
    });
  }

  getBuscarPuesto() {

    this.puestoService.getAllPuestosPage(
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap(response => {
        (response.content as Puesto[]).forEach(puesto => {});
      })
    ).subscribe(response => {
      this.puestos = response.content as Puesto[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    }); 
  }

  inputLongitud() {
    if (Number.isNaN(Number(this.puesto.codigo))) {
      this.validacionNumero = true;
    } else {
      this.validacionNumero = false;
    }
  }

  amPuesto(dpuesto, ampuesto){
    this.ngModal.open(ampuesto, this.modalOptions);    
    if (dpuesto !== undefined) {      
      this.titulo = 'Edicion del Puesto';
      this.puesto = dpuesto;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Puesto';
      this.puesto = new Puesto();
      this.nuevo = true;
    }
  }

  create(): void {     
    if(this.estadoBoton == true){
      this.estadoBoton = false;      
      this.puestoService.createPuesto(this.puesto)    
      .subscribe((response) => {            
        this.close()
        this.getBuscarPuesto();        
        Swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.Puesto.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.puestoService.updatePuesto(this.puesto)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getBuscarPuesto();
      Swal.fire(`Actualizacion`, `<b>${response.Puesto.codigo}</b> : ${response.mensaje}`, 'success');
    });
  } 

  delete(puesto) {
    Swal.fire({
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
        puesto.estadoRegistro = false;
        this.puestoService.deletePuesto(puesto)
        .subscribe((response) => {
          this.getBuscarPuesto();
          Swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarPuesto();
  };
}