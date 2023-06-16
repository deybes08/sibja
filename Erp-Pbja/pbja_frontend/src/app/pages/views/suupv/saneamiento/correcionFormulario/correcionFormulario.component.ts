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
import { EmbarazoService } from '../../../services/embarazo/embarazo.service';
import { CronograGestacionalService } from '../../../services/cronograma-gestacional/cronograma-gestacional.service';
import { AsignacionTitularSuppvDTO } from '../../../../../entities/suppv/asignacionTitularSuppvDTO';
import { AsignacionTitularSuppvService } from '../../../services/asignacion-titular-suppv/asignacion-titular-suppv.service';
import { PaqueteHabilitadoDTO } from '../../../../../entities/suppv/paqueteHabilitadoDTO';
import { SubsidioService } from '../../../services/subsidio/subsidio.service';
import { PaqueteHabilitadoService } from '../../../services/paquete-habilitado/paquete-habilitado.service';
import { Subsidio } from '../../../../../entities/suppv/subsidio';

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
  cronograma = [];
  asignacionTitularSuppvDTO: AsignacionTitularSuppvDTO=new AsignacionTitularSuppvDTO(); 
  subsidio:Subsidio =new Subsidio();
  paqueteHabilitadoDTO:PaqueteHabilitadoDTO=new PaqueteHabilitadoDTO();

  @ViewChild('verificar', { static: false }) modverificar;

  constructor(private loginService : LoginService, private ngModal: NgbModal, private departamentoService: DepartamentoService,
    private saneamientoService: SaneamientoService, private router: Router, private municipioService: MunicipioService,
    private tipoAreaService: TipoAreaService, private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,private generoService: GeneroService,
    private paisService: PaisService, private corresponsabilidadSuppvService: CorresponsabilidadSuppvService,
    private embarazoService: EmbarazoService, private cronogramaGestacionalService: CronograGestacionalService,
    private asignacionTitularSuppvService: AsignacionTitularSuppvService, private subsidioService: SubsidioService,
    private paqueteHabilitadoService: PaqueteHabilitadoService) { 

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


  /*start record beneficiary*/ 
  getBeneficiario(){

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

  /*end record beneficiary*/ 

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
   /* this.cronograma = []
    this.dFormularioNuevoSuppv.paquetes = [];*/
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

  elegir(formulario, fechaControl, paq){

    this.dFormularioNuevoSuppv.nroFormulario = formulario.nroFormulario;
    this.dFormularioNuevoSuppv.fum = formulario.fum;
    this.dFormularioNuevoSuppv.nroEmbarazo = formulario.nroEmbarazo;

    console.log('formulario', formulario);

    const tipoEdadGestacional = [{nombre_tipo:'MENSUAL'},{nombre_tipo:'SEMANAL'}];
    let paquete = {nroPaq:0, fechaControl:"", establecimiento:"", medico:"", tipoCalculo:""};

    for (let i = 0; i <= tipoEdadGestacional.length-1; i++) {
      var cronogramaPaquete = null;
      this.cronogramaGestacionalService.getCronogramaxTipo(fechaControl, formulario.fum, tipoEdadGestacional[i].nombre_tipo).subscribe((response) => {
        if(response.codigo==1){          
          cronogramaPaquete = response.cronogramaGestacional.find(data => data.nroPaquete == paq && data.fechaControl == fechaControl)

          if(cronogramaPaquete != null){
            paquete = {nroPaq:paq, fechaControl:fechaControl, establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:tipoEdadGestacional[i].nombre_tipo};
            this.agregarCronogramaPaquete(cronogramaPaquete, paquete, paq);
            i = tipoEdadGestacional.length;   
          }

        }else{
          swal.fire('Alerta!', response.mensaje, 'warning');
        }      
      });  
    }
  }

  agregarCronogramaPaquete(cronograma, paquete, paq){

    console.log('verificar INgreso', cronograma);
            
    const cronogramaindex = this.cronograma.indexOf(this.cronograma.find(data => data.nroPaquete == paq))         
    console.log('cronogramaindex', cronogramaindex);
    if(cronogramaindex != -1){
      this.cronograma.splice(cronogramaindex,1);
      this.cronograma.splice(cronogramaindex,0,cronograma);
    }else{
      this.cronograma.push(cronograma);
    }            
    console.log('cronograma', this.cronograma);

    const paqueteindex = this.dFormularioNuevoSuppv.paquetes.indexOf(this.dFormularioNuevoSuppv.paquetes.find(data => data.nroPaq == paq))      
    console.log('paqueteindex', paqueteindex);   
    if(paqueteindex != -1){
      this.dFormularioNuevoSuppv.paquetes.splice(paqueteindex,1);
      this.dFormularioNuevoSuppv.paquetes.splice(paqueteindex,0,paquete);
    }else{
      this.dFormularioNuevoSuppv.paquetes.push(paquete);
    }    
    console.log('paquete', this.dFormularioNuevoSuppv.paquetes);
  }


  quitar(paquete){
    const cronogramaindex = this.cronograma.indexOf(this.cronograma.find(data => data.nroPaquete == paquete.nroPaq));
    const paqueteindex = this.dFormularioNuevoSuppv.paquetes.indexOf(paquete);
    this.cronograma.splice(cronogramaindex,1);
    this.dFormularioNuevoSuppv.paquetes.splice(paqueteindex,1);
  }

  /*generarCronograma(fechaControl, npaq, formulario) {
    this.cronograma = [];
    const tipoEdadGestacional = [{nombre_tipo:'SEMANAL'},{nombre_tipo:'MENSUAL'}];

    for (let i = 0; i <= tipoEdadGestacional.length-1; i++) {
      var cronogramaPaquete = null;
      this.cronogramaGestacionalService.getCronogramaxTipo(fechaControl, formulario.fum, tipoEdadGestacional[i].nombre_tipo).subscribe((response) => {
        if(response.codigo==1){          
          cronogramaPaquete = response.cronogramaGestacional.find(data => data.nroPaquete == npaq && data.fechaControl == fechaControl)

          if(cronogramaPaquete != null){
            console.log('verificar INgreso', cronogramaPaquete);
            this.cronograma.push(cronogramaPaquete);
            i = tipoEdadGestacional.length;            
            //cargar el tipo de calculo 


          }

        }else{
          swal.fire('Alerta!', response.mensaje, 'warning');
        }      
      });  
    }
  
  }*/

  guardarFormulario(){

    swal.fire({
      title: '<strong>Lea con Atencion!! <br> <u>DECLARACION JURADA</u> </strong>',
      html:
      ' <p>En calidad de servidor público dependiente del Ministerio de Salud y Deportes, declaro de manera voluntaria, '+
      ' que los datos proporcionados, por mi persona, dentro del presente registro son fidedignos, los mismos que '+
      ' tendrán la única finalidad de actualizar la base de datos de Recursos Humanos del Ministerio de Salud y Deportes. <br><br> '+
      ' En el marco de las atribuciones y competencias conferidas al Ministerio de Salud y Deportes autorizo a esta '+
      ' cartera de estado aplicar las sanciones pertinentes, si mi persona incurre en falta a la veracidad de la '+
      ' información proporcionada.</p> ',
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: '<i class="fa fa-check-circle"></i> Continuar',
      cancelButtonText:  '<i class="fa fa-times-circle"> Cancelar</i>',
      showClass: {
        popup: 'animate__animated animate__fadeInDown'
      },
      hideClass: {
        popup: 'animate__animated animate__fadeOutUp'
      },
      width:'50%',
      allowOutsideClick: false,
      allowEscapeKey: false,
      allowEnterKey :false
    })
    .then((result) => {
      if (result.value) {
        ///proceso de guarado de la informacion 
        swal.fire('Guardado!', `Se Gurdaron los datos correctamente`, 'success');
        this.mostrar = false;
        //this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbarazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
        this.registrarEmbarazo()
      }
    });   

  }

  
  registrarEmbarazo() {
    console.log('formulario', this.dFormularioNuevoSuppv.paquetes);
    console.log('fecha de controcontrol', this.dFormularioNuevoSuppv.paquetes.find(data => data.nroPaq < 4).fechaControl);
    console.log('idpersona', this.beneficiario.idpersona );
    this.embarazo.fechaControl = this.dFormularioNuevoSuppv.paquetes.find(data => data.nroPaq < 4).fechaControl;
    this.embarazo.idPersona = this.beneficiario.idpersona;
    
    this.embarazoService.createEmbarazo(this.embarazo).subscribe((response) => {
      for (let i = 0; i < this.cronograma.length; i++) {
        const fila = this.cronograma[i];
        if(fila.nroPaquete!=null){
          this.cronogramaGestacionalService.createCronograma(fila, response.subsidio.idSubsidio).subscribe((response) => {
          });      
          this.guardarPaquete();
        } 
      }
      /*this.router.navigate(
        [`/registroControlPaquete/${this.idpersona}/${response.subsidio.idSubsidio}/${response.controlSubsidio.idControlSubsidio}`]
      );*/  

      this.subsidio = response.subsidio;
      
      this.registrarTitularSuppv(this.beneficiario.idpersona, response.subsidio.idSubsidio);

      this.finalizarHabilitacion();
    });

  }

  registrarTitularSuppv(idPersona,idSubsidio){    
    this.asignacionTitularSuppvDTO.idPersona = idPersona;
    this.asignacionTitularSuppvDTO.idSubsidio = idSubsidio;
    this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppvDTO).subscribe((response) => {    
      console.log('titular registrado');
      /*this.router.navigate(
        [`/finalizado/${this.idpersona}/${this.idSubsidio}`]      
      );*/
    });
  }

 /* registrarPrimerPaquete(){
    this.paqueteHabilitadoDTO.idControlSubsidio= this.idControlSubsidio;
    this.paqueteHabilitadoDTO.idPersona= this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio = this.idSubsidio;
    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoDTO).subscribe((response) => {
      this.router.navigate(
        [`/personaAutorizada/${this.idpersona}/${this.idSubsidio}`]      
      );
    });
  }*/

  guardarPaquete(){
    this.paqueteHabilitadoDTO.fechaVigente=this.nuevoPaqueteForm.fechaVigente;
    this.paqueteHabilitadoDTO.idCentroSalud= this.nuevoPaqueteForm.idCentroSalud;
    this.paqueteHabilitadoDTO.idPersona=this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio= this.idSubsidio;
    this.paqueteHabilitadoDTO.idParametrica=this.nuevoPaqueteForm.idParametrica;
    this.paqueteHabilitadoDTO.numeroPaquete= this.paquete.numeroPaquete;
    this.paqueteHabilitadoDTO.fechaControl= this.nuevoPaqueteForm.fechaControl;
    
    this.paqueteHabilitadoService.createPaqueteHabilitadoDetalle(this.paqueteHabilitadoDTO).subscribe((response)=>{        
      this.close();
      this.obtenerPaquete();
      Swal.fire('Correcto', 'Se registró correctamente', 'success');
    });
  }


  finalizarHabilitacion(){
    this.subsidio.idSubsidio= this.idSubsidio;
    this.subsidioService.finalizarPrimeraHabilitacion(this.subsidio, this.idSubsidio).subscribe((response) => {
      this.close();
      this.router.navigate(
        [`${this.urlDetalle}/${this.idpersona}/${this.idSubsidio}`]      
      );
      Swal.fire('Correcto', 'La habilitación se finalizó correctamente', 'success');
    });
  }





  cancelarFormulario(){
    this.mostrar = false;
    this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbarazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  }

}

