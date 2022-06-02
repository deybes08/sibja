import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Departamento } from '../../../entities/deparatmento';
import { RedSalud } from '../../../entities/red-salud';
import { DepartamentoService } from '../departamento/departamento.service';
import { RedSaludService } from './red-salud.service';
import swal from 'sweetalert2';
import { CentroSalud } from '../../../entities/centro-salud';
import { Provincia } from '../../../entities/provincia';
import { Municipio } from '../../../entities/municipio';
import { ProvinciaService } from '../provincia/provincia.service';
import { MunicipioService } from '../municipio/municipio.service';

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

  titulo: string;
  nuevo: boolean;
  estadoBoton: boolean;
  verCmdProvincia: boolean;
  verCmdMunicipio: boolean;
  verTxtBuscar: boolean;

  modalOptions: NgbModalOptions;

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

  constructor(private departamentoService: DepartamentoService,
    private ngModal:NgbModal,
    private paginadorService: PaginadorService,
    private redSaludService: RedSaludService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService) {
      this.modalOptions = {
        backdrop: 'static',
        backdropClass: 'customBackdrop',
        keyboard: false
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

  getBuscarRedSalud() {

    if( this.departamento != null && this.provincia == null && this.municipio == null  ){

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

    if( this.departamento != null && this.provincia != null && this.municipio == null ){
      this.redSaludService.getByDescripcionAndDepartamentoProvincia(
        this.pagina,
        this.buscar == '' ? '*' : this.buscar,
        this.departamento,
        this.provincia
      )
      .pipe(
        tap(response => {
          (response.content as RedSalud[]).forEach(redSalud => {});
        })
      ).subscribe( response => {
        this.redesSalud = response.content as RedSalud[];

        this.total = response.totalElements;
  
        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      })
    }

    if( this.departamento != null && this.provincia != null && this.municipio != null ){
      this.redSaludService.getByDescripcionAndDepartamentoProvinciaMunicipio(
        this.pagina,
        this.buscar == '' ? '*' : this.buscar,
        this.departamento,
        this.provincia,
        this.municipio
      )
      .pipe(
        tap(response => {
          (response.content as RedSalud[]).forEach(redSalud => {});
        })
      ).subscribe( response => {
        this.redesSalud = response.content as RedSalud[];
        
        this.total = response.totalElements;
  
        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      })
    }

  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.redSalud.estado = true;
      this.redSalud.municipio = this.municipio;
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
    this.getBuscarRedSalud();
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

    this.getBuscarRedSalud();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarRedSalud();
  };

  close(): void {
    this.ngModal.dismissAll();
  }
}
