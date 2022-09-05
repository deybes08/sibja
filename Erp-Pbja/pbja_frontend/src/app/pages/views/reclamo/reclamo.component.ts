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

  constructor(
    private beneficiarioService: BeneficiarioService,
    private ReclamoService: ReclamoService,
    private loginService: LoginService,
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

    /*this.formulario = this.fb.group({
      lugarReclamo: ['entidadFinanciera', [Validators.required]],
      motivo: ['', [Validators.required]],
    });*/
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

  cargarDatos(op: number) {
    if (op === 1) {
      console.log('Entidad Financiera');
      
    } else {
      console.log('punto SEDEM');
    }
  }

  enviarFormulario() {
    let data: Reclamo = {
      idPersona: this.beneficiario.idpersona,
      idUsuario: this.loginService._usuario.idusuario,
      idEntidadFinanciera: 0,
      idPuntoSedem: 1,
      tipo: 0,
      motivo: 'gfdgfg'
    };

    console.log('data: ', data);
    swal.fire({
      title: 'Formulario de Reclamo',
      html:
      `<b>datos enviado correctamente`,
      icon: 'success',
      confirmButtonColor: '#3085d6',
      confirmButtonText: 'Si'
    })

    /*this.ReclamoService.createFormulario(data).subscribe(pResp => {
      swal.fire({
        title: 'Formulario de Reclamo',
        html:
        `<b>datos enviado correctamente`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      })
    })*/
    
  }

  
}
