import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-detalle-subsidio',
  templateUrl: './detalle-subsidio.component.html',
  styleUrls: ['./detalle-subsidio.component.css']
})
export class DetalleSubsidioComponent implements OnInit {

  tituloPanel: string = 'Detalle Subsidio';

  constructor() { }

  ngOnInit() {
  }

}
