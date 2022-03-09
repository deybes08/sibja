import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { CentroSalud } from '../../../entities/centro-salud';
import { Departamento } from '../../../entities/deparatmento';
import { Municipio } from '../../../entities/municipio';
import { Provincia } from '../../../entities/provincia';
import { RedSalud } from '../../../entities/red-salud';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { RedSaludService } from '../red-salud/red-salud.service';
import { CentroSaludService } from './centro-salud.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-centro-salud',
  templateUrl: './centro-salud.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"]
})
export class CentroSaludComponent implements OnInit {

  tituloPanel: string = 'CENTROS DE SALUD';
  total: number;
  nuevo: boolean;
  titulo: string;
  estadoBoton: boolean;
  verCmdProvincia: boolean;
  verCmdMunicipio: boolean;
  verTxtBuscar: boolean;

  departamentos: Departamento[];
  provincias: Provincia[];
  municipios: Municipio[];
  departamento: Departamento;
  provincia: Provincia;
  municipio: Municipio;
  centrosSalud: CentroSalud[];
  centroSalud: CentroSalud;
  redesSalud: RedSalud[];
  redSalud: RedSalud;

  modalOptions: NgbModalOptions;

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
    private paginadorService: PaginadorService,
    private centroSaludService: CentroSaludService,
    private redSaludService: RedSaludService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };
    }

  ngOnInit() {
    this.estadoBoton = true;
    this.verCmdProvincia = false;
    this.verCmdMunicipio = false;
    this.verTxtBuscar = false;
    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllCentrosSaludByDepartamentoAndActivos(departamento) {
    this.provincias = [];
    this.redSaludService.getAllRedesSaludActivosByDepartamento(departamento)
    .subscribe((response) => {
      this.redesSalud = response;
    });
  }

  getAllProvinciasByDepartamentoActivos(departamento) {
    this.validar('DEPARTAMENTO');
    this.provinciaService.getAllProvinciasActivos(departamento)
    .subscribe((response) => {
      this.provincias = response;
      
      this.verTxtBuscar = false;

      if( this.provincias.length > 0) {
        this.verCmdProvincia = true;
      } else {
        this.verCmdProvincia = false;
        this.verCmdMunicipio = false;
      }
    });
  }

  getAllMunicipiosByProvinciasActivos(provincia) {
    this.validar('PROVINCIA')
    this.municipioService.getAllMunicipiosActivos(provincia)
    .subscribe((response) => {
      this.municipios = response;

      this.verTxtBuscar = false;

      if( this.municipios.length > 0) {
        this.verCmdMunicipio = true;
      } else {
        this.verCmdMunicipio = false;
      }
    });
  }

  getBuscarCentroSalud(clave, valor, disparador, pagina, ejecutarBusqueda) {

    this.verTxtBuscar = true;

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
      this.centroSaludService.getByDescripcionAndMunicipio(pagina, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as CentroSalud[]).forEach(centroSalud => {});
        })
      ).subscribe(response => {
        this.centrosSalud = response.content as CentroSalud[];
        this.total = response.totalPages;
        
        this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
        this.paginas = new Array();
        this.paginas = this.paginadorService.ordenarPaginador(pagina, this.total);
      });
    }
  }

  amCentroSalud(centroSalud, municipio, am){
    this.ngModal.open(am, this.modalOptions);    
    if (centroSalud !== undefined) {      
      this.titulo = `Edicion Registro - ${this.municipio.descripcion}`;
      this.centroSalud = centroSalud;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro - ${this.municipio.descripcion}`;
      this.centroSalud = new CentroSalud();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.centroSalud.municipio = this.municipio;
      this.centroSalud.estado = true;
      this.centroSaludService.createCentroSalud(this.centroSalud)
      .subscribe((response) => {
        this.close();
        this.getBuscarCentroSalud("idMunicipio", this.municipio.idMunicipio, "busqueda", 0, true);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.centroSalud.nombreCentroSalud}</b> : ${response.mensaje}`,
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
    this.centroSaludService.updateCentroSalud(this.centroSalud)
    .subscribe((response) => {
      this.close();
      this.getBuscarCentroSalud("idMunicipio", this.municipio.idMunicipio, "busqueda", 0, true);
      swal.fire('Actualizacion', `<b>${response.centroSalud.nombreCentroSalud}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(centroSalud) {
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
        this.centroSaludService.deleteCentroSalud(centroSalud.idCentroSalud)
        .subscribe((response) => {
          //this.getAllDepartamentos();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  darBaja(centroSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de baja el centro de salud: ${centroSalud.nombreCentroSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        centroSalud.estado = false;
        this.centroSaludService.updateCentroSalud(centroSalud)
        .subscribe((response) => {
          this.getBuscarCentroSalud("idMunicipio", this.municipio.idMunicipio, "busqueda", 0, true);
          swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  darAlta(centroSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de alta el centro salud: ${centroSalud.nombreCentroSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        centroSalud.estado = true;
        this.centroSaludService.updateCentroSalud(centroSalud)
        .subscribe((response) => {
          this.getBuscarCentroSalud("idMunicipio", this.municipio.idMunicipio, "busqueda", 0, true);
          swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  validar(valor) {
    
    if( valor == 'DEPARTAMENTO' ) {
      this.centrosSalud = [];
      this.provincias = [];
      this.municipios = [];
    }

    if( valor == 'PROVINCIA' ) {
      this.centrosSalud = [];
      this.municipios = [];
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
