import { Component, OnInit } from '@angular/core';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { MarcadosCbService } from './marcados-cb.service';

import swal from "sweetalert2";
import { SumatoriaDto } from '../../../entities/Dto/SumatoriaDto';

@Component({
  selector: 'app-marcados-cb',
  templateUrl: './marcados-cb.component.html',
  styleUrls: ['./marcados-cb.component.css']
})
export class MarcadosCbComponent implements OnInit {

  total: number;
  tituloPanel: string = "MARCADOS";

  empCode: string;
  fechaInicio: Date;
  fechaFin: Date;
  loading: boolean = false;

  marcados: IclockTransaction[];
  asistencias: AsistenciaDto[];
  sumatoria: SumatoriaDto;

  constructor(
    private marcadosCbService: MarcadosCbService) { 

    }

  ngOnInit() {
    this.sumatoria = new SumatoriaDto();
    this.sumatoria.atraso = "00:00";
    this.sumatoria.jornada = "00:00";
  }

  getAllMarcadosProcesadosByPersona() {
    this.asistencias = null;
    this.sumatoria.atraso = "00:00";
    this.sumatoria.jornada = "00:00";
    this.loading = true;
    this.marcadosCbService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
      this.getSumatoria();
    });
  }

  sincronizarDatos() {
    this.loading = true;
    this.marcadosCbService.getSincronizarDatos()
    .subscribe((response) => {
      swal.fire(
        "Sincronización!",
        `${response.mensaje}`,
        "success"
      );
      this.loading = false;
    });
  }

  getSumatoria() {
    this.marcadosCbService.getSumatoriaMarcaldoCB(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.sumatoria = response;
    });
  }
}
