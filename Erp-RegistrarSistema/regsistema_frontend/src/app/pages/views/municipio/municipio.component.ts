import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Departamento } from '../../../entities/deparatmento';
import { Municipio } from '../../../entities/municipio';
import { Provincia } from '../../../entities/provincia';
import { DepartamentoService } from '../departamento/departamento.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { MunicipioService } from './municipio.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-municipio',
  templateUrl: './municipio.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class MunicipioComponent implements OnInit {

  tituloPanel: string = 'MUNICIPIOS POR PROVINCIA';
  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: string;
  nuevo: Boolean;
  estadoBoton: boolean;

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService, 
    private municipioService: MunicipioService,
    private ngModal:NgbModal,
    private paginadorService: PaginadorService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };
    }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllProvinciasByDepartamentoActivos(departamento) {
    this.provincias = [];
    this.municipios = [];
    this.provinciaService.getAllProvinciasActivos(departamento)
    .subscribe((response) => {
      this.provincias = response;
    });
  }

  getBuscarMunicipio(clave, valor, disparador, pagina, ejecutarBusqueda) {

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
      this.municipioService.getByDescripcionAndProvincia(pagina, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Municipio[]).forEach(municipio => {});
        })
      ).subscribe(response => {
        this.municipios = response.content as Municipio[];
        this.total = response.totalPages;
        
        this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
        this.paginas = new Array();
        this.paginas = this.paginadorService.ordenarPaginador(pagina, this.total);
      });
    }
  }

  amMunicipio(municipio, provincia, am){
    this.ngModal.open(am, this.modalOptions);    
    if (municipio !== undefined) {      
      this.titulo = `Edicion Registro - ${provincia.descripcion}`;
      this.municipio = municipio;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro - ${provincia.descripcion}`;
      this.municipio = new Municipio();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.municipio.estado = true;
      this.municipio.provincia = this.provincia;
      this.municipioService.createMunicipio(this.municipio)
      .subscribe((response) => {
        this.close();
        this.getBuscarMunicipio("idProvincia", this.provincia.idProvincia, "busqueda", 0, true);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.municipio.descripcion}</b> : ${response.mensaje}`,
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
    this.municipioService.updateMunicipio(this.municipio)
    .subscribe((response) => {
      this.close();
      this.getBuscarMunicipio("idProvincia", this.provincia.idProvincia, "busqueda", 0, true);
      swal.fire('Actualizacion', `<b>${response.municipio.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(municipio) {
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
        this.municipioService.deleteMunicipio(municipio.idMunicipio)
        .subscribe((response) => {
          this.getBuscarMunicipio("idProvincia", this.provincia.idProvincia, "busqueda", 0, true);
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
