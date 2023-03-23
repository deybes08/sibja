import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { tap } from 'rxjs/operators';
import { KardexAsistencia } from '../../../entities/kardexasistencia';
import { LoginService } from '../login/login.service';
import { KardexpersonalService } from './kardexpersonal.service';
import swal from 'sweetalert2';
import { Time } from '@angular/common';

@Component({
  selector: 'app-kardexpersonal',
  templateUrl: './kardexpersonal.component.html',
  styles: []
})
export class KardexpersonalComponent implements OnInit {

  kardexAsistencias:      KardexAsistencia[];
  kardexAsistencia:       KardexAsistencia;
  total:                  number;
  tituloPanel:            string="KARDEX PERSONAL";
  loading:                boolean=false;
  codigo:                 number;
  fechaInicio:            Date;
  fechaFin:               Date;
  horaInicio:             Time;
  horaFin:                Time;

  constructor(private kardexPersonalService: KardexpersonalService, private activateRoute: ActivatedRoute, private loginService: LoginService) { }

  ngOnInit() {
  }

  buscarAsistencia(codigo, fechaInicio, fechaFin, horaInicio, horaFin) {

    if(((codigo != null)  && codigo !=='') && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) 
    && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='')){
      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{        
        this.getKardexAsistenciaByCodigoAndFecha(codigo, fechaInicio, fechaFin);
        this.loading=true;
      }
    }

    if((codigo != null && codigo !== '') && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') 
    && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=''))){
      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{        
        this.getKardexAsistenciaByCodigoAndHora(codigo, horaInicio, horaFin);
        this.loading=true;
      }
    }

    if((codigo != null && codigo !== '') && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) 
    && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!==''))){
      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        if(horaInicio==null || horaInicio.length<5 || horaInicio == undefined ||horaFin==null || horaFin.length<5 || horaFin == undefined){
          swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
        }else{          
          this.getKardexAsistenciaByCodigoAndFechaAndHora(codigo, fechaInicio, fechaFin, horaInicio, horaFin);
          this.loading=true;
        }
      }
    }

    if((codigo == null || codigo ==='') && ((fechaInicio!=null && fechaInicio!=='' ) || (fechaFin!=null && fechaFin!=='')) 
    && (horaInicio==null || horaInicio==='' ) && (horaFin==null || horaFin==='' )){      
      if(fechaInicio==null || fechaInicio.length<10 || fechaInicio == undefined || fechaFin==null || fechaFin.length<10 || fechaFin == undefined){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{        
        this.getKardexAsistenciaByFecha(fechaInicio, fechaFin);
        this.loading=true;
      }
    }

    if((codigo == null || codigo === '' ) && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') 
    && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!='' ))){      
      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{        
        this.getKardexAsistenciaByHora(horaInicio, horaFin);
        this.loading=true;
      }
    }

    if((codigo != null && codigo !== '') && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') 
    && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='')){      
      this.getKardexAsistenciaByCodigo(codigo);
      this.loading=true;      
    }    
  }

  getKardexAsistenciaByFecha(fechaInicio, fechaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;
      this.kardexPersonalService.getKardexAsistenciaByFecha(page, fechaInicio, fechaFin)
      .pipe(
        tap(response => {
          (response.content as KardexAsistencia[]).forEach(kardex => {});
        })
      ).subscribe(response => {
        this.kardexAsistencias = response.content as KardexAsistencia[];
        this.total = this.kardexAsistencias.length;
        this.loading=false;
      });
    });
  }

  getKardexAsistenciaByHora(horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;
      this.kardexPersonalService.getKardexAsistenciaByHora(page, horaInicio, horaFin)
      .pipe(
        tap(response => {
          (response.content as KardexAsistencia[]).forEach(kardex => {});
        })
      ).subscribe(response => {
        this.kardexAsistencias = response.content as KardexAsistencia[];
        this.total = this.kardexAsistencias.length;
        this.loading=false;
      });
    });
  }

  getKardexAsistenciaByCodigoAndFecha(codigo, fechaInicio, fechaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;
      this.kardexPersonalService.getKardexAsistenciaByCodigoAndFecha(page, codigo, fechaInicio, fechaFin)
      .pipe(
        tap(response => {
          (response.content as KardexAsistencia[]).forEach(kardex => {});
        })
      ).subscribe(response => {
        this.kardexAsistencias = response.content as KardexAsistencia[];
        this.total = this.kardexAsistencias.length;
        this.loading=false;
      });
    });
  }

  getKardexAsistenciaByCodigoAndHora(codigo, horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;
      this.kardexPersonalService.getKardexAsistenciaByCodgioAndHora(page, codigo, horaInicio, horaFin)
      .pipe(
        tap(response => {
          (response.content as KardexAsistencia[]).forEach(kardex => {});
        })
      ).subscribe(response => {
        this.kardexAsistencias = response.content as KardexAsistencia[];
        this.total = this.kardexAsistencias.length;
        this.loading=false;
      });
    });
  }

  getKardexAsistenciaByCodigoAndFechaAndHora(codigo, fechaInicio, fechaFin, horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;
      this.kardexPersonalService.getKardexAsistenciaByCodigoAndFechaAndHora(page, codigo, fechaInicio, fechaFin, horaInicio, horaFin)
      .pipe(
        tap(response => {
          (response.content as KardexAsistencia[]).forEach(kardex => {});
        })
      ).subscribe(response => {
        this.kardexAsistencias = response.content as KardexAsistencia[];
        this.total = this.kardexAsistencias.length;
        this.loading=false;
      });
    });
  }

  getKardexAsistenciaByCodigo(codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;
      this.kardexPersonalService.getKardexAsistenciaByCodigo(page, codigo)
      .pipe(
        tap(response => {
          (response.content as KardexAsistencia[]).forEach(kardex => {});
        })
      ).subscribe(response => {
        this.kardexAsistencias = response.content as KardexAsistencia[];
        this.total = this.kardexAsistencias.length;
        this.loading=false;
      });
    });
  }

}
