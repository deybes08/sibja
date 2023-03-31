import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-administrador-suppv',
  templateUrl: './administrador-suppv.component.html',
  styleUrls: []
})
export class AdministradorSuppvComponent implements OnInit {

  tituloPanel: string = "Administrador SUPPV";
  urlNuevoRegistro: string = "/inscripcionEmbarazo";
  urlVerSubsidio: string = "/";

  constructor() { }

  ngOnInit() {

  }

}
