import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, Validators } from '@angular/forms';
import { NgbDateStruct } from '@ng-bootstrap/ng-bootstrap';
import { Beneficiario } from '../../../entities/beneficiario';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/Municipio';
import { Provincia } from '../../../entities/Provincia';
import { PuntoDistribucionSedem } from '../../../entities/PuntoDistribucionSedem';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { PuntoDistribucionService } from '../punto-distribucion/punto-distribucion.service';
import { ReclamoService } from './reclamo.service';
import swal from 'sweetalert2';
import { Reclamo } from '../../../entities/Reclamo';
import { LoginService } from '../login/login.service';
import { tap } from 'rxjs/operators';
import { EntidadBancariaService } from '../entidad-bancaria/entidad-bancaria.service';
import { EntidadBancaria } from '../../../entities/entidadBancaria';
import { Persona } from '../../../entities/persona';
import { PersonaService } from '../persona/persona.service';
import { SucursalEntidadBancariaService } from '../sucursal-entidad-bancaria/sucursal-entidad-bancaria.service';
import { SucursalEntidadBancaria } from '../../../entities/SucursalEntidadBancaria';
import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';

@Component({
  selector: 'app-reclamo',
  templateUrl: './reclamo.component.html',
  styleUrls: []
})
export class ReclamoComponent implements OnInit {

  tituloPanel: string = "BENEFICIARIA";
  tituloPanelFormulario: string = 'BUZON DE RECLAMOS';
  buscarBeneficiario: BuscarBeneficiario =  new BuscarBeneficiario();
  beneficiarios: Beneficiario[];
  beneficiario: Beneficiario = new Beneficiario;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  pipe: DatePipe;
  verFormulario: boolean;
  formulario: Reclamo = new Reclamo();
  lugarReclamo: string;
  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  puntosDistribucionSedem: PuntoDistribucionSedem[];
  puntoDistribucionSedem: PuntoDistribucionSedem;
  verComboProvincia: Boolean = true;
  verComboMunicipio: Boolean = true;
  verComboDatos: Boolean = true;
  entidadBancaria: EntidadBancaria;
  entidadesBancarias: EntidadBancaria[];
  sucursalesEntidadesBancarias: SucursalEntidadBancaria[];
  sucursalEntidadBancaria: SucursalEntidadBancaria;
  pagina: number = 0;
  punto: PuntoDistribucionSedem = {
    "idPuntoDistribucionSedem": 1,
    "direccion": "CAMACHO",
    "codigo": "P-0001",
    "nombre": "CENTRAL SEDEM",
    "estado": true,
    "municipio": {
      "idMunicipio": 30,
      "descripcion": "LA PAZ",
      "estado": true,
      "codigo": "20101",
      "provincia": null
    },
    "tipoPuntoDistribucion": {
      "idTipoPuntoDistribucion": 2,
      "descripcionTipoPuntoDistribucion": "FIJO",
      "estado": true
    }
  };
  entidad: EntidadBancaria = {
    "idEntidadBancaria": 1,
    "descripcionEntidadBancaria": "BANCO UNION",
    "estado": true
  }


  constructor(
    private beneficiarioService: BeneficiarioService,
    private reclamoService: ReclamoService,
    private loginService: LoginService,
    private puntoDistribucionService: PuntoDistribucionService,
    private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
    private entidadBancariaService: EntidadBancariaService,
    private sucursalEntidadBancariaService: SucursalEntidadBancariaService,
    private fb: FormBuilder) { }

  ngOnInit() {
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.buscarBeneficiario.nroDocumento = '';
    this.buscarBeneficiario.fechaNacimiento = '';
    this.buscarBeneficiario.complemento = '';
    this.pipe = new DatePipe("en-US");
    this.verFormulario = false;
    this.lugarReclamo = '1';

    let fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };

    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllProvinciasByDepartamentoActivos() {
    this.validar('DEPARTAMENTO');
    
    this.provinciaService.getAllProvinciasActivos(this.departamento)
    .subscribe((response) => {
      this.provincias = response;

      if( this.provincias.length > 0 ){ 
        this.verComboProvincia = false;
      }
    });
  }

