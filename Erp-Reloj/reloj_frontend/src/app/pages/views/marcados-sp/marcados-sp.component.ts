import { Component, OnInit } from '@angular/core';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { MarcadosSpService } from './marcados-sp.service';

import swal from "sweetalert2";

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

  constructor(
    private marcadosSpService: MarcadosSpService) { 

    }

  ngOnInit() {
  }

  getAllMarcadosProcesadosByPersona() {
    this.loading = true;
    this.marcadosSpService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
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
}
