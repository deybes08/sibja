import { Component, OnInit } from '@angular/core';
import { Gestion } from '../../../entities/gestion';
import { GestionService } from '../gestion/gestion.service';

@Component({
  selector: 'app-requsitos-habilitados',
  templateUrl: './requsitos-habilitados.component.html'
})
export class RequsitosHabilitadosComponent implements OnInit {

  gestiones: Gestion[];
  gestion: Gestion = new Gestion();

  tituloPanel: string = 'Requisitos Habilitados Por Gestión';
  total: number = 0;

  constructor(
    private gestionService: GestionService
  ) { }

  ngOnInit() {
    this.getAllGestion();
  }

  getAllGestion() {
    this.gestionService.getAllGestion()
    .subscribe((response) => {
      this.gestiones = response;
      this.total = this.gestiones.length;
    });
  }
}
