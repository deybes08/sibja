import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { ConvenioSedem } from '../../../entities/convenioSedem';
import { Departamento } from '../../../entities/departamento';
import { DetallePaquete } from '../../../entities/detallePaquete';
import { Paquete } from '../../../entities/paquete';
import { PaqueteDepartamento } from '../../../entities/paqueteDepartamento';
import { Producto } from '../../../entities/producto';
import { TipoPaquete } from '../../../entities/tipoPaquete';
import { DepartamentoService } from '../departamento/departamento.service';
import { DetallePaqueteService } from '../detalle-paquete/detalle-paquete.service';
import { PaqueteService } from '../paquete/paquete.service';
import { PaqueteDepartamentoService } from './paquete-departamento.service';

@Component({
  selector: 'app-paquete-departamento',
  templateUrl: './paquete-departamento.component.html',
  styles: []
})
export class PaqueteDepartamentoComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  paqueteDepartamentos: PaqueteDepartamento[];
  paqueteDepartamento: PaqueteDepartamento;
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
  modalOptionsGrande: NgbModalOptions;
  estadoBoton: boolean = true;

  departamentos: Departamento[];
  departamento: Departamento;
  paquetes: Paquete[];
  paquete: Paquete;
  detallePaquetes: DetallePaquete[];
  detallePaquete: DetallePaquete;
  totalProductosAsignados: number = 0;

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

  constructor(private paqueteDepartamentoService: PaqueteDepartamentoService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute
    , private departamentoService: DepartamentoService
    , private paqueteService: PaqueteService
    , private detallePaqueteService: DetallePaqueteService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
    this.modalOptionsGrande = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina paquete departamento';
    this.buscar = '';
    this.departamento = new Departamento();

    this.getAllDepartamentosActivos();
  }
  getAllPaqueteDepartamento() {
      this.paqueteDepartamentoService.getAllPaqueteDepartamentos(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as PaqueteDepartamento[]).forEach(paqueteDepartamento => {});
        })
      ).subscribe(response => {
        this.paqueteDepartamentos = response.content as PaqueteDepartamento[];
        this.paqueteDepartamentos = this.paqueteDepartamentos.filter(detallePaqueteItem => detallePaqueteItem.estado == true);
        this.total = response.totalElements;
        this.departamento = new Departamento();

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amPaqueteDepartamento (paqueteDepartamento, am) {
    this.paquetes = null;
    this.detallePaquetes = null;

    if (paqueteDepartamento !== undefined) {
      this.titulomodal = 'Edición De Registro';

      this.paqueteDepartamento = paqueteDepartamento;
      this.paquete = this.paqueteDepartamento.paquete;
      this.detallePaquete = new DetallePaquete();
      this.detallePaquete.paquete = this.paqueteDepartamento.paquete;
      this.nuevo = false;

      this.ngModal.open(am, this.modalOptionsGrande);
      this.getAllPaquetes(false, am);
    } else {
      this.titulomodal = 'Nuevo Registro';

      this.paqueteDepartamento = new PaqueteDepartamento();
      this.paqueteDepartamento.departamento = this.departamento;
      this.paqueteDepartamento.paquete = new Paquete();
      this.paqueteDepartamento.paquete.convenioSedem = new ConvenioSedem();
      this.paqueteDepartamento.paquete.tipoPaquete = new TipoPaquete();

      this.paquete = this.paqueteDepartamento.paquete;

      this.detallePaquete = new DetallePaquete();
      this.detallePaquete.paquete = this.paqueteDepartamento.paquete;
      this.detallePaquete.producto = new Producto();

      this.nuevo = true;

      this.getAllPaquetes(true, am);
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.paqueteDepartamento.estado = true;
      this.paqueteDepartamentoService.createPaqueteDepartamento(this.paqueteDepartamento)
      .subscribe((response) => {
        this.getAllListaPorDepartamentos(this.departamento);
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.paqueteDepartamento.paquete.descripcionPaquete}</b> : ${response.mensaje}`,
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
    console.log(this.paqueteDepartamento);
    this.paqueteDepartamentoService.updatePaqueteDepartamento(this.paqueteDepartamento)
    .subscribe((response) => {
      this.close();
      this.getAllListaPorDepartamentos(this.departamento);
      swal.fire('Actualizacion', `<b>Paquete Departamento</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(paqueteDepartamento) {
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
        paqueteDepartamento.estado = false;
        this.paqueteDepartamentoService.updatePaqueteDepartamento(paqueteDepartamento)
        .subscribe((response) => {
          this.getAllListaPorDepartamentos(this.departamento);
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(paqueteDepartamento) {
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
        paqueteDepartamento.estado = true;
        this.paqueteDepartamentoService.updatePaqueteDepartamento(paqueteDepartamento)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllListaPorDepartamentos(this.departamento);
        })
      }
    });
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
      this.departamento = this.departamentos[0];
      this.getAllListaPorDepartamentos(this.departamento);
    });
  }
  getAllListaPorDepartamentos(departamento) {
    this.paqueteDepartamentoService.getAllListaPorDepartamento(departamento.idDepartamento)
    .subscribe((response) => {
      this.paqueteDepartamentos = response.filter(paqueteDepartamentoItem => paqueteDepartamentoItem.estado == true);
      this.total = this.paqueteDepartamentos.length;
      this.buscar = '';
    });
  }


  getAllPaquetes(nuevoPaquete, am) {
    this.paqueteService.getAllPaquete()
    .subscribe((response) => {
      this.paquetes = response.filter(paqueteItem => paqueteItem.estadoPaquete == 'VIGENTE');

      if (nuevoPaquete){
        for (let i=0; i < this.paqueteDepartamentos.length; i++){
          this.paquetes = this.paquetes.filter(paqueteItem =>
            paqueteItem.idPaquete != this.paqueteDepartamentos[i].paquete.idPaquete
            );
        }
        this.paquete = this.paquetes[0];
        this.paqueteDepartamento.paquete = this.paquete;
      }
      else{
        for (let i=0; i < this.paqueteDepartamentos.length; i++){
          if(this.paquete.idPaquete != this.paqueteDepartamentos[i].paquete.idPaquete){
            this.paquetes = this.paquetes.filter(paqueteItem =>
              paqueteItem.idPaquete != this.paqueteDepartamentos[i].paquete.idPaquete
              );
          }
        }
      }
      if(this.paquetes.length > 0){
        this.ngModal.open(am, this.modalOptionsGrande);
        this.getAlldetallePaquetes(this.paquete, nuevoPaquete);
      }
      else{
        swal.fire('CUIDADO', `<b>Mensaje</b> : No existe un listado para la asignación`, 'warning');
      }
    });
  }

  getAlldetallePaquetes(paquete, nuevoPaquete){
    this.detallePaqueteService.getAllDetallePaquetes(paquete)
    .subscribe((response) => {
      this.detallePaquetes = response.filter(detallePaqueteItem => detallePaqueteItem.estado == true);
      this.totalProductosAsignados = this.detallePaquetes.length;
      if (nuevoPaquete == 0){
        this.detallePaquete = this.detallePaquetes[0];
      }
    });
  }


  compararpaquete(o1: Paquete, o2: Paquete): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPaquete === o2.idPaquete;
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllListaPorDepartamentos(this.departamento);
  }
  close() {
    this.getAllListaPorDepartamentos(this.departamento);
    this.ngModal.dismissAll();
  }

}
