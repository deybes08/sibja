import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-inscripcion-embarazo',
  templateUrl: './inscripcion-embarazo.component.html',
  styleUrls: ['./inscripcion-embarazo.component.css']
})
export class InscripcionEmbarazoComponent implements OnInit {

  tituloPanel: string = "Inscripción Embarazo";
  url: string = "/registroControlPaquete";
  urlVolver: any='/administradorSuppv';  
  embarazoEncontrado:boolean=false;

  constructor() { }

  ngOnInit() {
  }

  elegirEmbarazo(){
    this.embarazoEncontrado= true;
  }

  cancelarEmbarazoElegido(){
    this.embarazoEncontrado= false;
  }

}
