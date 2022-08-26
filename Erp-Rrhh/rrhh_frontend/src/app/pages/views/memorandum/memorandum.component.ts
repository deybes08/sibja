import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Memorandum } from '../../../entities/memorandum';
import { TipoMemorandum } from '../../../entities/tipomemorandum';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { TipomemorandumService } from '../tipomemorandum/tipomemorandum.service';
import { MemorandumService } from './memorandum.service';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';

@Component({
  selector: 'app-memorandum',
  templateUrl: './memorandum.component.html'
})
export class MemorandumComponent implements OnInit {

  empleado: Empleado = new Empleado;
  modalOptions: NgbModalOptions;
  filePersonal: FilePersonal;
  condicionLaboral: CondicionLaboral;
  tipoMemorandums: TipoMemorandum[];
  tipoMemorandum: TipoMemorandum = new TipoMemorandum();
  memorandums: Memorandum[];
  memorandum: Memorandum;
  memorandumsDesignacion: MemorandumDesigancion[];
  memorandumDesignacion: MemorandumDesigancion;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;


  tituloPanel: string = "MEMORAMDUMS";
  total: number = 0;
  titulo: string;
  ruta: string;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  verMemorandumsDesignacion: Boolean = false;
  verMemorandums: Boolean = false;

  rutaImagen: string = `${environment.host}/api/uploads/img/`;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;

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

  constructor(private empleadoService: EmpleadoService, private activateRoute: ActivatedRoute,
    private condicionLaboralService: CondicionlaboralService, private tipoMemorandumService: TipomemorandumService,
    private memorandumService: MemorandumService, private ngModal:NgbModal) {
      this.modalOptions= {
        backdrop: 'static',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };
    }

  ngOnInit() {
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
      }
    );

    this.getAllTipoMemorandums();

    this.ruta = '/filepersonal';
    this.buscar = '';
  }

  getAllTipoMemorandums() {
    this.tipoMemorandumService.getAllTipoMemorandum()
    .subscribe((response) => {
      this.tipoMemorandums = response;
    });
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getCondicionLaboral();
      });
    });
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if( this.condicionLaboral !== null ) {
        if( this.condicionLaboral.tipo == 'CONTRATO') {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
          .subscribe((response) => {
            this.contratoInformacion = response;
            this.verContrato = true;
            this.verItem = false;
            this.verInactivo = false; 
          });
        } else {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
          .subscribe((response) => {
            this.plantaInformacion = response;

            this.condicionLaboralService.getDetalleOrganigramaById(this.plantaInformacion.organigramaDetalle.idorganigramadetalle)
            .subscribe((response) => {
              this.itemInformacion = response;
              this.verContrato = false;
              this.verItem = true;
              this.verInactivo = false;
            });
          });
        }
      } else {
        this.verContrato = false;
        this.verItem = false;
        this.verInactivo = true;
      }
    });
  }

  getTipoListaMemorandums() {
    if( this.tipoMemorandum.idTipoMemorandum == 1 ) {
      this.getMemorandumsDesignacion();
    } else {
      this.getMemorandums();
    }
  }

  getMemorandums() {
    this.memorandumService.getMemorandumByTipoMemorandum(
      this.pagina, 
      this.tipoMemorandum.idTipoMemorandum, 
      this.filePersonal.idFilePersonal,
      this.buscar == '' ? '*' : this.buscar,
      )
      .pipe(
        tap(response => {
          (response.content as Memorandum[]).forEach(memorandum => {});
        })
      ).subscribe(response => {
        this.memorandums = response.content as Memorandum[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;

        this.verMemorandums = true;
        this.verMemorandumsDesignacion = false;
      });
  }

  getMemorandumsDesignacion() {
    this.memorandumService.getMemorandumDesignacionByTipoMemorandum(
      this.pagina, 
      this.tipoMemorandum.idTipoMemorandum, 
      this.filePersonal.idFilePersonal,
      this.buscar == '' ? '*' : this.buscar,
      )
      .pipe(
        tap(response => {
          (response.content as MemorandumDesigancion[]).forEach(memorandumDesignacion => {});
        })
      ).subscribe(response => {
        this.memorandumsDesignacion = response.content as MemorandumDesigancion[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;

        this.verMemorandums = false;
        this.verMemorandumsDesignacion = true;
      });
  }

  create(): void {
    this.memorandum.tipoMemorandum = this.tipoMemorandum;
    this.memorandum.condicionLaboral = this.condicionLaboral;
    this.memorandum.empleado = this.empleado;
    
    this.memorandumService.createMemorandum(this.memorandum)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getMemorandums();
      swal.fire('Nuevo Registro', `<b>${response.memorandum.nroMemoraundum}</b> : ${response.mensaje}`, 'success');
    });
  }

  amMemorandum(memorandum, tipoMemorandum, am) {
    if ( this.condicionLaboral !== null ) {
      this.tipoMemorandum = tipoMemorandum;
      this.memorandum = memorandum;
      this.ngModal.open(am, this.modalOptions);
      this.titulo = 'Nuevo Registro';
      this.memorandum = new Memorandum();
    } else {
      swal.fire('Alerta', `<b>No puede realizar un registro, por que no tiene un Item o contrato VIGENTE</b>`, 'warning');
    }
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getMemorandums();
  };

  close(): void {
    this.ngModal.dismissAll();
  }
}
