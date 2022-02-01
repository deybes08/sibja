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
  tipoMemorandum: TipoMemorandum;
  memorandums: Memorandum[];
  memorandum: Memorandum;
  tituloPanel: string = "MEMORAMDUMS";
  total: number;
  titulo: string;
  ruta: string;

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
    });
  }

  getMemorandums(tipoMemorandum) {
    this.memorandumService.getMemorandumByTipoMemorandum(0, tipoMemorandum.idTipoMemorandum, this.filePersonal.idFilePersonal)
      .pipe(
        tap(response => {
          (response.content as Memorandum[]).forEach(memorandum => {});
        })
      ).subscribe(response => {
        this.memorandums = response.content as Memorandum[];
        this.total = this.memorandums.length;
      });
  }

  create(): void {
    this.memorandum.tipoMemorandum = this.tipoMemorandum;
    this.memorandum.condicionLaboral = this.condicionLaboral;
    this.memorandum.empleado = this.empleado;
    
    this.memorandumService.createMemorandum(this.memorandum)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getMemorandums(this.tipoMemorandum);
      swal.fire('Nuevo Registro', `<b>${response.memorandum.nroMemoraundum}</b> : ${response.mensaje}`, 'success');
    });
  }

  amMemorandum(memorandum, tipoMemorandum, am) {
    this.tipoMemorandum = tipoMemorandum;
    this.memorandum = memorandum;
    this.ngModal.open(am, this.modalOptions);
    this.titulo = 'Nuevo Registro';
    this.memorandum = new Memorandum();
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
