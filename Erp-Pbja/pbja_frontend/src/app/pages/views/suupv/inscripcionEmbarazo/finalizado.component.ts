import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-finalizado',
  templateUrl: './finalizado.component.html',
  styleUrls: ['./finalizado.component.css']
})
export class FinalizadoComponent implements OnInit {

  tituloPanel: string = "Finalizado";
  urlNuevoRegistro: string = "/inscripcionEmbarazo";
  urlVolver: any='/personaAutorizada'; 

  constructor() { }

  ngOnInit() {
  }

}
