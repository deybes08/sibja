import { Component, OnInit } from '@angular/core';
import { SintesisService } from './sintesis.service';
import Swal from 'sweetalert2';

import { HttpClient } from '@angular/common/http';
import { PersonaBjaDto } from '../../../../entities/Dto/PersonaBjaDto';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { SintesisTitularesModificadosDTO } from '../../../../entities/Dto/SintesisTitularesModificadosDTO';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { BeneficiarioService } from '../../suupv/beneficiario/beneficiario.service';
import { TipoDocumentoService } from '../../services/tipo-documento/tipo-documento.service';
import { GeneroService } from '../../services/genero/genero.service';
import { PaisService } from '../../services/pais/pais.service';
import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';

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

  modalOptions: NgbModalOptions;

  constructor(
    private sintesisService: SintesisService, 
    private ngModal: NgbModal,
    private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,
    private generoService: GeneroService,
    private paisService: PaisService,
    private http: HttpClient,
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

  close() {
    this.ngModal.dismissAll();
  }

}
