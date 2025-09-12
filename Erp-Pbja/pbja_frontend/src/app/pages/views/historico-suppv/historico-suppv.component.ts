import { Component, OnInit } from '@angular/core';
import { HistoricoSuppvService } from './historico-suppv.service';
import { tap } from 'rxjs/operators';
import { PersonaSuppvHistoricoSqlServer } from '../../../entities/PersonaSuppvHistoricoSqlServer';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { PersonaSuppvHistoricoPostgres } from '../../../entities/PersonaSuppvHistoricoPostgres';
import swal from 'sweetalert2';
import { TipoAreaService } from '../suupv/tipo-area/tipo-area.service';
import { TipoArea } from '../../../entities/suppv/TipoArea';
import { PaqueteHabiltiadoSuppvHistorico } from '../../../entities/PaqueteHabiltiadoSuppvHistorico';
import { MunicipioService } from '../services/municipio/municipio.service';
import { UsuarioService } from '../usuario/usuario.service';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/municipio';
import { PuntoDistribucionHistorico } from '../../../entities/PuntoDistribucionHistorico';

import { NgForm } from "@angular/forms";

@Component({
  selector: 'app-historico-suppv',
  templateUrl: './historico-suppv.component.html',
  styleUrls: ['./historico-suppv.component.css'],
  styles: [`nz-select {
    width: 90%;
  }`]
})
export class HistoricoSuppvComponent implements OnInit {

  tituloPanel: string = 'Histórico de SUPPV';
  tituloModal: string = 'Migrado de datos beneficiaria';
  nroDocumento: string;
  total: number = 0;
  carga: Boolean = false;
  cargaPostgres: Boolean = true;
  verRegistroPuntoDistribucion: Boolean = false;
  verRegistroBeneficiaria: Boolean = false;

  personaSuppv: PersonaSuppvHistoricoSqlServer;
  personasSuppv: PersonaSuppvHistoricoSqlServer[];
  puntosDistribucion: PuntoDistribucionHistorico[];
  puntoDistribucion: PuntoDistribucionHistorico = new PuntoDistribucionHistorico();

  personaPostgres: PersonaSuppvHistoricoPostgres;
  personasPostgres: PersonaSuppvHistoricoPostgres[];
  tipoAreas: TipoArea[];
  paqueteHabilitado: PaqueteHabiltiadoSuppvHistorico = new PaqueteHabiltiadoSuppvHistorico();
  paquetesHabilitados: PaqueteHabiltiadoSuppvHistorico[];
  departamentos: Departamento[];
  departamento: Departamento
  municipios: Municipio[];

  fechaEntregaAnterior: Date

  modalOptions: NgbModalOptions;

  formularioEnviado = false;

  constructor(
    private historicoSuppvService: HistoricoSuppvService,
    private ngModal: NgbModal,
    private tipoAreaService: TipoAreaService,
    private municipiosServices: MunicipioService,
    private usuarioService: UsuarioService,
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
  }

  ngOnInit() {
    this.getTipoAreaActivos();
    this.getAllDepartamento();
    this.getAllPuntoDistribucionHistorico();
    this.personasSuppv = [];
  }

  getBuscarPersonaPostgres() {
    this.total = 0;
    this.carga = true;
    this.personaSuppv = new PersonaSuppvHistoricoSqlServer();
    this.personaPostgres = new PersonaSuppvHistoricoPostgres();

    this.historicoSuppvService.getBuscarPersonaPostgres(this.nroDocumento)
    .subscribe(response => {
      this.personasSuppv = response;
      this.total = response.length;
      this.cargaPostgres = true;

      if (this.total == 0) {
        this.getBuscarPersonaSqlServer();
      } else {
        this.carga = false;
        
        this.personaPostgres.documentoIdentidad = this.personaSuppv.documentoIdentidad;
        this.personaPostgres.primerNombre = this.personaSuppv.primerNombre;
        this.personaPostgres.segundoNombre = this.personaSuppv.segundoNombre;
        this.personaPostgres.tercerNombre = this.personaSuppv.tercerNombre;
        this.personaPostgres.primerApellido = this.personaSuppv.primerApellido;
        this.personaPostgres.segundoApellido = this.personaSuppv.segundoApellido;
        this.personaPostgres.tercerApellido = this.personaSuppv.tercerApellido;
        this.personaPostgres.fechaNacimiento = this.personaSuppv.fechaNacimiento;
      }
    });
  }

  getBuscarPersonaSqlServer() {
    this.historicoSuppvService.getBuscarPersonaSqlServer(this.nroDocumento)
    .subscribe(response => {
      this.personasSuppv = response;
      this.total = response.length;
      this.carga = false;
      this.cargaPostgres = false;
    });
  }

  modalPersona(mPersona, persona) {
    this.personaPostgres = persona;
    this.ngModal.open(mPersona, this.modalOptions);
    this.tituloModal = 'Registro de Beneficiaria';
  }

