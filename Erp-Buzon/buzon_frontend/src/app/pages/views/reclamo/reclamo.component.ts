import { Component, OnInit } from '@angular/core';
import {BuscarBeneficiario} from '../../../parametros/BuscarBeneficiario';
import {DatePipe} from '@angular/common';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {BeneficiarioService} from '../beneficiario/beneficiario.service';
import {Beneficiario} from '../../../entities/Beneficiario';
import {Departamento} from '../../../entities/Departamento';
import {DepartamentosService} from '../departamentos/departamentos.service';
import {EntidadBancaria} from '../../../entities/EntidadBancaria';
import {EntidadBancariaService} from '../entidad-bancaria/entidad-bancaria.service';
import {SucursalEntidadBancariaService} from '../sucursal-entidad-bancaria/sucursal-entidad-bancaria.service';
import {SucursalEntidadBancaria} from '../../../entities/SucursalEntidadBancaria';
import {ProvinciaService} from '../provincia/provincia.service';
import {MunicipioService} from '../municipio/municipio.service';
import {Provincia} from '../../../entities/Provincia';
import {Municipio} from '../../../entities/Municipio';

@Component({
  selector: 'app-reclamo',
  templateUrl: './reclamo.component.html',
  styleUrls: []
})
export class ReclamoComponent implements OnInit {

  tituloPanel = 'BENEFICIARIA';
  tituloPanelFormulario = 'Formulario de Reclamos';
  buscarBeneficiario: BuscarBeneficiario;
  lugarReclamo: string;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  pipe: DatePipe;
  verFormulario: boolean;
  rutaListaPermisos: string;
  beneficiarios: Beneficiario[];
  departamento: Departamento;
  departamentos: Departamento[];
  provincia: Provincia;
  provincias: Provincia[];
  municipio: Municipio;
  municipios: Municipio[];
  entidadBancaria: EntidadBancaria;
  entidadesBancarias: EntidadBancaria[];
  sucursalBancaria: SucursalEntidadBancaria;
  sucursalesBancarias: SucursalEntidadBancaria[];
  verComboSucursal: boolean;
  verComboEntidades: boolean;

  constructor(
    private beneficiarioService: BeneficiarioService,
    private departamentoService: DepartamentosService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
    private entidadBancariaService: EntidadBancariaService,
    private sucursalEntidadBancaria: SucursalEntidadBancariaService
  ) { }

  ngOnInit() {
    this.verComboSucursal = true;
    this.verComboEntidades = true;
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.pipe = new DatePipe('en-US');
    this.verFormulario = false;
    this.lugarReclamo = '1';
    this.rutaListaPermisos = 'listaReclamos';
    const fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };
    this.getDepartamentos();
    this.getEntidadesBancarias();
  }

  getDepartamentos () {
    this.departamentoService.getAllDepartamentosActivos().subscribe((data: Departamento[]) => {
      this.departamentos = data;
    });
  }

  getEntidadesBancarias () {
    this.entidadBancariaService.getAllEntidades().subscribe((data: EntidadBancaria[]) => {
      this.entidadesBancarias = data;
    });
  }

  buscarSucursal () {
    this.sucursalEntidadBancaria.buscarSucursal(this.departamento.idDepartamento, this.entidadBancaria.idEntidadBancaria)
      .subscribe((data: SucursalEntidadBancaria[]) => {
        this.sucursalesBancarias = data;
        data.length > 0 ? this.verComboSucursal = false : this.verComboSucursal = true;
      });
  }

  getBeneficiario () {
    if (this.buscarBeneficiario.nroDocumento !== '' && this.buscarBeneficiario.fechaNacimiento !== '') {
      this.beneficiarioService.getBeneficiarioPostgres(this.buscarBeneficiario).subscribe((pResp) => {
        console.log('respuesta:', pResp);
        this.beneficiarios = pResp;
      });
    }
  }
}
