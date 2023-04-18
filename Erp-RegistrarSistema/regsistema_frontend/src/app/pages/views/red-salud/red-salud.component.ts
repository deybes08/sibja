import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { AsignacionRedsaludMunicipio } from '../../../entities/AsignacionRedsaludMunicipio';
import { CentroSalud } from '../../../entities/centro-salud';
import { Departamento } from '../../../entities/deparatmento';
import { Municipio } from '../../../entities/municipio';
import { Provincia } from '../../../entities/provincia';
import { RedSalud } from '../../../entities/red-salud';
import { AsignacionRedsaludMunicipioService } from '../asignacion-redsalud-municipio/asignacion-redsalud-municipio.service';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { RedSaludService } from './red-salud.service';

@Component({
  selector: 'app-red-salud',
  templateUrl: './red-salud.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"]
})
export class RedSaludComponent implements OnInit {

  tituloPanel: string = "REDES DE SALUD";
  total: number;

  departamentos: Departamento[];
  departamento: Departamento;
  redesSalud: RedSalud[];
  redSalud: RedSalud;
  centrosSalud: CentroSalud[];
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  asignacionRedsaludMunicipio: AsignacionRedsaludMunicipio = new AsignacionRedsaludMunicipio();
  asignacionesRedsaludMunicipios: AsignacionRedsaludMunicipio[];

  titulo: string;
  nuevo: boolean;
  estadoBoton: boolean;
  verCmdProvincia: boolean;
  verCmdMunicipio: boolean;
  verTxtBuscar: boolean;

  modalOptions: NgbModalOptions;
  modalOptionsAsignacion: NgbModalOptions;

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
      private departamentoService: DepartamentoService,
      private ngModal:NgbModal,
      private redSaludService: RedSaludService,
      private municipioService: MunicipioService,
      private provinciaService: ProvinciaService,
      private asignacionRedsaludMunicipioService: AsignacionRedsaludMunicipioService
    ) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
      };

      this.modalOptionsAsignacion = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false,
        size: 'lg'
      };
    }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllDepartamentosActivos();
    this.buscar = '';
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllProvinciasByDepartamentoActivos() {
    this.validar('DEPARTAMENTO');
    this.provinciaService.getAllProvinciasActivos(this.departamento)
    .subscribe((response) => {
      this.provincias = response;
    });

    this.getBuscarRedSalud();
  }

  getAllMunicipiosByProvinciasActivos() {
    this.validar('PROVINCIA')
    this.municipioService.getAllMunicipiosLibres(this.provincia, this.redSalud)
    .subscribe((response) => {
      this.municipios = response;
    });

    this.getBuscarRedSalud();
  }

  validar(valor) {
    
    if( valor == 'DEPARTAMENTO' ) {
      this.provincias = [];
      this.municipios = [];
      this.provincia = null;
      this.asignacionRedsaludMunicipio.municipio = null;
    }

    if( valor == 'PROVINCIA' ) {
      this.municipios = [];
      this.asignacionRedsaludMunicipio.municipio = null;
    }
  }

  getBuscarRedSalud() {
    this.redSaludService.getByDescripcionAndDepartamento(
      this.pagina,
      this.buscar == '' ? '*' : this.buscar,
      this.departamento)
    .pipe(
      tap(response => {
        (response.content as RedSalud[]).forEach(redSalud => {});
      })
    ).subscribe(response => {
      this.redesSalud = response.content as RedSalud[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.redSalud.estado = true;
      this.redSalud.departamento = this.departamento;
      this.redSaludService.createRedSalud(this.redSalud)
      .subscribe((response) => {
        this.close();
        this.getBuscarRedSalud();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.redSalud.nombreRedSalud}</b> : ${response.mensaje}`,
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
    this.redSaludService.updateRedSalud(this.redSalud)
    .subscribe((response) => {
      this.close();
      this.getBuscarRedSalud();
      swal.fire('Actualizacion', `<b>${response.redSalud.nombreRedSalud}</b> : ${response.mensaje}`, 'success');
    });
  }

  darBaja(redSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de baja a la red de salud ${redSalud.nombreRedSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        redSalud.estado = false;
        this.redSaludService.updateRedSalud(redSalud)
        .subscribe((response) => {
          this.getBuscarRedSalud();
          swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  darAlta(redSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de alta a la red de salud ${redSalud.nombreRedSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        redSalud.estado = true;
        this.redSaludService.updateRedSalud(redSalud)
        .subscribe((response) => {
          this.getBuscarRedSalud();
          swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  delete(redSalud) {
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
        this.redSaludService.deleteRedSalud(redSalud.idRedSalud)
        .subscribe((response) => {
          this.getBuscarRedSalud();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  amRedSalud(redSalud, departamento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (redSalud !== undefined) {      
      this.titulo = `Edicion de Registro - ${departamento.descripcion}`;
      this.redSalud = redSalud;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro - ${departamento.descripcion}`;
      this.redSalud = new RedSalud();
      this.nuevo = true;
    }
  }

  asignacionMunicipio(asig, redSalud){
    this.redSalud = redSalud;
    this.asignacionRedsaludMunicipio.redSalud = this.redSalud;

    this.ngModal.open(asig, this.modalOptionsAsignacion); 
    this.titulo = 'Asignación de Municipio';

    this.getMunicipiosAsignadosRedSalud();

    if( this.provincia ) {
      this.getAllMunicipiosByProvinciasActivos();
    }
  }

  getMunicipiosAsignadosRedSalud() {
    this.asignacionRedsaludMunicipioService.getMunicipiosAsignados(this.redSalud)
    .subscribe((response) => {
      this.asignacionesRedsaludMunicipios = response;
    });
  }

  createAsignacion() {
      
    this.asignacionRedsaludMunicipio.estado = true;
      
    this.asignacionRedsaludMunicipioService.createAsignacionRedsaludMunicipio(this.asignacionRedsaludMunicipio)
    .subscribe((response) => {
      swal.fire({
        title: 'Nuevo Registro',
        html:
        `<b>${this.asignacionRedsaludMunicipio.municipio.descripcion}</b> fue agregado exitosamente: ${response.mensaje}`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      })
      .then((result) => {
        if (result.value) {
          this.estadoBoton = true;
        }
      });
      this.getMunicipiosAsignadosRedSalud();
      this.getAllMunicipiosByProvinciasActivos();
    });
  }

  darBajaAsignacion(asignacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de baja la asignación de Municipio: ${asignacion.municipio.descripcion}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        asignacion.estado = false;
        this.asignacionRedsaludMunicipioService.updateAsignacionRedsaludMunicipio(asignacion)
        .subscribe((response) => {
          this.getMunicipiosAsignadosRedSalud();
          swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  darAltaAsignacion(asignacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de alta la asignación de Municipio: ${asignacion.municipio.descripcion}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      
      asignacion.estado = true;
      this.asignacionRedsaludMunicipioService.updateAsignacionRedsaludMunicipio(asignacion)
      .subscribe((response) => {
        this.getMunicipiosAsignadosRedSalud();
        swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
      });
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarRedSalud();
  };

  close(): void {
    this.ngModal.dismissAll();
  }
}
