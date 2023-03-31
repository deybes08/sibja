import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-persona-autorizada',
  templateUrl: './persona-autorizada.component.html',
  styleUrls: ['./persona-autorizada.component.css']
})
export class PersonaAutorizadaComponent implements OnInit {

  tituloPanel: string = "Persona Autorizada";
  url: string = "/finalizado";
  urlVolver: any='/registroControlPaquete'; 

  constructor() { }

  ngOnInit() {
  }

}
