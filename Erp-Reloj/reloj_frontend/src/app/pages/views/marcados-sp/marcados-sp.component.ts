import { Component, OnInit } from '@angular/core';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { MarcadosSpService } from './marcados-sp.service';

import swal from "sweetalert2";
import { SumatoriaDto } from '../../../entities/Dto/SumatoriaDto';

@Component({
  selector: 'app-marcados-sp',
  templateUrl: './marcados-sp.component.html',
  styleUrls: ['./marcados-sp.component.css']
})
export class MarcadosSpComponent implements OnInit {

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
    private marcadosSpService: MarcadosSpService) { 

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
    this.marcadosSpService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
      this.getSumatoria();
    });
  }

  sincronizarDatos() {
    this.loading = true;
    this.marcadosSpService.getSincronizarDatos()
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
    this.marcadosSpService.getSumatoriaMarcaldoSP(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.sumatoria = response;
    });
  }
}
