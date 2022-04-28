import { Component, OnInit } from '@angular/core';
import { gestiones, parametrosReporte } from '../../../../config/constantes';
import { CentroSalud } from '../../../../entities/centroSalud';
import { Departamento } from '../../../../entities/departamento';
import { Municipio } from '../../../../entities/municipio';
import { Provincia } from '../../../../entities/provincia';
import { RedSalud } from '../../../../entities/redSalud';
import { CentroSaludService } from '../../centroSalud/centroSalud.service';
import { DepartamentoService } from '../../departamento/departamento.service';
import { MunicipioService } from '../../municipio/municipio.service';
import { ProvinciaService } from '../../provincia/provincia.service';
import { RedSaludService } from '../../redSalud/redSalud.service';
import { PlanificacionService } from './planificacion.service';

@Component({
  selector: 'app-planificacion',
  templateUrl: './planificacion.component.html'
})
export class PlanificacionComponent implements OnInit {

  tituloPanel :String = "Reportes Planificacion";

  dparametros: parametrosReporte; 

  dgestions = [];
  dmeses = [];
  ddepartamentos: Departamento[];
  dprovincias: Provincia[];
  dmunicipios: Municipio[];
  dredSaluds: RedSalud[];
  dcentroSaluds: CentroSalud[];

  constructor(private planificacionService: PlanificacionService,private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService,private municipioService: MunicipioService,private redSaludService: RedSaludService,
    private centroSaludService: CentroSaludService) { }

  ngOnInit() {    

    this.dgestions = [{id:'*',desc:'TODOS'},{id:'2016',desc:'2016'},{id:'2017',desc:'2017'},{id:'2018',desc:'2018'},
    {id:'2019',desc:'2019'},{id:'2020',desc:'2020'},{id:'2021',desc:'2021'},{id:'2022',desc:'2022'}];

    //this.dgestions = JSON.parse(gestiones);
    console.log(JSON.parse(gestiones));

    this.dmeses = [{id:'*',desc:'TODOS'},{id:'Enero',desc:'Enero'},{id:'Febrero',desc:'Febrero'},{id:'Marzo',desc:'Marzo'},
    {id:'Abril',desc:'Abril'},{id:'Mayo',desc:'Mayo'},{id:'Junio',desc:'Junio'},{id:'Julio',desc:'Julio'},{id:'Agosto',desc:'Agosto'},
    {id:'Septiembre',desc:'Septiembre'},{id:'Octubre',desc:'Octubre'},{id:'Noviembre',desc:'Noviembre'},{id:'Diciembre',desc:'Diciembre'}];

    this.getAllDepartamentos();
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentos()
    .subscribe((response) => {
      this.ddepartamentos = response;
    });
  }

  getAllProvincias(iddepartamento:number) {
    this.provinciaService.getAllProvincias(iddepartamento)
    .subscribe((response) => {
      this.dprovincias = response;
    });
  }

  getAllMunicipios(idprovincia:number) {
    this.municipioService.getAllMunicipios(idprovincia)
    .subscribe((response) => {
      this.dmunicipios = response;
    });
  }

  getAllRedSaluds(iddepartamento:number) {
    this.redSaludService.getAllRedSaluds(iddepartamento)
    .subscribe((response) => {
      this.dredSaluds = response;
    });
  }

  getAllCentroSaluds(idmunicipio:number,idredSalud:number) {
    this.centroSaludService.getAllCentroSaluds(idmunicipio,idredSalud)
    .subscribe((response) => {
      this.dcentroSaluds = response;
    });
  }

  /*verificarBusqueda(){
    let valor;
    if (this.buscar == null || this.buscar === "" || this.buscar === undefined) {
      valor = "*";
    } else {
      valor = this.buscar;
    }

    return valor;
  }*/

  getMadresInscritasPDF(tipo:string){
    this.planificacionService.getMadresInscritas(tipo).subscribe( data=> {

      const file = new Blob([data], { type: 'application/'+tipo });
      const fileURL = window.URL.createObjectURL(file);
      const a = document.createElement("a");
      a.setAttribute("style", "display:none;");
      document.body.appendChild(a);
      a.href = fileURL;
      a.download = "Madres_Inscritas."+tipo;
      a.click();
    })
  }

}
