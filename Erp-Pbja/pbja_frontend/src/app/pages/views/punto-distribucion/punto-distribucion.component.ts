import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/Municipio';
import { Provincia } from '../../../entities/Provincia';
import { PuntoDistribucionSedem } from '../../../entities/PuntoDistribucionSedem';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { PuntoDistribucionService } from './punto-distribucion.service';
import swal from 'sweetalert2';
import { TipoPuntoDistribucion } from '../../../entities/tipo-punto-distribucion';
import { TipoPuntoDistribucionService } from '../tipo-punto-distribucion/tipo-punto-distribucion.service';

@Component({
  selector: 'app-punto-distribucion',
  templateUrl: './punto-distribucion.component.html'
})
export class PuntoDistribucionComponent implements OnInit {

  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  puntosDistribucionSedem: PuntoDistribucionSedem[];
  puntoDistribucionSedem: PuntoDistribucionSedem;
  tipoPuntoDistribuciones: TipoPuntoDistribucion[];
  tipoPuntoDistribucion: TipoPuntoDistribucion;
  
  tituloPanel: string = 'PUNTOS DE DISTRIBUCION';
  verComboProvincia: Boolean = true;
  verComboMunicipio: Boolean = true;
  total: number = 0;
  modalOptions: NgbModalOptions;
  titulo: string;
  nuevo: boolean = false;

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
    private puntoDistribucionService: PuntoDistribucionService,
    private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
    private tipoPuntoDistribucionService: TipoPuntoDistribucionService,
    private ngModal:NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {

    this.getAllDepartamentosActivos();
    this.getTipoPuntoDistribuciones();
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

      if( this.provincias.length > 0 ){ 
        this.verComboProvincia = false;
      }
    });
  }

  getAllMunicipiosByProvinciasActivos() {
    this.validar('PROVINCIA');

    this.municipioService.getAllMunicipiosActivos(this.provincia)
    .subscribe((response) => {
      this.municipios = response;

      if( this.municipios.length > 0 ){
        this.verComboMunicipio = false;
      }
    });
  }

  validar(valor) {
    
    if( valor == 'DEPARTAMENTO' ) {
      this.puntosDistribucionSedem = [];
      this.provincias = [];
      this.municipios = [];
      this.provincia = undefined;
      this.municipio = undefined;
    }

    if( valor == 'PROVINCIA' ) {
      this.puntosDistribucionSedem = [];
      this.municipios = [];
      this.municipio = undefined;
    }
  }

  getPuntosDistribucionByMunicipio() {
    this.puntoDistribucionService.getPuntoDistribucionByMunicipio(
      this.pagina,
      this.municipio
    )
    .pipe(
      tap(response => {
        (response.content as PuntoDistribucionSedem[]).forEach(puntosDistribucion => {});
      })
    ).subscribe( response => {
      this.puntosDistribucionSedem = response.content as PuntoDistribucionSedem[];
      
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    })
  }

  amPuntoDistribucion(puntoDistribucionSedem, am){
    this.ngModal.open(am, this.modalOptions);    
    if (puntoDistribucionSedem !== undefined) {      
      this.titulo = `Edicion de Registro`;
      this.puntoDistribucionSedem = puntoDistribucionSedem;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro`;
      this.puntoDistribucionSedem = new PuntoDistribucionSedem();
      this.nuevo = true;
    }
  }

  create(): void {
    this.puntoDistribucionSedem.estado = true;
    this.puntoDistribucionSedem.municipio = this.municipio;
    this.puntoDistribucionService.createPuntoDistribucion(this.puntoDistribucionSedem)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Nuevo Piso', `<b>${response.puntoDistribucionSedem.nombre}</b> : ${response.mensaje}`, 'success');
      this.getPuntosDistribucionByMunicipio();
    });
  }

  update(): void {  
    this.puntoDistribucionService.updatePuntoDistribucion(this.puntoDistribucionSedem)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Piso', `<b>${response.puntoDistribucionSedem.nombre}</b> : ${response.mensaje}`, 'success');
      this.getPuntosDistribucionByMunicipio();
    });
  }

  getTipoPuntoDistribuciones() {
    this.tipoPuntoDistribucionService.getAllTipoPuntoDistribucion()
    .subscribe((response) => {
      this.tipoPuntoDistribuciones = response;
    });
  }

  darAlta(puntoDistribucion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        puntoDistribucion.estado = true;
        this.puntoDistribucionService.updatePuntoDistribucion(puntoDistribucion)
        .subscribe((response) => {
          this.getPuntosDistribucionByMunicipio();
          swal.fire('Exitoso!', `<b>Se dio de alta:</b> ${response.mensaje}`, 'success');
        });
      }
    });
  }

  darBaja(puntoDistribucion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        puntoDistribucion.estado = false; 
        this.puntoDistribucionService.updatePuntoDistribucion(puntoDistribucion)
        .subscribe((response) => {
          this.getPuntosDistribucionByMunicipio();
          swal.fire('Exitoso!', `<b>Se dio de baja:</b> ${response.mensaje}`, 'success');
        });
      }
    });
  }

  compararTipoPuntoDistribucion(o1: TipoPuntoDistribucion, o2: TipoPuntoDistribucion): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoPuntoDistribucion === o2.idTipoPuntoDistribucion;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
