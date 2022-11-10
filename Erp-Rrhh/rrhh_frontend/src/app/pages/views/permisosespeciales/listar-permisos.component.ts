import { Component, OnInit } from '@angular/core';
import {NgbCalendar, NgbDate, NgbDatepickerConfig, NgbDateStruct, NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { PermisoEspecial } from '../../../entities/PermisoEspecial';
import { PermisoEspecialService } from './permisoEspecial.service'; 
import { CronogramaReposicionPermisoService } from './cronogramaReposicionPermiso.service'; 
import { fecha, formatdatepicker } from '../../../config/constantes';
import { CronogramaReposicionPermiso } from '../../../entities/CronogramaReposicionPermiso';
import {desabilitarFechas, getCongiguracionCalendario, getDiaSemana, getFechaInicio} from '../kardexlicencias/calculos';
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';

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
  modalOptionsReporte: NgbModalOptions;
  tituloModalNuevo: string;
  fechaMinima: string;
  horaMinima: Number;
  valorHoraPermisoModal:Number;
  valorFechaInicioModal:NgbDateStruct;
  tituloModalCronograma: string;
  permisoHabilitado:Boolean;
  permisoHabilitadoAtendidos:Boolean;
  permisoElegido: PermisoEspecial;
  permisosCronograma: CronogramaReposicionPermiso;
  idJustificacionCronograma:number;
  valorHoraPermisoCronograma:Number;
  valorFechaInicioCronograma:NgbDateStruct;
  totalPermisosPendientes:number;
  sumaHorasPermiso: number;
  horasValidasPermiso: Boolean;
  totalHorasCronograma:Number;
  horasValidasCronograma: Boolean;
  crnogramaCompletado:Boolean;
  isDisabledPermiso;
  isDisabledCronograma;
  dateSelect: NgbDateStruct;
  minDateCronograma: NgbDateStruct;
  permisoElegidoCite: PermisoEspecial;
  tituloModalCite: string; 
  valorCite: string;
  hr: string;
  reporteUrl:string;
  cargando: boolean;
  meses: any;

  constructor(
    private permisoEspecialService: PermisoEspecialService,
    private cronogramaReposicionPermisoService: CronogramaReposicionPermisoService,
    private ngModal: NgbModal,
    private calendar: NgbCalendar,
    private config: NgbDatepickerConfig
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
    config.outsideDays = 'hidden'; // se ocultan los días que no pertenencen al mes
    const hoy = new Date();
    this.dateSelect = new NgbDate(hoy.getFullYear(), hoy.getMonth() + 1, hoy.getDate() + 1);
    config.minDate = { year: hoy.getFullYear(), month: hoy.getMonth() + 1, day: hoy.getDay() };
  }

  ngOnInit() {
    let fec = new Date();
    this.mes = fec.getMonth() + 1; 
    this.getAllPermisoEspecial(this.mes);
    this.getAllPermisoEspecialAtendidos();
    this.fechaMinima = fecha(new Date(Date.now()+1));
    this.horaMinima= 1;
    this.valorHoraPermisoModal= 1;  
    this.permisoHabilitado = false;
    this.permisoHabilitadoAtendidos= false;
    this.totalPermisosPendientes=0;
    this.horasValidasPermiso=true;
    this.totalHorasCronograma=0;
    this.horasValidasCronograma= true;    
    this.reporteUrl = '';
    this.validarMesActual();
  }

  getAllPermisoEspecial(mes) {
    this.permisoEspecialService.getAllPermisoEspecial(mes).subscribe((response) => {
      this.permisosPendientes = response.content;
      this.totalPermisosPendientes = response.totalElements;
      this.sumaHorasPermiso = 0;

      for (let i = 0; i < response.totalElements; i++) {       
        const fila = response.content[i];
        if(fila.estadoJustificacion!== "NO AUTORIZADO"){
          this.sumaHorasPermiso+=fila.cantidadHoras;   
        }          
      }   

      if(this.sumaHorasPermiso < 8 ){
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
    this.tituloModalNuevo = `Nueva Solicitud de Permiso | Horas Disponibles: ${8-Number(this.sumaHorasPermiso)}`;
    this.validarFecheroPermiso();
  }

  close(): void {
    this.ngModal.dismissAll();
    this.getAllPermisoEspecial(this.mes);
  }

  guardarPermiso() {
    const fechaIni: Date = this.valorFechaInicioModal ? new Date(Date.parse(formatdatepicker(this.valorFechaInicioModal))) : undefined;
    let dataEnviar = { 
      fechaInicio: fechaIni,
      fechaTermino: fechaIni,      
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

  visualizarReporte() {   
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte); 
  }

  imprimir(item, reporteModal){
    this.ngModal.open(reporteModal, this.modalOptionsReporte);
    this.cargando = true;
    this.permisoEspecialService.getReportePermisoEspecial(item.idJustificacion).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });

  }

  closeReporte(): void {
    this.ngModal.dismissAll();

  }

  getAllCronogramaReposicionPermiso(id) {
    this.cronogramaReposicionPermisoService.getAllCronograma(id).subscribe((response) => {
      this.permisosCronograma = response;
      this.totalHorasCronograma=0;      
      for (let i = 0; i < response.length; i++) {
        const fila = response[i]; 
        this.totalHorasCronograma+=fila.cantidadHora;
      }
      if(this.totalHorasCronograma == this.permisoElegido.cantidadHoras){
        this.crnogramaCompletado= true;
      }else{
        this.crnogramaCompletado= false;
      }     

    });
  }

  cronograma(permiso: PermisoEspecial, cronogramaModal){
    this.ngModal.open(cronogramaModal, this.modalOptions); 
    this.permisoElegido = permiso;
    this.crnogramaCompletado= this.permisoElegido.completado;
    this.valorHoraPermisoCronograma = 1;
    this.tituloModalCronograma= `Cronograma de Reposición de Permisos`; 
    this.idJustificacionCronograma = permiso.idJustificacion;
      
    this.valorFechaInicioCronograma = this.calcularFechaInicial(permiso.fechaInicio);

    this.getAllCronogramaReposicionPermiso(this.idJustificacionCronograma);
    this.validarFecheroCronograma(permiso.fechaInicio);
  }

  closeCronograma(): void {
    this.ngModal.dismissAll();
    this.getAllPermisoEspecial(this.mes);
    this.idJustificacionCronograma = 0;
  }

  guardarCronograma(){ 
    const fechaIni: Date = this.valorFechaInicioCronograma ? new Date(Date.parse(formatdatepicker(this.valorFechaInicioCronograma))) : undefined;
    fechaIni.setDate(fechaIni.getDate() + 1);
    let dataEnviar = { 
      permisoEspecial : {
          idJustificacion: this.idJustificacionCronograma,
          fechaInicio: fechaIni,
          fechaTermino: fechaIni
      },
      fecha : fechaIni,
      cantidadHora : this.valorHoraPermisoCronograma 
    }
    this.cronogramaReposicionPermisoService.createCronograma(dataEnviar).subscribe((data) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Cronograma</b>: Se registró correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.getAllCronogramaReposicionPermiso(this.idJustificacionCronograma);
      });
    });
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

  verificarHoras(horas, total){
    if(horas <= (8-Number(total))){
      this.horasValidasPermiso = true;
    }else{
      this.horasValidasPermiso= false;
    }    
  }

  verificarHorasCronograma(horas, total){
    let actual = Number(this.permisoElegido.cantidadHoras) - total;
    if(horas <= actual ){
      this.horasValidasCronograma = true;
    }else{
      this.horasValidasCronograma= false;
    }    
  }

  validarFecheroPermiso(){
    this.isDisabledPermiso = desabilitarFechas((date: NgbDate) => {
      // deshabilita los fines de semana, los dias anteriores a la fecha actual solo del mes actual
      return this.calendar.getWeekday(date) >= 6
        || date.day < this.dateSelect.day && date.month === this.dateSelect.month
        || date.month < this.dateSelect.month && date.year === this.valorFechaInicioModal.year;
    });
  }  

  validarFecheroCronograma(fechaInicio: Date){    
    const fn = { day: new Date(fechaInicio).getDay(), month: new Date(fechaInicio).getMonth(), year: new Date(fechaInicio).getFullYear()};
    this.minDateCronograma = getCongiguracionCalendario(fn).minDate;
    
    this.isDisabledCronograma = desabilitarFechas((date: NgbDate) => {
      // deshabilita los fines de semana, los dias anteriores a la fecha actual solo del mes actual
      return this.calendar.getWeekday(date) >= 6
        || date.day < this.dateSelect.day && date.month === this.dateSelect.month
        || date.month < this.dateSelect.month && date.year === this.valorFechaInicioCronograma.year;
    });
  }
  
  cite(permiso: PermisoEspecial, citeModal){
    this.ngModal.open(citeModal, this.modalOptions); 
    this.permisoElegidoCite = permiso;
    this.hr= this.permisoElegidoCite.hr;
    this.valorCite= this.permisoElegidoCite.cite;
    this.tituloModalCite= `Actualización de HR y CITE`; 
  }

  closeCite(): void {
    this.ngModal.dismissAll();
    this.getAllPermisoEspecial(this.mes);
  }

  guardarCite(){
    let dataEnviar = {
      hr: this.hr,
      cite: this.valorCite      
    }
    this.permisoEspecialService.updatePermiso(dataEnviar, this.permisoElegidoCite.idJustificacion).subscribe((data) => {
      swal.fire({
        title: 'Registro Actualizado',
        html: `<b>La información</b>: Se registró correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.ngModal.dismissAll();
        this.getAllPermisoEspecial(this.mes);
      });
    });
  }

  calcularFechaInicial(fecha: Date){
    let valor = { day: new Date(fecha).getDate()+2, month: new Date(fecha).getMonth()+1, year: new Date(fecha).getFullYear() }; 
    return valor;    
  }

  validarMesActual(){
    this.meses = [];  
    let catalogoMes = [
      {id:1, valor:'ENERO'},
      {id:2, valor:'FEBRERO'},
      {id:3, valor:'MARZO'},
      {id:4, valor:'ABRIL'},
      {id:5, valor:'MAYO'},
      {id:6, valor:'JUNIO'},
      {id:7, valor:'JULIO'},
      {id:8, valor:'AGOSTO'},
      {id:9, valor:'SEPTIEMBRE'},
      {id:10, valor:'OCTUBRE'},
      {id:11, valor:'NOVIEMBRE'},
      {id:12, valor:'DICIEMBRE'},
    ];

    for (let i = 0; i < catalogoMes.length; i++) {
      if(this.mes==12){
        if(this.mes===(i+1) || i==0){
          const fila = catalogoMes[i];
          this.meses.push(fila);
        }
      }else{
        if(this.mes===(i+1) || this.mes===(i)){
          const fila = catalogoMes[i];
          this.meses.push(fila);
        }
      }
    }  
  }


}
