import { Component, OnInit } from '@angular/core';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { MarcadosService } from './marcados.service';

@Component({
  selector: 'app-marcados',
  templateUrl: './marcados.component.html',
  styleUrls:['../../../components/paginador/paginador.component.css']
})
export class MarcadosComponent implements OnInit {

  total: number;
  tituloPanel: string = "MARCADOS";

  empCode: string;
  fechaInicio: Date;
  fechaFin: Date;
  loading: boolean = false;

  marcados: IclockTransaction[];
  asistencias: AsistenciaDto[];

  constructor(
    private marcadosService: MarcadosService) { 

    }

  ngOnInit() {
  }

  getAllMarcadosByPersona() {
    this.loading = true;
    this.marcadosService.getAllMarcadosByPersona(this.empCode, this.fechaInicio, this.fechaFin)
    .subscribe((response) => {
      this.marcados = response;
      this.total = this.marcados.length;
      this.loading = false;
    });
  }

  getAllMarcadosProcesadosByPersona() {
    this.loading = true;
    this.marcadosService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
    });
  }

  vaciarCampos() {
    this.empCode = '';
    this.fechaInicio = null;
    this.fechaFin = null;
  }
}
