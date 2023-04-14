import { catchError, map, tap } from 'rxjs/operators';
import { Component, OnInit } from '@angular/core';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { MarcadorBiometrico } from '../../../entities/marcadorbiometrico';
import { MarcadorService } from './marcador.service';
import swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { Infraestructura } from '../../../entities/infraestructura';
import { PisoService } from '../piso/piso.service';
import { Piso } from '../../../entities/piso';

@Component({
  selector: 'app-marcador',
  templateUrl: './marcador.component.html',
  styleUrls: ['../../../components/paginador/paginador.component.css']
})
export class MarcadorComponent implements OnInit {

  marcador: MarcadorBiometrico;
  marcadores: MarcadorBiometrico[];
  total: number;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;
  tituloPanel: string = "BIOMETRICOS";
  estadoBoton: boolean;
  infraestructuras: Infraestructura[];
  infraestructura: Infraestructura;
  pisos: Piso[];
  piso:  Piso;

  /*******Para paginador*******/
	buscar:any;
	paginas: number[];
	botonActivoPaginador:number = 0;
	parametrosBusqueda:object = {};
	/****************************/

  constructor(private marcadorService: MarcadorService, private ngModal: NgbModal, private paginadorService: PaginadorService,
    private infraestructuraService: InfraestructuraService, private pisoService: PisoService) {
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'xl',
      keyboard: false
    }
  }

  ngOnInit() {    
    this.estadoBoton = true; 
    this.getall(); 
  }

  getall() {
    this.infraestructuraService.getAllInfraestructura()
      .subscribe((response) => {
        this.pisos = [];        
        this.infraestructuras = response;        
      })
  }

  getAllPiso(infraestructura) {
    this.pisoService.getAllPiso(infraestructura)
    .subscribe((response) => {
      this.pisos = null;      
      this.marcadores = null;
      this.piso=null;
      this.pisos = response;
    });
  }

  delete(marcador) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
      .then((result) => {
        if (result.value) {
          this.marcadorService.deleteMarcador(marcador.idmarcador)
            .subscribe((response) => {
              this.marcadores = this.marcadores.filter(dat => dat !== marcador);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  getBuscarMarcador(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.marcadorService.getMarcadorByPiso(pagina, this.parametrosBusqueda)
        .pipe(
          tap(response => {
          (response.content as MarcadorBiometrico[]).forEach(marcador => {});
          })
        ).subscribe(response => {
          this.marcadores = response.content as MarcadorBiometrico[];
          this.total = response.numberOfElements;
          
          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta          
          this.paginas = this.paginadorService.ordenarPaginador(pagina, response.totalPages);
          this.paginas.reverse();
        });			
		}
  }

  amMarcador(marcador,am,piso){
    this.ngModal.open(am,this.modalOptions);
    this.piso = piso;
    if(marcador !== undefined){
      this.titulo='Edicion de Marcador';
      this.marcador = marcador;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo Marcador';
      this.marcador = new MarcadorBiometrico();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){      
      this.estadoBoton = false;
      this.marcador.piso=this.piso;
      this.marcadorService.createMarcador(this.marcador)
      .subscribe((response) => {
        this.getBuscarMarcador('nombre', '*', 'busqueda', 0, true);
        this.ngModal.dismissAll();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>Marcador</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.marcadorService.updateMarcador(this.marcador)
      .subscribe((response) => {
        this.getBuscarMarcador('nombre', '*', 'busqueda', 0, true);
        this.nuevo = true;
        this.ngModal.dismissAll();
        swal.fire('Actualizacion Marcador', `<b>Marcador</b> : ${response.mensaje}`, 'success');
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
