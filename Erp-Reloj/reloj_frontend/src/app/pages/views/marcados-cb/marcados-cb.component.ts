import { Component, OnInit } from '@angular/core';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { MarcadosCbService } from './marcados-cb.service';

import swal from "sweetalert2";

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

  constructor(
    private marcadosCbService: MarcadosCbService) { 

    }

  ngOnInit() {
  }

  getAllMarcadosProcesadosByPersona() {
    this.loading = true;
    this.marcadosCbService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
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
}
