import { Component, OnInit } from '@angular/core';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/Municipio';
import { Provincia } from '../../../entities/Provincia';
import { DepartamentoService } from '../departamento/departamento.service';
import { ProvinciaService } from '../provincia/provincia.service';

@Component({
  selector: 'app-punto-distribucion',
  templateUrl: './punto-distribucion.component.html'
})
export class PuntoDistribucionComponent implements OnInit {

  departamentos: Departamento[];
  provincias: Provincia[];
  municipios: Municipio[];
  
  tituloPanel: string = 'PUNTOS DE DISTRIBUCION';

  constructor(
    private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService
  ) { }

  ngOnInit() {

    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllProvinciasByDepartamentoActivos(departamento) {
    this.provincias = [];
    this.municipios = [];
    this.provinciaService.getAllProvinciasActivos(departamento)
    .subscribe((response) => {
      this.provincias = response;
    });
  }
}
