import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { Router } from '@angular/router';
import { TipoArea } from '../../../../../entities/suppv/TipoArea';
import { Departamento } from '../../../../../entities/departamento';
import { Municipio } from '../../../../../entities/municipio';
import { FormularioSuppvDTO } from '../../../../../entities/suppv/formularioSuppvDTO';
import { Usuario } from '../../../../../entities/usuario';
import { LoginService } from '../../../login/login.service';
import { DepartamentoService } from '../../../services/departamento/departamento.service';
import { MunicipioService } from '../../../services/municipio/municipio.service';
import { TipoAreaService } from '../../tipo-area/tipo-area.service';
import { SaneamientoService } from '../saneamiento.service';
import swal from 'sweetalert2';
import { BeneficiarioService } from '../../beneficiario/beneficiario.service';
import { BeneficiarioSuppvDTO } from '../../../../../entities/suppv/beneficiarioSuppvDTO';
import { Beneficiario } from '../../../../../entities/bja/beneficiario';
import { BuscarBeneficiario } from '../../../../../entities/suppv/Parametros/buscarBeneficiario';
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbDatepickerI18n, NgbDateParserFormatter } from "@ng-bootstrap/ng-bootstrap";
import { TipoDocumentoService } from '../../../services/tipo-documento/tipo-documento.service';
import { GeneroService } from '../../../services/genero/genero.service';
import { PaisService } from '../../../services/pais/pais.service';
import { TipoDocumento } from '../../../../../entities/tipodocumento';
import { Genero } from '../../../../../entities/genero';
import { Pais } from '../../../../../entities/pais';
import { CorresponsabilidadSuppvService } from '../../../services/corresponsabilidad-suppv/corresponsabilidad-suppv.service';
import { EmbarazoDTO } from '../../../../../entities/bja/embarazoDTO';

