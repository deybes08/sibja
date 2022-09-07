import { Component, OnInit } from '@angular/core';
import {BuscarBeneficiario} from '../../../parametros/BuscarBeneficiario';
import {DatePipe} from '@angular/common';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {BeneficiarioService} from '../beneficiario/beneficiario.service';
import {Beneficiario} from '../../../entities/Beneficiario';

@Component({
  selector: 'app-reclamo',
  templateUrl: './reclamo.component.html',
  styleUrls: []
})
export class ReclamoComponent implements OnInit {

  tituloPanel = 'BENEFICIARIA';
  buscarBeneficiario: BuscarBeneficiario;
  lugarReclamo: string;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  pipe: DatePipe;
  verFormulario: boolean;
  rutaListaPermisos: string;
  beneficiarios: Beneficiario[];

  constructor(
    private beneficiarioService: BeneficiarioService
  ) { }

  ngOnInit() {
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.pipe = new DatePipe('en-US');
    this.verFormulario = false;
    this.lugarReclamo = '1';
    this.rutaListaPermisos = 'listaReclamos';
    const fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };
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
