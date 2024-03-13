import { Component, OnInit } from '@angular/core';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { BuscarBeneficiario } from '../../../../entities/suppv/Parametros/buscarBeneficiario';
import swal from 'sweetalert2';
import { Pais } from '../../../../entities/pais';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoDocumentoService } from '../../services/tipo-documento/tipo-documento.service';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { GeneroService } from '../../services/genero/genero.service';
import { Genero } from '../../../../entities/genero';
import { PaisService } from '../../services/pais/pais.service';
import { set } from 'd3';
import { FormularioSuppvDTO } from '../../../../entities/suppv/formularioSuppvDTO';
import { FormularioDto } from '../../../../entities/suppv/Dto/DatosFormulariosSuppv';
import { Console } from 'console';

@Component({
  selector: 'app-actualizar-datos',
  templateUrl: './actualizar-datos.component.html',
  styleUrls: ['./actualizar-datos.component.css'],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class ActualizarDatosComponent implements OnInit {

  beneficiarios: Beneficiario[];
  
  beneficiario: Beneficiario = new Beneficiario();
  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];

  carga: Boolean = false;
  total: number = 0;
  edadPersona: string;
  menorDeEdadMensaje: string;
  origen: string;
  verElementosExtranjero: Boolean = false;
  verElementosComplemento: Boolean = false;
  verElementosExpedido: Boolean = false;

  tituloModal: string;
  tituloPanel: string = 'Actualizar datos de la beneficiaria';
  pais: Pais;
  modalOptions: NgbModalOptions;
  modalOptions1: NgbModalOptions;
  formularios: FormularioDto[];
  formulario:FormularioDto = new FormularioDto();


  constructor(
    private ngModal: NgbModal,
    private beneficiarioService: BeneficiarioService,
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

    this.modalOptions1= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
  }

  getBeneficiario() {
    this.beneficiarios = [];

    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {
      this.carga = true;
      this.beneficiarioService.getGestanteV3(this.buscarBeneficiario)
      .subscribe((response) => {   
        this.carga = false; 
        if(response.beneficiario[0].idpersona == null){
          swal.fire(
            "Alerta!!",
            `<b>No se puede editar </b> : no cuenta con registro de SUPPV `,
            "warning"
          );          
        }
        else{
             
          this.beneficiarios= response.beneficiario;
          this.beneficiarios
        //  this.beneficiarios= response.beneficiario;
        this.total = response.beneficiario.length;
        this.edadPersona = response.edadCadena;
        this.menorDeEdadMensaje = response.menorDeEdadMensaje;
        this.origen = response.origen;
        }
        if(response.repetido=='si'){
          swal.fire(
            "Alerta - Registro Repetido",
            `${response.mensaje}`,
            "warning"
          );
        }

      });
    }
    else {
      swal.fire(
        "Alerta!!",
        `<b>Los campos</b> : Número de documento y Fecha de nacimiento no deben estar vacios`,
        "warning"
      );
    }    
  }

  verificarGestante(item, verificar) {
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
    this.tituloModal = "Actualizar datos de la beneficiaria";
    this.beneficiario = item;  
    this.verElementosComplemento=true;
    if(this.beneficiario.tipoDocumento.idTipoDocumento == 1){
      this.verElementosExpedido= true;
    } 
    else {
    this.verElementosExpedido = false;
    }
    this.ngModal.open(verificar, this.modalOptions);   
  }
  updateBeneficiario(): void {
    this.beneficiarioService.updateBeneficiario(this.beneficiario).subscribe((response) => {
      this.ngModal.dismissAll();
      this.getBeneficiario();
      swal.fire(
        "Nuevo Registro",
        `<b>${response.nombre} </b> : ${response.mensaje} </br> <b> Sedem: </b>  ${response.beneficiario.body.message}`,
        "success"
      );
    });
  }

  verificarNroFormulario(item, verificarFormulario) { 
    this.tituloModal = "Datos del Formulario ";
    this.beneficiario = item;
    this.beneficiarioService.findBeneficiarioFormulario(this.beneficiario.idpersona)
    .subscribe((response) => {    
      this.carga = false; 
       if(response['formulario'][0].idSuppv == null){  
       swal.fire(
          "Alerta!!",
          `<b>No se puede editar </b> : no cuenta con registro de numero de formulario `,
          "warning"
        );          
      }
      else{
           this.formularios = response['formulario'][0];           
           this.ngModal.open(verificarFormulario, this.modalOptions1);   
      }
    }); 
  }

  actualizarFormulario(): void {
    this.beneficiarioService.updateFormulario(this.formularios).subscribe((response) => {    
      this.ngModal.dismissAll();
      this.getBeneficiario();
      swal.fire(
        "El Numero de Formulario Actualizado es :",
        `<b>${response.causa.numeroFormularioSuppv} </b></br>`,
        "success"
      );
    });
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

  validarCamposTipoDocumento(tipoDocumento) {

    let pais: Pais = {
      idPais: 23,
      descripcionPais: "BOLIVIA",
      estado: true
    };
    if(tipoDocumento.idTipoDocumento == 3){
      this.verElementosExtranjero=true;      
      this.beneficiario.pais = null;
      this.pais = null;
    }else{
      this.verElementosExtranjero=false;
      this.beneficiario.pais = pais;
      this.pais = pais;
    }
    if(tipoDocumento.idTipoDocumento == 1) {
      this.verElementosComplemento = true;
      this.verElementosExpedido = true;
      console.log(this.beneficiario.extension)
    } else if(tipoDocumento.idTipoDocumento == 5 || tipoDocumento.idTipoDocumento == 4){
      this.verElementosComplemento = true;
      this.verElementosExpedido = false;
      this.beneficiario.extension = '';
    }else {
      this.verElementosComplemento = false;
      this.verElementosExpedido = false;
      this.beneficiario.complemento = '';
      this.beneficiario.extension = '';
    }
  }
  compararTipoDocumento(o1: TipoDocumento, o2: TipoDocumento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoDocumento === o2.idTipoDocumento;
  }
  compararGenero(o1: Genero, o2: Genero): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }
  compararPais(o1: Pais, o2: Pais): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPais === o2.idPais;
  }

  close() {
    this.beneficiario = null;
    this.ngModal.dismissAll();
  }
}
