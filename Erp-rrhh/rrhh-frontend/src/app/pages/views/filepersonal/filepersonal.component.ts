import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { host_local } from '../../../config/constantes';
import { Empleado } from '../../../entities/empleado';
import { EmpleadoService } from '../empleado/empleado.service';
import { FilePersonal } from '../../../entities/filepersonal';
//import { FilepersonalService } from '../filepersonal/filepersonal.service';
import { ActivatedRoute, CanLoad } from '@angular/router';
import { catchError, map, tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';

@Component({
  selector: 'app-filepersonal',
  templateUrl: './filepersonal.component.html',
  styleUrls:['../../../components/paginador/paginador.component.css']
})
export class FilepersonalComponent implements OnInit {
  empleados: Empleado[];
  empleado: Empleado;
  filesPersonales: FilePersonal[];
  filesPersonal: FilePersonal;
  total: number;
  tituloPanel: string = "ARCHIVOS PERSONALES";
  rutaImagen: string;
  rutaImagenDefault: string = `${host_local}/image/user.png`;
  titulo: string; 
  modalOptions: NgbModalOptions;

  paginador: any;
  progreso: number = 0;
  b: any;
  ruta: any;
  rutaMemorandum: any;
  rutaTitulo: any;
  rutaCurso: any;
  rutaCas: any;
  rutaDocumento: any;

  generos: Object[];
  extension: Object[];
  //buscar;

    /*******Para paginador*******/
    buscar:any;
    paginas: number[];
    botonActivoPaginador:number = 0;
    parametrosBusqueda:object = {};
    /****************************/

  constructor(private empleadoService: EmpleadoService, private ngModal: NgbModal, private activateRoute: ActivatedRoute, private paginadorService: PaginadorService) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.ruta = '/condicionlaboral';
    this.rutaMemorandum = '/memorandum';
    this.rutaTitulo = '/titulo';
    this.rutaCurso = '/curso';
    this.rutaCas = '/cas';
    this.rutaDocumento = '/documento';
    //this.getAllEmpleados();
    this.rutaImagen = `${host_local}/api/uploads/img/`;

    this.getBuscarEmpleado('nombre', '*', 'busqueda', 0, true);
  }

  getBuscarEmpleado(clave, valor, disparador, pagina, ejecutarBusqueda) {
    /*******************************************/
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
    /*******************************************/
    if(ejecutarBusqueda == true){
      //console.log(Object.keys(this.parametrosBusqueda).length);
      this.empleadoService.getAllEmpleadosByNombre(pagina, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Empleado[]).forEach(empleado => {});
        })
      ).subscribe(response => {
        this.empleados = response.content as Empleado[];
        this.total = response.totalPages;
        
        this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
        this.paginas = new Array();
        this.paginas = this.paginadorService.ordenarPaginador(pagina, this.total);
      });
    }
  }

  getAllEmpleados() {
    this.empleadoService.getAllEmpleados()
    .subscribe((response) => {
      this.empleados = response;
      this.total = this.empleados.length;
    });
  }

  amOpciones(am, empleado) {
    this.ngModal.open(am, this.modalOptions);
    this.titulo = 'OPCIONES';
    this.empleado = empleado;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}