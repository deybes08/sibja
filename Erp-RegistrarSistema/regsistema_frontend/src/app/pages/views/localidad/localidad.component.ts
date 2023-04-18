import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Departamento } from '../../../entities/deparatmento';
import { Localidad } from '../../../entities/localidad';
import { Municipio } from '../../../entities/municipio';
import { Provincia } from '../../../entities/provincia';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { LocalidadService } from './localidad.service';

@Component({
  selector: 'app-localidad',
  templateUrl: './localidad.component.html',
  styles: []
})
export class LocalidadComponent implements OnInit {

  tituloPanel: string;
  total: number;
  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  localidades: Localidad[];
  localidad: Localidad;
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
  estadoBoton: boolean = true;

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

  constructor(private localidadService: LocalidadService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute
    , private departamentoService: DepartamentoService
    , private provinciaService: ProvinciaService
    , private municipioService: MunicipioService
    , private paginadorService: PaginadorService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina localidad';
    this.buscar = '';

    this.getAllDepartamentosActivos();
    //this.getAllLocalidad();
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
    this.localidades = [];
    this.provinciaService.getAllProvinciasActivos(departamento)
    .subscribe((response) => {
      this.provincias = response;
    });
  }
  getAllMunicipiosByProvinciaActivos(provincia) {
    this.municipios = [];
    this.localidades = [];
    this.municipioService.getAllMunicipiosActivos(provincia)
    .subscribe((response) => {
      this.municipios = response;
    });
  }
  getAllLocalidad(municipio) {
      this.localidadService.getAllLocalidades(
        this.pagina,this.buscar == '' ? '*' : this.buscar, municipio)
      .pipe(
        tap(response => {
          (response.content as Localidad[]).forEach(localidad => {});
        })
      ).subscribe(response => {
        this.localidades = response.content as Localidad[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amLocalidad (localidad, am) {
    this.ngModal.open(am, this.modalOptions);
    if (localidad !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.localidad = localidad;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.localidad = new Localidad();
      this.localidad.municipio = this.municipio;
      console.log(this.localidad);
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.localidad.estado = true;
      this.localidadService.createLocalidad(this.localidad)
      .subscribe((response) => {
        this.getAllLocalidad(this.municipio);
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.localidad.descripcion}</b> : ${response.mensaje}`,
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
    this.localidadService.updateLocalidad(this.localidad)
    .subscribe((response) => {
      this.close();
      this.getAllLocalidad(this.municipio);
      swal.fire('Actualizacion', `<b>Localidad</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(localidad) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De dar de Baja!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        localidad.estado = false;
        this.localidadService.updateLocalidad(localidad)
        .subscribe((response) => {
          this.getAllLocalidad(this.municipio);
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(localidad) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        localidad.estado = true;
        this.localidadService.updateLocalidad(localidad)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllLocalidad(this.municipio);
        })
      }
    });
  }


  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllLocalidad(this.municipio);
  }

  close() {
    this.getAllLocalidad(this.municipio);
    this.ngModal.dismissAll();
  }
}
