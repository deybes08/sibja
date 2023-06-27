import {DatePipe} from '@angular/common';
import {Component, OnInit} from '@angular/core';
import {FormBuilder, Validators} from '@angular/forms';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {Beneficiario} from '../../../entities/Beneficiario';
import {Departamento} from '../../../entities/Departamento';
import {Municipio} from '../../../entities/Municipio';
import {Provincia} from '../../../entities/Provincia';
import {PuntoDistribucionSedem} from '../../../entities/PuntoDistribucionSedem';
import {BuscarBeneficiario} from '../../../parametros/BuscarBeneficiario';
import {BeneficiarioService} from '../beneficiario/beneficiario.service';
import {DepartamentosService} from '../departamentos/departamentos.service';
import {MunicipioService} from '../municipio/municipio.service';
import {ProvinciaService} from '../provincia/provincia.service';
import {PuntoDistribucionService} from '../punto-distribucion-sedem/punto-distribucion-sedem.service';
import {ReclamoService} from './reclamo.service';
import swal from 'sweetalert2';
import {Reclamo} from '../../../entities/Reclamo';
import {LoginService} from '../login/login.service';
import {tap} from 'rxjs/operators';
import {EntidadBancariaService} from '../entidad-bancaria/entidad-bancaria.service';
import {EntidadBancaria} from '../../../entities/EntidadBancaria';
import {SucursalEntidadBancariaService} from '../sucursal-entidad-bancaria/sucursal-entidad-bancaria.service';
import {SucursalEntidadBancaria} from '../../../entities/SucursalEntidadBancaria';
import {ReclamoPuntoSedem} from '../../../entities/ReclamoPuntoSedem';
import {ReclamoBancariaService} from './reclamo-bancaria.service';
import {ReclamoSedemService} from './reclamo-sedem.service';
import { PersonaBJA } from '../../../entities/personaBJA';

import { PersonaBJAService } from '../personaBJA/personaBJA.service';

import {Router} from '@angular/router';

@Component({
  selector: 'app-reclamo',
  templateUrl: './reclamo.component.html',
  styleUrls: []
})
export class ReclamoComponent implements OnInit {

  tituloPanel = 'BENEFICIARIA';
  tituloPanelFormulario = 'BUZON DE RECLAMOS';
  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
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
  pagina = 0;
  rutaListaPermisos: string;
  sucursalBancaria: SucursalEntidadBancaria;
  sucursalesBancarias: SucursalEntidadBancaria[];
  verComboSucursal: boolean;
  verComboEntidades: boolean;
  respaldo: any;
  dpersonasBJA: PersonaBJA[];
  cargando: Boolean;
  tituloTab: string;

  constructor(
    private beneficiarioService: BeneficiarioService,
    private reclamoService: ReclamoService,
    private loginService: LoginService,
    private puntoDistribucionService: PuntoDistribucionService,
    private departamentoService: DepartamentosService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
    private entidadBancariaService: EntidadBancariaService,
    private sucursalEntidadBancariaService: SucursalEntidadBancariaService,
    private reclamoSedemService: ReclamoSedemService,
    private reclamoBancariaService: ReclamoBancariaService,
    private personaBjaService: PersonaBJAService,
    private router: Router) {
  }

