import { Component, OnInit } from '@angular/core';
import Swal from 'sweetalert2';
import { SintesisService } from './sintesis.service';

import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { PersonaBjaDto } from '../../../../entities/Dto/PersonaBjaDto';
import { SintesisTitularesModificadosDTO } from '../../../../entities/Dto/SintesisTitularesModificadosDTO';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { GeneroService } from '../../services/genero/genero.service';
import { PaisService } from '../../services/pais/pais.service';
import { TipoDocumentoService } from '../../services/tipo-documento/tipo-documento.service';

@Component({
  selector: 'app-sintesis',
  templateUrl: './sintesis.component.html',
  styleUrls: ['./sintesis.component.css']
})
export class SintesisComponent implements OnInit {

  tituloPanel: String = 'Generar archivo .txt para sintesis TITULARES';
  nroDocumento: String;
  personas: PersonaBjaDto[];
  persona: PersonaBjaDto = new PersonaBjaDto();
  cargando: boolean = true;
  mostrarMensaje: boolean = false;
  mostrarTabla: boolean = false;
  mensajeBusqueda: String;
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  beneficiario: Beneficiario = new Beneficiario();
  tituloModal: String = 'Actualización de datos';
  sintesisMofificados: SintesisTitularesModificadosDTO[];
  verTercerApellido: boolean = false;

  modalOptions: NgbModalOptions;

  constructor(
    private sintesisService: SintesisService, 
    private ngModal: NgbModal,
    private tipoDocumentoService: TipoDocumentoService,
    private generoService: GeneroService,
    private paisService: PaisService,
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
  }

  ngOnInit() {
    this.getAllBeneficiariosModificados();
  }

  getSearchPersonaBja() {
    this.mostrarTabla = false;
    this.cargando = false;
    this.mostrarMensaje = false;
    this.persona = new PersonaBjaDto();

    this.sintesisService.getSearchPersonaBja(this.nroDocumento).subscribe((response) => {

      this.persona = response.persona;
      this.validarEstadoCivil();

      if(this.persona != null) {
        this.mostrarTabla = true;
        if(this.persona.expedido == 1) {
          this.persona.tipoDocumentoIdentidad = '2';
        } else if (this.persona.expedido == 2){
          this.persona.tipoDocumentoIdentidad = '1';
        } else if (this.persona.expedido != 1 && this.persona.expedido != 2) {
          this.persona.tipoDocumentoIdentidad = '0';
        }
      } else {
        this.mostrarTabla = false;
      }
      this.cargando = true;
    }, (e) => {
      this.cargando = true;
      this.mostrarMensaje = true;
      this.mensajeBusqueda = e;
    });
  }

  update(): void {
    this.sintesisService.updateBeneficiario(this.persona)
    .subscribe((response) => {
      this.close();
      Swal.fire('Actualización:',`${response.mensaje}`, 'success');
      this.getAllBeneficiariosModificados();
      this.getSearchPersonaBja();
    }, (e) => {
      this.close();
      Swal.fire('Alerta:',`${e}`, 'warning');
    });
  }

  getAllBeneficiariosModificados() {
    this.sintesisMofificados = []; 
    this.sintesisService.getSintesisModificados().subscribe((response) => {
      this.sintesisMofificados = response;
    });
  }

  abrirModal(verificar) {
    this.ngModal.open(verificar, this.modalOptions);
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response.filter(persona => persona.tipoDocumento != 'PASAPORTE');
    });
  }

  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }

  getAllPais() {
    this.paisService.getAllPais()
    .subscribe((response) => {
      this.paises = response;
    });
  }

  downloadTxtFile(): void {
    this.sintesisService.exportTxt().subscribe(response => {
      this.downloadFile(response);
    });
  }

  downloadFile(data: string): void {
    const blob = new Blob([data], { type: 'text/plain' });
    const url = window.URL.createObjectURL(blob);
    const anchor = document.createElement('a');
    anchor.href = url;
    anchor.download = 'data.txt'; // Nombre del archivo
    anchor.click();
    window.URL.revokeObjectURL(url);

    this.getAllBeneficiariosModificados();
  }

  validarEstadoCivil() {
    if (this.persona.idEstadoCivil == 2 || this.persona.idEstadoCivil == 3) {
      this.verTercerApellido = false;
    } else {
      this.verTercerApellido = true;
      this.persona.tercerApellido = "";
    }

    if (this.persona.idEstadoCivil==0){
      this.persona.idEstadoCivil = null;
    }
  }

  close() {
    this.ngModal.dismissAll();
  }

}
