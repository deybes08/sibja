import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { PermisoEspecial } from '../../../entities/PermisoEspecial';
import { PermisoEspecialService } from './permisoEspecial.service'; 
import { CronogramaReposicionPermisoService } from './cronogramaReposicionPermiso.service'; 
import { fecha } from '../../../config/constantes';
import { PermisoHora } from '../../../entities/PermisoHora';
import { CronogramaReposicionPermiso } from '../../../entities/CronogramaReposicionPermiso';

@Component({
  selector: 'app-listar-permisos',
  templateUrl: './listar-permisos.component.html'
})
export class ListarPermisosComponent implements OnInit {
  tituloPanelLeft: string = "PERMISOS PENDIENTES";
  tituloPanelRight: string = "PERMISOS REVISADOS";
  permisosPendientes: PermisoEspecial;
  permisosEnviados: PermisoEspecial;
  permisosAtendidos: PermisoEspecial;
  mes: Number;
  modalOptions: NgbModalOptions;
  tituloModalNuevo: string;
  nuevo: Boolean;
  fechaMinima: string;
  horaMinima: Number;
  valorHoraPermisoModal:Number;
  valorFechaInicioModal:string;
  tituloModalCronograma: string;
  permisoHabilitado:Boolean;
  permisoHabilitadoAtendidos:Boolean;
  permisoElegido: PermisoEspecial;
  permisosCronograma: CronogramaReposicionPermiso;
  idJustificacionCronograma:number;
  valorHoraPermisoCronograma:Number;
  valorFechaInicioCronograma:string;

  constructor(
    private router: Router,
    private permisoEspecialService: PermisoEspecialService,
    private cronogramaReposicionPermisoService: CronogramaReposicionPermisoService,
    private ngModal: NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    let fec = new Date();
    this.mes = fec.getMonth() + 1; 
    this.getAllPermisoEspecial(this.mes);
    this.getAllPermisoEspecialAtendidos();
    this.fechaMinima = fecha(new Date(Date.now()+1));
    this.horaMinima= 1;
    this.valorHoraPermisoModal= 1;
    this.valorFechaInicioModal= fecha(new Date(Date.now()+1));   
    this.permisoHabilitado = false;
    this.permisoHabilitadoAtendidos= false;
  }

  getAllPermisoEspecial(mes) {
    this.permisoEspecialService.getAllPermisoEspecial(mes).subscribe((response) => {
      this.permisosPendientes = response.content;
      console.log('total   '+response.totalElements); 
      let sumaHoras = 0;
      for (let i = 0; i < response.totalElements; i++) {
        const fila = response.content[i].cantidadHoras;
        sumaHoras+=fila;
        console.log('total fila:  '+fila);      
      }
      
      if(sumaHoras < 8 ){
        this.permisoHabilitado = true;
      }else{
        this.permisoHabilitado = false;
      }
    });
  }


  getAllPermisoEspecialAtendidos() {
    this.permisoEspecialService.getAllPermisoEspecialAtendidos().subscribe((response) => {
      this.permisosAtendidos = response;
      let v = Object.keys(this.permisosAtendidos).length;        
      if(v > 0 ){
        this.permisoHabilitadoAtendidos = false;
      }else{
        this.permisoHabilitadoAtendidos = true;
      }

    });
  }

  amPermiso(permiso: PermisoEspecial, am) {
    this.ngModal.open(am, this.modalOptions);    
    this.tituloModalNuevo = 'Nueva Solicitud de Permiso';
    this.nuevo = false;    
  }

  close(): void {
    this.ngModal.dismissAll();
    this.getAllPermisoEspecial(this.mes);
  }

  guardarPermiso() {
    let dataEnviar = { 
      fechaInicio: this.valorFechaInicioModal,
      fechaTermino: this.valorFechaInicioModal,      
      cantidadHoras : this.valorHoraPermisoModal 
    }
    this.permisoEspecialService.createPermisoEspecial(dataEnviar).subscribe((data) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Permiso</b>: Se registró correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.ngModal.dismissAll();
        this.getAllPermisoEspecial(this.mes);
      });
    });
  }

  editarPendiente(item){

  }

  borrarPendiente(item) {
    swal.fire({
      title: 'Estás seguro?',
      text: 'Anulará el registro!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, anular!'
    })
    .then((result) => {
      if (result.value) {
        this.permisoEspecialService.deletePermisoEspecial(item).subscribe((response) => {   
          this.getAllPermisoEspecial(this.mes);
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  imprimir(item){

  }

  getAllCronogramaReposicionPermiso(id) {
    this.cronogramaReposicionPermisoService.getAllCronograma(id).subscribe((response) => {
      this.permisosCronograma = response;
      
    });
  }

  cronograma(permiso: PermisoEspecial, cronogramaModal){
    this.ngModal.open(cronogramaModal, this.modalOptions);   
    console.log(permiso); 
    this.permisoElegido = permiso;
    this.valorFechaInicioCronograma = (this.permisoElegido.fechaInicio).toString();
    this.valorHoraPermisoCronograma = 1;
    this.tituloModalCronograma= `Cronograma de Reposición de Permisos`; 
    this.idJustificacionCronograma = permiso.idJustificacion;
    this.getAllCronogramaReposicionPermiso(this.idJustificacionCronograma);
  }

  closeCronograma(): void {
    this.ngModal.dismissAll();
    this.getAllPermisoEspecial(this.mes);
    this.idJustificacionCronograma = 0;
  }

  borrarDetalleCronograma(item){
    swal.fire({
      title: 'Estás seguro?',
      text: 'Anulará el registro!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, anular!'
    })
    .then((result) => {
      if (result.value) {
        this.cronogramaReposicionPermisoService.deleteCronogramaReposicion(item).subscribe((response) => {   
          this.getAllCronogramaReposicionPermiso(this.idJustificacionCronograma);
          swal.fire('ANULADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  guardarCronograma(){ 
    let dataEnviar = { 
      permisoEspecial : {
          idJustificacion: this.idJustificacionCronograma,
          fechaInicio: this.valorFechaInicioCronograma,
          fechaTermino: this.valorFechaInicioCronograma
      },
      fecha : this.valorFechaInicioCronograma,
      cantidadHora : this.valorHoraPermisoCronograma 
    }
    this.cronogramaReposicionPermisoService.createCronograma(dataEnviar).subscribe((data) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Crnograma</b>: Se registró correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.getAllCronogramaReposicionPermiso(this.idJustificacionCronograma);
      });
    });
  }

}
