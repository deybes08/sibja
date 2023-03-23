import { Component, OnInit } from '@angular/core';
import { Entidad } from '../../../entities/entidad';
import { EntidadService } from './entidad.service';

@Component({
  selector: 'app-entidad',
  templateUrl: './entidad.component.html'
})
export class EntidadComponent implements OnInit {

  datos: Entidad[];
  total: number;

  constructor(private entidadService: EntidadService) { }

  ngOnInit() {
    this.getAllEntidad();
  }

  getAllEntidad() {
    this.entidadService.getAllEntidad()
    .subscribe((response) => {
      this.datos = response;
      this.total = this.datos.length;
    });
  }
}
