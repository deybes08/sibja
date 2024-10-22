import { Component, OnInit } from '@angular/core';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { MarcadosToService } from './marcados-to.service';

import swal from "sweetalert2";

@Component({
  selector: 'app-marcados-to',
  templateUrl: './marcados-to.component.html',
  styleUrls: ['./marcados-to.component.css']
})
export class MarcadosToComponent implements OnInit {

  total: number;
  tituloPanel: string = "MARCADOS";

  empCode: string;
  fechaInicio: Date;
  fechaFin: Date;
  loading: boolean = false;

  marcados: IclockTransaction[];
  asistencias: AsistenciaDto[];

  constructor(
    private marcadosToService: MarcadosToService) { 

    }

  ngOnInit() {
  }

  getAllMarcadosProcesadosByPersona() {
    this.loading = true;
    this.marcadosToService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
    });
  }

  sincronizarDatos() {
    this.loading = true;
    this.marcadosToService.getSincronizarDatos()
    .subscribe((response) => {
      swal.fire(
        "Sincronización!",
        `${response.mensaje}`,
        "success"
      );
      this.loading = false;
    });
  }

}
