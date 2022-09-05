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
  verComboPuntosEntidades: Boolean = true;

  constructor(
    private beneficiarioService: BeneficiarioService,
    private reclamoService: ReclamoService,
    private loginService: LoginService,
    private puntoDistribucionService: PuntoDistribucionService,
    private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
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
      this.provincia = undefined;
      this.municipio = undefined;
    }

    if( valor == 'PROVINCIA' ) {
      this.puntosDistribucionSedem = [];
      this.municipios = [];
      this.municipio = undefined;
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
    }
  }
  
  getPuntosDistribucion() {
    this.puntoDistribucionService.getPuntoDistribucionByMunicipio(0, this.municipio)
    .pipe(
      tap(response => {
        (response.content as PuntoDistribucionSedem[]).forEach(puntosDistribucion => {});
      })
    ).subscribe( response => {
      this.puntosDistribucionSedem = response.content as PuntoDistribucionSedem[];
      console.log('puntos: ', this.puntosDistribucionSedem);
      
    })
  }

  enviarFormulario() {
    let data: Reclamo = {
      idPersona: this.beneficiario.idpersona,
      idUsuario: this.loginService._usuario.idusuario,
      idEntidadFinanciera: 0,
      idPuntoSedem: this.puntoDistribucionSedem.idPuntoDistribucionSedem,
      tipo: 0,
      motivo: this.formulario.motivo
    };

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