  modalNuevaPersona(mNuevaPersona) {
    this.personaPostgres = new PersonaSuppvHistoricoPostgres();
    this.ngModal.open(mNuevaPersona, this.modalOptions);
    this.tituloModal = 'Registro de Beneficiaria'; 
  }

  modalPaquete(mPaquete, persona) {
    this.personaPostgres = persona;
    this.getAllPaquetesHabilitadosByPersona();
    this.ngModal.open(mPaquete, this.modalOptions);
    this.tituloModal = 'Registro de Paquetes';
  }

  registrar(form: NgForm) {
    if (!this.formularioEnviado) {
      this.formularioEnviado = true;
      this.historicoSuppvService.createPersona(this.personaPostgres)
        .subscribe((response) => {
          if(response.status==200){
            swal.fire('Alerta', response.mensaje, 'warning');
          } else if (response.status==201) {
            swal.fire('Creación!', `${response.mensaje}`, 'success');
            this.getBuscarPersonaPostgres();
          } else {
            swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
          }
          this.formularioEnviado = false;
          this.ngModal.dismissAll();
        });
    }
  }

  registrarPaquete(from: NgForm) {

    const formatoFechaSeguro = (cadena) => {
        const partes = cadena.split("-");
        let anio = Number(partes[0]); // ⚠️ Aquí el año está en la primera posición, lo corregimos
        const mes = Number(partes[1]) - 1; // Ajuste porque JavaScript usa base 0 para meses
        const dia = Number(partes[2]); // ⚠️ Aquí el día está en la última posición, lo corregimos

        if (anio < 100) {
            anio += 2000; // Si el año es menor a 100, asumimos que pertenece al siglo XXI
        }

        return new Date(anio, mes, dia);
    };

    const fechaEntrega = formatoFechaSeguro(this.paqueteHabilitado.fechaEntrega);

    // Asumiendo que 'desde' ya es un objeto Date obtenido de tu función formatoFechaSeguro
    const añoDesde = fechaEntrega.getFullYear();

    this.fechaEntregaAnterior = this.paqueteHabilitado.fechaEntrega;

    if (añoDesde > 2018 && añoDesde < 2024) {
        this.verRegistroBeneficiaria = true;

        if (!this.formularioEnviado) {
          this.paqueteHabilitado.persona = this.personaPostgres;
      
          if(this.paqueteHabilitado.puntoDistribucionHistorico == null){
            swal.fire('Alerta!', `<b>Debe seleccionar un punto de distribución</b> `, 'warning');
          } else {
            this.paqueteHabilitado.fechaEntrega = fechaEntrega;
            this.formularioEnviado = true;
            this.historicoSuppvService.createPaquete(this.paqueteHabilitado)
            .subscribe((response) => {
                if(response.status==200){
                  swal.fire('Alerta', response.mensaje, 'warning');
                } else if (response.status==201) {
                  swal.fire('Creación!', `${response.mensaje}`, 'success');
                  this.getAllPaquetesHabilitadosByPersona();
                } else {
                  swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
                }
                this.paqueteHabilitado.fechaEntrega = this.fechaEntregaAnterior;
                this.formularioEnviado = false;
                this.verRegistroBeneficiaria = false;
            });
          }
        }
    } else {
        swal.fire('Alerta', `<b>Mensaje</b> : El año ${añoDesde} NO es válido. Debe ser mayor que 2018 y menor que 2024.`, 'warning');
    }
  }

  getAllPaquetesHabilitadosByPersona () {
    this.historicoSuppvService.getPaquetesHabilitadosByPersona(this.personaPostgres.id).subscribe((response) => {
      this.paquetesHabilitados = response;
    });
  }

  getTipoAreaActivos() {
    this.tipoAreaService.getAllTipoAreaActivos().subscribe((response) => {
      this.tipoAreas = response;  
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

  createPuntoDistribucion() {
    this.historicoSuppvService.createPuntoDistribucion(this.puntoDistribucion)
      .subscribe((response) => {
        swal.fire('Creación!', `${response.mensaje}`, 'success');
        this.getAllPuntoDistribucionHistorico();
        this.verRegistroPuntoDistribucion = false;
        this.verRegistroBeneficiaria = false;
      });
  }

  getAllPuntoDistribucionHistorico () {
    this.historicoSuppvService.getPuntoDistribucionHistorico().subscribe((response) => {
      this.puntosDistribucion = response;
    });
  }

  nuevoPuntoDistribucion () {
    this.verRegistroPuntoDistribucion = true;
    this.verRegistroBeneficiaria = true;
  }

  cancelarRegistro () {
    this.verRegistroPuntoDistribucion = false;
    this.verRegistroBeneficiaria = false;
  }

  close() {
    this.ngModal.dismissAll();
  }

}