  ngOnInit() {
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.buscarBeneficiario.nroDocumento = '5593282';
   
    this.verFormulario = false;
    this.lugarReclamo = '1'; 
    this.tituloTab = "FORMULARIO DE RECLAMO | Punto de Distribución SEDEM";
    this.rutaListaPermisos = 'listaReclamos';

    this.getAllDepartamentosActivos();
    this.getEntidadesBancarias();
    this.cargando = false;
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

        if (this.provincias.length > 0) {
          this.verComboProvincia = false;
        }
      });
  }

  getAllMunicipiosByProvinciasActivos() {
    this.validar('PROVINCIA');

    this.municipioService.getAllMunicipiosActivos(this.provincia)
      .subscribe((response) => {
        this.municipios = response;

        if (this.municipios.length > 0) {
          this.verComboMunicipio = false;
        }
      });
  }

  validar(valor) {

    if (valor === 'DEPARTAMENTO') {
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

    if (valor === 'PROVINCIA') {
      this.puntosDistribucionSedem = [];
      this.municipios = [];
      this.municipio = undefined;
      this.puntoDistribucionSedem = undefined;
      this.sucursalEntidadBancaria = undefined;
    }

    if (valor === 'MUNICIPIO') {
      this.puntosDistribucionSedem = [];
      this.sucursalesEntidadesBancarias = [];
    }
  }

  getAllPersonasBja(){
    this.verFormulario = false;
    this.cargando = true;
    this.personaBjaService.getAllPersonasBja(this.pagina, this.buscarBeneficiario.nroDocumento)
    .subscribe((response) => {
      this.beneficiarios = response.content;
      this.cargando = false;
    });
  }

  poblarDatosFormulario(data: Beneficiario) {

    this.verFormulario = true;
    this.beneficiario = data;
  }

  cargarDatos(op: string) {
    if (op === '1') {
      this.lugarReclamo = '1';
      this.getPuntosDistribucion();
    } else {
      this.lugarReclamo = '0';
      this.getSucursalEntidadBancariaPorMunicipio(this.municipio.idMunicipio);
    }
  }

  getPuntosDistribucion() {
    this.puntoDistribucionService.getPuntoDistribucionByMunicipio(this.pagina, this.municipio)
      .pipe(
        tap(response => {
          (response.content as PuntoDistribucionSedem[]).forEach(puntosDistribucion => {
          });
        })
      ).subscribe(response => {
      this.validar('MUNICIPIO');
      this.puntosDistribucionSedem = response.content as PuntoDistribucionSedem[];
      if (this.puntosDistribucionSedem.length > 0) {
        this.verComboDatos = false;
      }
    });
  }

  getSucursalEntidadBancariaPorMunicipio(idMunicipio: number) {
    this.sucursalEntidadBancariaService.getEntidadBancariaPorMunicipio(idMunicipio).subscribe(pResp => {
      this.validar('MUNICIPIO');
      this.sucursalesEntidadesBancarias = pResp;
      if (this.sucursalesEntidadesBancarias.length > 0) {
        this.verComboDatos = false;
      }
    });
  }

  enviarFormulario() {

    const data: any = {
      beneficiario: this.beneficiario,
      idUsuario: this.loginService._usuario.idusuario,
      motivo: this.formulario.motivo,
      rutarespaldo : '',
      atencion : ''
    };
    if (this.lugarReclamo === '1') {
      // sedem
      data.puntodistribucionsedem = this.puntoDistribucionSedem;
      this.reclamoSedemService.addReclamoPuntoSedem(data).subscribe(pResp => {
        swal.fire({
          title: 'Formulario de Reclamo',
          html:
            `<b>datos enviado correctamente`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        }).then(result => {
          this.router.navigate([this.rutaListaPermisos]);
        });
      });
    } else {
      console.log(this.sucursalEntidadBancaria);
      data.sucursalentidadbancaria = this.sucursalEntidadBancaria;
      this.reclamoBancariaService.addReclamoBancaria(data).subscribe(pResp => {
        swal.fire({
          title: 'Formulario de Reclamo',
          html:
            `<b>datos enviado correctamente`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        }).then(result => {
          this.router.navigate([this.rutaListaPermisos]);
        });
      });
    }
  }

  getEntidadesBancarias() {
    this.entidadBancariaService.getAllEntidades().subscribe((data: EntidadBancaria[]) => {
      this.entidadesBancarias = data;
    });
  }

  buscarSucursal() {
    console.log('entra buscar');
    this.sucursalEntidadBancariaService.buscarSucursal(this.departamento.idDepartamento, this.entidadBancaria.idEntidadBancaria)
      .subscribe((data: SucursalEntidadBancaria[]) => {
        this.sucursalesBancarias = data;
        data.length > 0 ? this.verComboSucursal = false : this.verComboSucursal = true;
      });
  }

  seleccionarExtractoBancario(event) {
    this.respaldo = event.target.files[0];

    let nombreArchivoeb = event.target.files[0].name;
    let extencionesPermitidas =
      /(.jpg|.jpeg|.png|.gif)$/i;
    if (!extencionesPermitidas.exec(nombreArchivoeb)) {
      swal.fire(
        "Error al selecionar el Archivo",
        "El archivo debe pertenecer a uno de los siguientes tipos Imagen",
        "error"
      );
      this.respaldo = null;
    }
  }

  elegirLugar(valor){
    this.lugarReclamo = String(valor);
    if(valor=='1'){
      this.tituloTab = "FORMULARIO DE RECLAMO | Punto de Distribución SEDEM";
    }else{
      this.tituloTab = "FORMULARIO DE RECLAMO | Entidad Financiera";
    }    

  }

  limpiar(){
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.buscarBeneficiario.nroDocumento = '';
   
    this.verFormulario = false;
    this.lugarReclamo = '1';
    this.rutaListaPermisos = 'listaReclamos';

    this.beneficiario = null;
    this.verFormulario=false;
    this.cargando=false;
    this.beneficiarios= null;
  }


}