  getAllMunicipiosByProvinciasActivos() {
    this.validar('PROVINCIA');

    this.municipioService.getAllMunicipiosActivos(this.provincia)
    .subscribe((response) => {
      this.municipios = response;

      if( this.municipios.length > 0 ){
        this.verComboMunicipio = false;
      }
    });
  }

  validar(valor) {
    
    if( valor == 'DEPARTAMENTO' ) {
      this.puntosDistribucionSedem = [];
      this.provincias = [];
      this.municipios = [];
      this.puntosDistribucionSedem = [];
      this.sucursalesEntidadesBancarias = [];
      this.provincia = undefined;
      this.municipio = undefined;
      this.puntoDistribucionSedem = undefined;
      this.sucursalEntidadBancaria = undefined;
    }

    if( valor == 'PROVINCIA' ) {
      this.puntosDistribucionSedem = [];
      this.municipios = [];
      this.municipio = undefined;
      this.puntoDistribucionSedem = undefined;
      this.sucursalEntidadBancaria = undefined;
    }

    if( valor == 'MUNICIPIO' ) {
      this.puntosDistribucionSedem = [];
      this.sucursalesEntidadesBancarias = [];
    }
  }

  getBeneficiario() {
    if (this.buscarBeneficiario.nroDocumento != '' && this.buscarBeneficiario.fechaNacimiento != '') {
      this.beneficiarioService.getBeneficiarioPostgres(this.buscarBeneficiario).subscribe((pResp) => {
        console.log('respuesta:', pResp);
        this.beneficiarios = pResp;
      })
    }
  }

  poblarDatosFormulario(data: Beneficiario) {
    this.verFormulario = true;
    this.beneficiario = data;
  }

  cargarDatos(op: string) {
    if (op === '1') {
      console.log('punto SEDEM');
      this.lugarReclamo = '1';
      this.getPuntosDistribucion();
      
    } else {
      console.log('Entidad Financiera');
      this.lugarReclamo = '0';
      console.log('idMunicipio-------', this.municipio.idMunicipio);
      
      this.getSucursalEntidadBancariaPorMunicipio(this.municipio.idMunicipio);
    }
  }
  
  getPuntosDistribucion() {
    this.puntoDistribucionService.getPuntoDistribucionByMunicipio(this.pagina, this.municipio)
    .pipe(
      tap(response => {
        (response.content as PuntoDistribucionSedem[]).forEach(puntosDistribucion => {});
      })
    ).subscribe( response => {
      this.validar('MUNICIPIO');
      this.puntosDistribucionSedem = response.content as PuntoDistribucionSedem[];
      console.log('puntos: ', this.puntosDistribucionSedem);
      if( this.puntosDistribucionSedem.length > 0 ){
        this.verComboDatos = false;
      }
    })
  }

  getSucursalEntidadBancariaPorMunicipio(idMunicipio: number) {
    this.sucursalEntidadBancariaService.getEntidadBancariaPorMunicipio(idMunicipio).subscribe(pResp => {
      this.validar('MUNICIPIO');
      this.sucursalesEntidadesBancarias = pResp;
      console.log('sucursal: ', this.sucursalesEntidadesBancarias);
      if( this.sucursalesEntidadesBancarias.length > 0 ){
        this.verComboDatos = false;
      }
    });
  }

  enviarFormulario() {
    let data: Reclamo = {
      persona: this.beneficiario,
      idUsuario: this.loginService._usuario.idusuario,
      entidadbancaria: this.lugarReclamo === '0' ? this.sucursalEntidadBancaria.entidadbancaria : this.entidad,
      puntodistribucionsedem: this.lugarReclamo === '1' ? this.puntoDistribucionSedem : this.punto,
      tipo: this.lugarReclamo === '1' ? 1 : 0,
      motivo: this.formulario.motivo
    };

    console.log('data a enviar', data);
    
    this.reclamoService.createFormulario(data).subscribe(pResp => {
      console.log('respuesta-', pResp);
      
      swal.fire({
        title: 'Formulario de Reclamo',
        html:
        `<b>datos enviado correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      })
    })
    
  }

  
}
