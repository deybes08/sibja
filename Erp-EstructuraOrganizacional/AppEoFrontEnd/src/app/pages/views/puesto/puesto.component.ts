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
  buscar:any;
  paginas: number[];
  botonActivoPaginador:number = 0;
  parametrosBusqueda:object = {};
/****************************/  

  constructor(private puestoService: PuestoService,private paginadorService: PaginadorService, private ngModal:NgbModal, private activateRoute: ActivatedRoute) {
    this.modalOptions={
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
   }

  ngOnInit() {
    this.getBuscarPuesto('descripcion', "*", 'busqueda', 0, true);//Parametros para paginador
    this.estadoBoton = true;
  }
  
  getAllPuestos() {
    this.puestoService.getAllPuestos()
    .subscribe((response) => {
      this.puestos = response;
      this.total = this.puestos.length;
    });
  }

  getBuscarPuesto(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if(disparador == "paginador"){
      if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
        valor = '*';
      }else{
        valor = this.buscar;
      }
    }else{
      if (valor == null || valor === '' || valor === undefined) {
        valor = '*';
      }
    }

    if(disparador != "disparador"){
      this.parametrosBusqueda[clave] = valor;  
    }  
    if(ejecutarBusqueda == true){
      this.puestoService.getAllPuestosPage(pagina, this.parametrosBusqueda)
        .pipe(
          tap(response => {
            (response.content as Puesto[]).forEach(puesto => {});
          })
        ).subscribe(response => {
          this.puestos = response.content as Puesto[];
          this.total = this.puestos.length;                    
          this.botonActivoPaginador = pagina + 1;           
          this.paginas = this.paginadorService.ordenarPaginador(pagina, response.totalPages);
          this.paginas.reverse();
        });      
    }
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
        this.getBuscarPuesto('descripcion', "*", 'busqueda', 0, true);        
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
      this.getBuscarPuesto('descripcion', "*", 'busqueda', 0, true);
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
          this.getBuscarPuesto('descripcion', "*", 'busqueda', 0, true);
          Swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}