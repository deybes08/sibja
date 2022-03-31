import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { tap } from 'rxjs/operators';
import { KardexAsistencia } from '../../../entities/kardexasistencia';
import { LoginService } from '../login/login.service';
import { KardexfuncionarioService } from './kardexfuncionario.service';
import swal from 'sweetalert2';
import { Time } from '@angular/common';
import {formatDate} from '@angular/common';

@Component({
  selector: 'app-kardexfuncionario',
  templateUrl: './kardexfuncionario.component.html'
})
export class KardexfuncionarioComponent implements OnInit {

  kardexAsistencias: KardexAsistencia[];
  total: number;
  tituloPanel: string = "KARDEX ASISTENCIAS";
  loading: boolean = false; 
  fechaInicio:Date;
  fechaFin:Date;
  horaInicio:Time;
  horaFin:Time;

  algo:Date;

  constructor(private  kardexFuncionarioService: KardexfuncionarioService, private activateRoute: ActivatedRoute, private loginService: LoginService) { }

  ngOnInit() {
    let hoy = new Date();
		let dd = hoy.getDate();
		let mm = hoy.getMonth() + 1;
    let aaaa = hoy.getFullYear();
    let formatoddMMyyyy = aaaa + "-" + mm + "-" + dd;
    this.buscarMarcados(formatoddMMyyyy, formatoddMMyyyy, null, null);
  }

  buscarMarcados(fechaInicio, fechaFin, horaInicio, horaFin) {
    console.log(fechaInicio);
    console.log(fechaFin);
    if(((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        this.getKardexAsistenciaByFecha(fechaInicio, fechaFin);
        this.loading=true;
      }
    }

    if((fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=''))){

      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{
        this.getKardexAsistenciaByHora(horaInicio, horaFin);
        this.loading=true;
      }
    }

    if(((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!==''))){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
          swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
        }else{
          this.getKardexAsistenciaByFechaHora(fechaInicio, fechaFin, horaInicio, horaFin);
          this.loading=true;
        }
      }
    }
  }

  getKardexAsistenciaByFecha(fechaInicio, fechaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      //let page = +params.get('page');

      /*if (!page) {
        page = 0;
      }*/

      let page = 0;

      this.kardexFuncionarioService.getKardexAsistenciaByFecha(page, this.loginService._usuario.persona.idpersona, fechaInicio, fechaFin)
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
      //let page = +params.get('page');

      /*if (!page) {
        page = 0;
      }*/

      let page = 0;

      this.kardexFuncionarioService.getKardexAsistenciaByHora(page, this.loginService._usuario.persona.idpersona, horaInicio, horaFin)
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


  getKardexAsistenciaByFechaHora(fechaInicio, fechaFin, horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      //let page = +params.get('page');

      /*if (!page) {
        page = 0;
      }*/

      let page = 0;

      this.kardexFuncionarioService.getKardexAsistenciaByFechaHora(page, this.loginService._usuario.persona.idpersona, fechaInicio, fechaFin, horaInicio, horaFin)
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
