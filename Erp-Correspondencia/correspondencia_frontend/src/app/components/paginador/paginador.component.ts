import { Component, OnInit, Input } from '@angular/core';

@Component({
  selector: 'app-paginador',
  templateUrl: './paginador.component.html',
  styleUrls: ['./paginador.component.css']
})
export class PaginadorComponent implements OnInit {
  buscar:string;
  paginas: number[];
  botonActivoPaginador:number = 0;
  parametrosBusqueda:object = {};

  constructor() { }

  ngOnInit(): void {
  }
}