import { Component, OnInit } from '@angular/core';
import { environment } from '../../../../environments/environment';
import { Medico } from '../../../entities/Medico';
import { EmpleadoService } from '../empleado/empleado.service';

@Component({
  selector: 'app-asignacion-centro-salud',
  templateUrl: './asignacion-centro-salud.component.html',
  styleUrls: ['./asignacion-centro-salud.component.css']
})
export class AsignacionCentroSaludComponent implements OnInit {

  medicos: Medico[];

  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  tituloPanel: String = 'Asignación de centros de salud a medicos';
  total: number = 0;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  

  buscar:string;
  estado:string;
  pageSize:number;
  /****************************/

  constructor(
    private empleadoService: EmpleadoService
  ) { }

  ngOnInit() {

    this.buscar = '';
    this.getEmpleadoMedicoByDescripcion();
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
  }

  getEmpleadoMedicoByDescripcion() {

    this.medicos = [];

    this.empleadoService.getEmpleadoMedicoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {
      this.medicos = response.content;
      console.log('Medicos:', this.medicos);

      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

}
