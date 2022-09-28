import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import * as L from 'leaflet';
import { icon, latLng, Map, MapOptions, Marker, tileLayer } from 'leaflet';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { AsignacionRedsaludCentrosalud } from '../../../entities/AsignacionRedsaludCentrosalud';
import { CentroSalud } from '../../../entities/centro-salud';
import { Departamento } from '../../../entities/deparatmento';
import { Municipio } from '../../../entities/municipio';
import { Provincia } from '../../../entities/provincia';
import { RedSalud } from '../../../entities/red-salud';
import { AsignacionRedsaludCentrosaludService } from '../asignacion-redsalud-centrosalud/asignacion-redsalud-centrosalud.service';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { RedSaludService } from '../red-salud/red-salud.service';
import { CentroSaludService } from './centro-salud.service';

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
  latitudDepartamento: string;
  longitudDepartamento: string;
  zoomMapaDepartamento: number;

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
  asignacionesRedsaludCentrosalud: AsignacionRedsaludCentrosalud[];
  asignacionRedsaludCentrosalud: AsignacionRedsaludCentrosalud;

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

  /* Opciones de Mapa */
  map: Map;
  mapOptions: MapOptions;
  marcador:Marker = new Marker([0,0]);
  /* Fin opciones de Mapa */

  constructor(private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService, 
    private municipioService: MunicipioService,
    private ngModal:NgbModal,
    private centroSaludService: CentroSaludService,
    private redSaludService: RedSaludService,
    private asignacionRedsaludCentrosaludService: AsignacionRedsaludCentrosaludService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false,
        size: 'xl'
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
    this.verCmdProvincia = false;
    this.verCmdMunicipio = false;
    this.verTxtBuscar = false;
    this.buscar = '';

    this.getAllDepartamentosActivos();
  }

  initializeMapOptions() {
    this.mapOptions = {
      center: latLng(this.latitudDepartamento, this.longitudDepartamento),
      zoom: this.zoomMapaDepartamento,
      layers: [
        tileLayer(
          'http://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png',
          {
            maxZoom: 18,
            attribution: 'Map data © OpenStreetMap contributors'
          })
      ],
    };
  }

  onMapReady(map: Map) {
    this.map = map;
  }

  onClickMap(map) {
    let latlong = map.latlng;
    this.centroSalud.latitud = latlong.lat;
    this.centroSalud.longitud = latlong.lng;
    console.log('latitud:', this.centroSalud.latitud);
    console.log('longitud:', this.centroSalud.longitud);
    this.addMarker(latlong.lat, latlong.lng);
  }

  addMarker(latitud, longitud) {
    this.marcador.remove();
    this.marcador = new Marker([latitud, longitud])
      .setIcon(
        icon({
          iconSize: [25, 41],
          iconAnchor: [13, 41],
          iconUrl: environment.recurso + 'img/icon/marker-icon.png'
        }));
    this.marcador.addTo(this.map);
    this.map.panTo(new L.LatLng(parseFloat(latitud), parseFloat(longitud)));
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getRedesNoAsignados() {

    this.redesSalud = [];
    this.redSalud = null;
    
    this.redSaludService.getAllRedesSaludNoAsignados(this.departamento, this.centroSalud)
    .subscribe((response) => {
      this.redesSalud = response;
    });
  }

  getAllProvinciasByDepartamentoActivos(departamento) {
    this.validar('DEPARTAMENTO');
    this.latitudDepartamento = departamento.latitud;
    this.longitudDepartamento = departamento.longitud;
    this.zoomMapaDepartamento = departamento.zoom;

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

  getBuscarCentroSalud() { 

    this.verTxtBuscar = true;

    this.centroSaludService.getByDescripcionAndMunicipio(
    this.municipio.idMunicipio,
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as CentroSalud[]).forEach(
          (centrosSalud) => {}
        );
      })
    )
    .subscribe((response) => {
      this.centrosSalud = response.content as CentroSalud[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amCentroSalud(centroSalud, am){
    this.initializeMapOptions();
    this.ngModal.open(am, this.modalOptions);    
    if (centroSalud !== undefined) { 
      setTimeout(()=>{
        this.addMarker(this.centroSalud.latitud, this.centroSalud.longitud);
      }, 500 );      
      this.titulo = `Edicion Registro - ${this.municipio.descripcion}`;
      this.centroSalud = centroSalud;centroSalud
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro - ${this.municipio.descripcion}`;
      this.centroSalud = new CentroSalud();
      this.nuevo = true;
    }
  }

  asignacionRed(asig, centroSalud){

    this.centroSalud = centroSalud;
    console.log('CentroSalud:', this.centroSalud);
    console.log('Municipio:', this.municipio);

    this.ngModal.open(asig, this.modalOptionsAsignacion); 
    this.titulo = `Asignación de red de salud al centro de salud: ${this.centroSalud.nombreCentroSalud}`;

    this.getRedesNoAsignados();
    this.getRedSaludAsignados();
    this.getExisteRegistroAsignacion();
  }

  getRedSaludAsignados() {
    this.asignacionRedsaludCentrosaludService.getAllRedesAsignadosCentroSalud(this.centroSalud)
    .subscribe((response) => {
      this.asignacionesRedsaludCentrosalud = response;
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      if(this.centroSalud.latitud == null || this.centroSalud.longitud == null) {
        swal.fire('Alerta', `<b>Debe</b> : Seleccionar hubicacion en el mapa`, 'warning');
      }else{
        this.estadoBoton = false;
        this.centroSalud.municipio = this.municipio;
        this.centroSalud.estado = true;
        this.centroSaludService.createCentroSalud(this.centroSalud)
        .subscribe((response) => {
          this.close();
          this.getBuscarCentroSalud();
          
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
  }

  update(): void {
    this.centroSaludService.updateCentroSalud(this.centroSalud)
    .subscribe((response) => {
      this.close();
      this.getBuscarCentroSalud();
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
          this.getBuscarCentroSalud();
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
          this.getBuscarCentroSalud();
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
          this.getBuscarCentroSalud();
          swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  getExisteRegistroAsignacion() {
    this.asignacionRedsaludCentrosaludService.getRegistroActivoByCentroSalud(this.centroSalud)
    .subscribe((response) => {
      this.asignacionRedsaludCentrosalud = response;
    });
  }

  createAsignacion() {

    if( this.asignacionRedsaludCentrosalud == null ){

      this.asignacionRedsaludCentrosalud = new AsignacionRedsaludCentrosalud;
      
      this.asignacionRedsaludCentrosalud.estado = true;
      this.asignacionRedsaludCentrosalud.centroSalud = this.centroSalud;
      this.asignacionRedsaludCentrosalud.redSalud = this.redSalud;
      
      this.asignacionRedsaludCentrosaludService.createAsignacionRedsaludCentrosalud(this.asignacionRedsaludCentrosalud)
      .subscribe((response) => {
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${this.redSalud.nombreRedSalud}</b> fue agregado exitosamente: ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });

        this.getRedesNoAsignados();
        this.getRedSaludAsignados();
      });
    } else {
      swal.fire('ALERTA!', `El centro de salud: ${this.centroSalud.nombreCentroSalud} tiene una asignación de Red de Salud activa.`, 'warning');
    }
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

  darBajaAsignacion(asignacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de baja la asignación de Red de Salud: ${asignacion.redSalud.nombreRedSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        asignacion.estado = false;
        this.asignacionRedsaludCentrosaludService.updateAsignacionRedsaludCentrosalud(asignacion)
        .subscribe((response) => {
          this.getRedSaludAsignados();
          swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
          this.getExisteRegistroAsignacion();
        });
      }
    });
  }

  darAltaAsignacion(asignacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de alta la asignación de Red de Salud: ${asignacion.redSalud.nombreRedSalud}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if ( result.value && this.asignacionRedsaludCentrosalud == null ) {
        asignacion.estado = true;
        this.asignacionRedsaludCentrosaludService.updateAsignacionRedsaludCentrosalud(asignacion)
        .subscribe((response) => {
          this.getRedSaludAsignados();
          swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
        });
      } else {
        swal.fire('ALERTA!', `No es posible dar de alta por que ya existe una Red de Salud activa`, 'warning');
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarCentroSalud();
  };
}