@Component({
  selector: 'app-correcionFormulario',
  templateUrl: './correcionFormulario.component.html',
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class CorrecionFormularioComponent implements OnInit{

  tituloPanel: String = "Correccion de Formulario";
  dusuario: Usuario = new Usuario();
  dFormularioSuppvDTO: FormularioSuppvDTO;
  dbeneficiario: BeneficiarioSuppvDTO;
  dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbarazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  mostrar: Boolean = false; 
  ddepartamentos: Departamento[];
  ddepartamento: Departamento;
  dmunicipios: Municipio[];
  dmunicipio: Municipio;
  dtipoAreas: TipoArea[];
  dtipoArea: TipoArea;
  verFormulario: Boolean = false; 

  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
  beneficiario: Beneficiario = new Beneficiario();
  edadPersona: string;
  menorDeEdadMensaje: string;
  origen: string;
  modalOptions: NgbModalOptions;
  tituloModal: string;
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  verElementosComplemento: Boolean = false;
  verElementosExpedido: Boolean = false;
  verElementosExtranjero: Boolean = false;
  embarazo: EmbarazoDTO = new EmbarazoDTO();
  cronograma: any = [];

  @ViewChild('verificar', { static: false }) modverificar;

  constructor(private loginService : LoginService, private ngModal: NgbModal, private departamentoService: DepartamentoService,
    private saneamientoService: SaneamientoService, private router: Router, private municipioService: MunicipioService,
    private tipoAreaService: TipoAreaService, private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,private generoService: GeneroService,
    private paisService: PaisService, private corresponsabilidadSuppvService: CorresponsabilidadSuppvService) { 

      this.modalOptions = {
        backdrop: "static",
        backdropClass: "customBackdrop",
        keyboard: false,
        size: "xl",
      };
    }

  
  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;

    const params = history.state;
    if(params.key == undefined){
      this.router.navigate(['saneamiento'])
    }

    this.dFormularioSuppvDTO = params.formulario;
    this.dbeneficiario = params.beneficiario;

    console.info('Formulario',this.dFormularioSuppvDTO)
    console.info('beneficiario',this.dbeneficiario)

    this.getBeneficiario();
    this.getEmbarazoBeneficiaria();
  }

  volver(){
    this.router.navigate(['saneamiento']);
  }

  getBeneficiario() {

    this.buscarBeneficiario.nroDocumento = this.dbeneficiario.documentoIdentidad;
    this.buscarBeneficiario.complemento = undefined;
    this.buscarBeneficiario.fechaNacimiento = this.dbeneficiario.fechaNacimiento;

    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {

      this.beneficiarioService.getGestanteV3(this.buscarBeneficiario)
      .subscribe((response) => { 
        if(response.origen == 'Postgres') {
          //beneficiario registrado
          this.verFormulario=true;
          this.beneficiario= response.beneficiario[0]; 
        } else {
          //beneficiario no registrado
          this.verFormulario=false;

          if(response.repetido=='si'){
            swal.fire(
              "Alerta - Registro Repetido",
              `${response.mensaje}`,
              "warning"
            );
          }else{
            console.info('beneficiarioGestante',response)
            this.beneficiario= response.beneficiario[0]; 
            this.edadPersona = response.edadCadena;
            this.menorDeEdadMensaje = response.menorDeEdadMensaje;
            this.origen = response.origen;
            this.verificarGestante(this.beneficiario, this.modverificar);
          }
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

  verificarGestante(item, verificar) {
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
    this.tituloModal = "Verificar Datos de la Gestante";
    this.beneficiario = item;  

    if(this.origen!='Postgres') {
      this.beneficiario.tipoDocumento = null;
      this.beneficiario.pais = null;
      this.beneficiario.pioc = null;
    } else {
      this.beneficiario = item;
    }

    this.ngModal.open(verificar, this.modalOptions);   
  }

  validarCamposTipoDocumento(tipoDocumento) {
    if(tipoDocumento.idTipoDocumento == 3){
      this.verElementosExtranjero=true;
    }else{
      this.verElementosExtranjero=false;
    }
    if(tipoDocumento.idTipoDocumento == 1) {
      this.verElementosComplemento = true;
      this.verElementosExpedido = true;
    } else if(tipoDocumento.idTipoDocumento == 5 || tipoDocumento.idTipoDocumento == 4){
      this.verElementosComplemento = true;
      this.verElementosExpedido = false;
    }else {
      this.verElementosComplemento = false;
      this.verElementosExpedido = false;
      this.beneficiario.complemento = '';
      this.beneficiario.extension = '';
    }
  }

  createBeneficiario(): void {
    this.beneficiarioService.createBeneficiario(this.beneficiario).subscribe((response) => {
      this.ngModal.dismissAll();
      this.verFormulario = true;
      console.log('beneficiario', response)
      this.beneficiario = response.beneficiario;
      swal.fire(
        "Nuevo Registro",
        `<b>${response.beneficiario.nombres}</b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  getEmbarazoBeneficiaria() {
    this.corresponsabilidadSuppvService.getfindBuscarCorresponsabilidadMadre
    (this.dbeneficiario.idMadre,this.dbeneficiario.formularios[0].fum,this.dbeneficiario.formularios[0].nroEmbarazo).subscribe((response) => {
      this.embarazo = response.corresponsabilidad;
      console.info('embarazo', this.embarazo);
      this.embarazo.idCorresponsabilidad = response.corresponsabilidad.id;
    });
  }

  nuevoFormulario(){
    this.mostrar = true;
    this.getDepartamentosUsuario(this.dusuario);
    this.getAllTipoPaquete();
  }

  getDepartamentosUsuario(dusuario) { 
    this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
    });
  }

  getAllMunicipios(departamento) {    
    if(departamento === undefined || departamento === "undefined"){
      this.dmunicipios = [];
    }else{
      this.municipioService.getMunicipioXDepartamento(departamento)
      .subscribe((response) => {
        this.dmunicipios = response;
      });
   }
  }

  getAllTipoPaquete() { 
    this.tipoAreaService.getAllTipoArea()
    .subscribe((response) => {
      this.dtipoAreas = response;
    });
  } 

  elegir(formulario,paq){

    this.dFormularioNuevoSuppv.nroFormulario = formulario.nroFormulario;
    this.dFormularioNuevoSuppv.fum = formulario.fum;
    this.dFormularioNuevoSuppv.nroEmbarazo = formulario.nroEmbarazo;

    console.log('formulario', formulario);

    let paquete = {nroPaq:0, fechaControl:"", establecimiento:"", medico:"", tipoCalculo:""};

    switch (paq) {
      case 'paq1':
        paquete = {nroPaq:1, fechaControl:formulario.paquete1, establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:"mensual"};
        this.generarCronograma(formulario);
        break;
      case 'paq2':
        paquete = {nroPaq:2, fechaControl:formulario.paquete2, establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:"mensual"};
        this.generarCronograma(formulario);
        break;
      case 'paq3':
        paquete = {nroPaq:3, fechaControl:formulario.paquete3, establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:"mensual"};
        this.generarCronograma(formulario);
        break;
      case 'paq4':
        paquete = {nroPaq:4, fechaControl:formulario.paquete4, establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:"mensual"};
        this.generarCronograma(formulario);
        break;
    }
    /*let index = this.dFormularioNuevoSuppv.paquetes.indexOf(paquete);
    console.log(index)
   this.dFormularioNuevoSuppv.paquetes.splice(index,0);*/

    this.dFormularioNuevoSuppv.paquetes.push(paquete);

  }

  quitar(formulario){
    let index = this.dFormularioNuevoSuppv.paquetes.indexOf(formulario);
    this.dFormularioNuevoSuppv.paquetes.splice(index,1);
  }

  generarCronograma(formulario) {
    this.cronograma = [];
    this.cronogramaGestacionalService.getCronograma(formulario.fechaControl, formulario.fum).subscribe((response) => {
      if(response.codigo==1){
        this.cronograma = response.cronogramaGestacional;
        console.log('cronograma', response);

      }else{
        swal.fire('Alerta!', response.mensaje, 'warning');
      }      
    });    
  }

  registrarEmbarazo() {
    this.embarazo.fechaControl = this.fechaControl;
    this.embarazo.idPersona = this.idpersona;
    
    this.embarazoService.createEmbarazo(this.embarazo).subscribe((response) => {
      for (let i = 0; i < this.cronograma.length; i++) {
        const fila = this.cronograma[i];
        if(fila.nroPaquete!=null){
          this.cronogramaGestacionalService.createCronograma(fila, response.subsidio.idSubsidio).subscribe((response) => {
          });        
        } 
      }
      this.router.navigate(
        [`/registroControlPaquete/${this.idpersona}/${response.subsidio.idSubsidio}/${response.controlSubsidio.idControlSubsidio}`]
      );      
    });
  }

  guardarFormulario(){
    
    swal.fire('Guardado!', `Se Gurdaron los datos correctamente`, 'success');
    this.mostrar = false;
    this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbarazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  }

  cancelarFormulario(){
    this.mostrar = false;
    this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbarazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  }

}

