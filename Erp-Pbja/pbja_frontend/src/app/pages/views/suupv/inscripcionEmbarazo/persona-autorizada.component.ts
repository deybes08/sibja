import { Component, OnInit } from '@angular/core';
import { Beneficiario } from '../../../../entities/bja/beneficiario';

@Component({
  selector: 'app-persona-autorizada',
  templateUrl: './persona-autorizada.component.html',
  styleUrls: ['./persona-autorizada.component.css']
})
export class PersonaAutorizadaComponent implements OnInit {

  tituloPanel: string = "Persona Autorizada";
  url: string = "/finalizado";
  urlVolver: any='/registroControlPaquete'; 
  pregunta : boolean=true;
  total: number=0;
  buscarBeneficiario :any={};
  cargando:boolean=false;
  beneficiarios: Beneficiario[];

  constructor() { }

  ngOnInit() {
  }

  buscador(){
    this.pregunta = false;

  }
}
