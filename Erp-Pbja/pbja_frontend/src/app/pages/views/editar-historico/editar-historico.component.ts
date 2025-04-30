import { Component, OnInit } from '@angular/core';
import { HistoricoSuppvService } from '../historico-suppv/historico-suppv.service';
import { PersonaSuppvHistoricoPostgres } from '../../../entities/PersonaSuppvHistoricoPostgres';
import { PaqueteHabiltiadoSuppvHistorico } from '../../../entities/PaqueteHabiltiadoSuppvHistorico';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { MotivoEditarPersona } from '../../../entities/MotivoEditarPersona';
import { EditarHistoricoService } from './editar-historico.service';

import swal from 'sweetalert2';
import { MunicipioService } from '../services/municipio/municipio.service';
import { UsuarioService } from '../usuario/usuario.service';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/municipio';
import { TipoAreaService } from '../suupv/tipo-area/tipo-area.service';
import { TipoArea } from '../../../entities/suppv/TipoArea';
import { PuntoDistribucionHistorico } from '../../../entities/PuntoDistribucionHistorico';
import { MotivoEditarPaquete } from '../../../entities/MotivoEditarPaquete';

@Component({
  selector: 'app-editar-historico',
  templateUrl: './editar-historico.component.html',
  styleUrls: ['./editar-historico.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class EditarHistoricoComponent implements OnInit {

  tituloModal: string = 'Editar Registro de Beneficiaria';
  tituloPanel: string = 'Detalle de Beneficiaria y Paquetes Habilitados';
  carga: Boolean = false;
  nroDocumento: string;

  personaPostgres: PersonaSuppvHistoricoPostgres;
  personasPostgres: PersonaSuppvHistoricoPostgres[];
  paqueteHabilitado: PaqueteHabiltiadoSuppvHistorico = new PaqueteHabiltiadoSuppvHistorico();
  paquetesHabilitados: PaqueteHabiltiadoSuppvHistorico[];
  departamentos: Departamento[];
  departamento: Departamento;
  municipios: Municipio[];
  tipoAreas: TipoArea[];
  puntosDistribucion: PuntoDistribucionHistorico[];
  puntoDistribucion: PuntoDistribucionHistorico = new PuntoDistribucionHistorico();

  motivoEditarPersona: MotivoEditarPersona = new MotivoEditarPersona();
  motivoEditarPaquete: MotivoEditarPaquete = new MotivoEditarPaquete();

  modalOptions: NgbModalOptions;

  constructor(
    private historicoSuppvService: HistoricoSuppvService,
    private ngModal: NgbModal,
    private editarHistoricoService: EditarHistoricoService,
    private municipiosServices: MunicipioService,
    private usuarioService: UsuarioService,
    private tipoAreaService: TipoAreaService,
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
  }

  ngOnInit() {
    this.getAllDepartamento();
    this.getTipoAreaActivos();
    this.getAllPuntoDistribucionHistorico();
  }

  getBuscarPersonaPostgres() {
    this.carga = true;
    this.personaPostgres = new PersonaSuppvHistoricoPostgres();

    this.historicoSuppvService.getBuscarPersonaPostgres(this.nroDocumento)
    .subscribe(response => {
      this.personasPostgres = response;

      if(this.personasPostgres.length > 0){
        this.personaPostgres = this.personasPostgres[0];
        this.getAllPaquetesHabilitadosByPersona();
      } else {
        this.paquetesHabilitados = [];
      }
    });
  }

  getAllPaquetesHabilitadosByPersona () {
    this.paquetesHabilitados = [];
    this.historicoSuppvService.getPaquetesHabilitadosByPersona(this.personaPostgres.id).subscribe((response) => {
      this.paquetesHabilitados = response;
    });
  }

  modalPersona(mPersona, persona) {
    this.departamento = persona.municipio.provincia.departamento;
    this.personaPostgres = persona;
    this.ngModal.open(mPersona, this.modalOptions);
    this.tituloModal = 'Editar Registro de Beneficiaria';
    this.getAllMunicipios(this.departamento.idDepartamento);
    this.motivoEditarPersona.motivo = '';
  }

  modalPaquete(mPaquete, paquete) {
    this.paqueteHabilitado = paquete;
    this.ngModal.open(mPaquete, this.modalOptions);
    this.tituloModal = 'Editar Registro de Paquete';
    this.motivoEditarPaquete.motivo = '';
  }

  updatePersona(): void {
    this.motivoEditarPersona.persona = this.personaPostgres;
    this.editarHistoricoService.updatePersona(this.personaPostgres)
    .subscribe((response) => {
      this.personaPostgres = response;
      swal.fire('Actualizacion', `: ${response.mensaje}`, 'success');
      this.getBuscarPersonaPostgres();
      this.createMotivoPersona()
    });
  }

  updatePaquete(): void {
    this.motivoEditarPaquete.paquete = this.paqueteHabilitado;
    this.editarHistoricoService.updatePaquete(this.paqueteHabilitado)
    .subscribe((response) => {
      this.personaPostgres = response;
      swal.fire('Actualizacion', `: ${response.mensaje}`, 'success');
      this.getBuscarPersonaPostgres();
      this.createMotivoPaquete()
    });
  }

  createMotivoPersona(): void {
    this.editarHistoricoService.createMotivoEditarPersona(this.motivoEditarPersona)
    .subscribe((response) => {
      swal.fire('Actualizacion', `: ${response.mensaje}`, 'success');
      this.close();
    });
  }

  createMotivoPaquete(): void {
    this.editarHistoricoService.createMotivoEditarPaquete(this.motivoEditarPaquete)
    .subscribe((response) => {
      swal.fire('Actualizacion', `: ${response.mensaje}`, 'success');
      this.close();
    });
  }

  getAllDepartamento () {
    this.usuarioService.getAllDepartamentosUsuarioBase().subscribe((data) => {
      this.departamentos = data.departamentos;
    });
  }

  getAllMunicipios(id: number) {
    this.municipiosServices
      .getMunicipioXDepartamento(id)
      .subscribe((response) => {
        this.municipios = response;
      });
  }

  compararDepartamento(o1: Departamento, o2: Departamento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idDepartamento === o2.idDepartamento;
  }

  compararMunicipio(o1: Municipio, o2: Municipio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idMunicipio === o2.idMunicipio;
  }

  compararTipoArea(o1: TipoArea, o2: TipoArea): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararPuntoDistribucion(o1: PuntoDistribucionHistorico, o2: PuntoDistribucionHistorico): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPuntoDistribucionHistorico === o2.idPuntoDistribucionHistorico;
  }

  getTipoAreaActivos() {
    this.tipoAreaService.getAllTipoAreaActivos().subscribe((response) => {
      this.tipoAreas = response;  
    });    
  }

  definirNumeroPaquete(paqueteHabilitado) {
    if (paqueteHabilitado.mesGestacion == 5){
      this.paqueteHabilitado.nroPaquete = 1;
    }

    if (paqueteHabilitado.mesGestacion == 6){
      this.paqueteHabilitado.nroPaquete = 2;
    }

    if (paqueteHabilitado.mesGestacion == 7){
      this.paqueteHabilitado.nroPaquete = 3;
    }

    if (paqueteHabilitado.mesGestacion == 8){
      this.paqueteHabilitado.nroPaquete = 4;
    }
  }

  getAllPuntoDistribucionHistorico () {
    this.historicoSuppvService.getPuntoDistribucionHistorico().subscribe((response) => {
      this.puntosDistribucion = response;
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
