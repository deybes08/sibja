import { Component, OnInit } from '@angular/core';
import { Inscripcion } from '../../../../entities/bja/inscripcion';

@Component({
  selector: 'app-registro-control-paquete',
  templateUrl: './registro-control-paquete.component.html',
  styleUrls: ['./registro-control-paquete.component.css']
})
export class RegistroControlPaqueteComponent implements OnInit {

  tituloPanel: string = "Registro de Control y Paquete";
  url: string = "/personaAutorizada";
  urlVolver: any='/inscripcionEmbarazo'; 
  inscripcion: Inscripcion= new Inscripcion();

  constructor() { }

  ngOnInit() {
  }

}
