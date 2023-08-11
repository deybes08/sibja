import { Component, OnInit } from '@angular/core';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';

@Component({
  selector: 'app-nuevas-habilitadas-subsidio-nacional',
  templateUrl: './nuevas-habilitadas-subsidio-nacional.component.html',
  styleUrls: ['./nuevas-habilitadas-subsidio-nacional.component.css']
})
export class NuevasHabilitadasSubsidioNacionalComponent implements OnInit {

  tituloPanel: string = 'REPORTE DE NUEVAS HABILITADAS A NIVEL NACIONAL - DEPARTAMENTO - MUNICIPIO';

  nuevaInscrita: NuevasInscritas = new NuevasInscritas();
  fechaHasta: Date = new Date();

  constructor() { }

  ngOnInit() {
  }

}
