import { Component, OnInit, Input } from '@angular/core';
import { Empleado } from '../../entities/empleado';
import { EmpleadoService } from '../../pages/views/empleado/empleado.service';
import { EmpleadoComponent } from '../../pages/views/empleado/empleado.component';
import { catchError, map, tap } from 'rxjs/operators';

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