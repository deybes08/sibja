import { Component, OnInit } from '@angular/core';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { Departamento } from '../../../../entities/departamento';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { Municipio } from '../../../../entities/municipio';

@Component({
  selector: 'app-nuevas-habilitadas-subsidio-nacional',
  templateUrl: './nuevas-habilitadas-subsidio-nacional.component.html',
  styleUrls: ['./nuevas-habilitadas-subsidio-nacional.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class NuevasHabilitadasSubsidioNacionalComponent implements OnInit {

  tituloPanel: string = 'REPORTE DE NUEVAS HABILITADAS A NIVEL NACIONAL - DEPARTAMENTO - MUNICIPIO';
  estadoCombo: boolean = false;

  nuevaInscrita: NuevasInscritas = new NuevasInscritas();
  departamentos: Departamento[];
  municipios: Municipio[];
  fechaHasta: Date = new Date();

  constructor(
    private departamentoService: DepartamentoService,
    private municipioService: MunicipioService
  ) { }

  ngOnInit() {
    this.getAllDepartamentos();
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentosActivosReporte()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getMunicipiosByDepartamento() {
    this.municipioService
      .getAllMunicipiosByDepatamento(this.nuevaInscrita.idDepartamento)
      .subscribe((response) => {
        this.municipios = response;
        this.validarCombo();
      });
  }

  validarCombo(){
    if(this.nuevaInscrita.idDepartamento==0){
      this.estadoCombo = true;
    } else {
      this.estadoCombo = false;
    }
    this.nuevaInscrita.idMunicipio=0;
  }
}
