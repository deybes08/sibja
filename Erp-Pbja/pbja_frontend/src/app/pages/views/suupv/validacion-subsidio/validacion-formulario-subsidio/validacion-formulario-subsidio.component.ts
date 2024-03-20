import { Component, OnInit, ViewChild } from '@angular/core';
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
import { ValidacionService } from '../../validacion/validacion.service';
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
import { ControlSubsidio } from '../../../../../entities/suppv/controlSubsidio';
import { CentroSaludService } from '../../../services/centro-salud/centro-salud.service';
import { CentroSalud } from '../../../../../entities/centroSalud';
import { PaqueteMigradoService } from './../../../services/paqueteMigrado/paqueteMigrado.service';
import { PaqueteMigrado } from './../../../../../entities/suppv/paqueteMigrado';
import { TipoEdadGestacional } from '../../../../../entities/suppv/TipoEdadGestacional';
import { dfechaActual, fecha, sumarDias } from '../../../../../config/constantes';
import { TipoEmbarazo } from '../../../../../entities/bja/tipoEmbarazo';
import { TipoEmbarazoService } from '../../tipo-embarazo/tipo-embarazo.service';
import { TipoEdadGestacionalService } from '../../tipo-edad-gestacional/tipo-edad-gestacional.service';

@Component({
  selector: 'app-validacionformulario',
  templateUrl: './validacion-formulario-subsidio.component.html',
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class ValidacionFormularioSubsidioComponent implements OnInit {

  tituloPanel: String = "Correccion de Formulario";
  dusuario: Usuario = new Usuario();
  dFormularioSuppvDTO: FormularioSuppvDTO;
  dbeneficiario: BeneficiarioSuppvDTO;
  dFormularioNuevoSuppv : any = {paquetes:[]};
  mostrar: Boolean = false;
  ddepartamentos: Departamento[];
  ddepartamento: Departamento;
  dmunicipios: Municipio[];
  dmunicipio: Municipio;
  dtipoAreas: TipoArea[];
  dtipoArea: TipoArea;
  verFormulario: Boolean = false;
  dcentroSaluds: CentroSalud[];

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
  pais: Pais;
  verElementosComplemento: Boolean = false;
  verElementosExpedido: Boolean = false;
  verElementosExtranjero: Boolean = false;
  embarazo: EmbarazoDTO = new EmbarazoDTO();
  cronograma = [];
  asignacionTitularSuppvDTO: AsignacionTitularSuppvDTO=new AsignacionTitularSuppvDTO();
  subsidio:Subsidio =new Subsidio();
  controlSubisidio: ControlSubsidio = new ControlSubsidio();
  paqueteHabilitadoDTO:PaqueteHabilitadoDTO=new PaqueteHabilitadoDTO();
  dpaquete: any;
  dcronogramas = [];
  dcronograma: any;
  tiposEmbarazos: TipoEmbarazo[] = [];
  dtipoEdadGestacionals : TipoEdadGestacional[];
  dpaqueteMigrado: PaqueteMigrado = new PaqueteMigrado();
  ddatosMigracions = [];

  @ViewChild('verificar', { static: false }) modverificar;
  dgestion: String;

  constructor(private loginService : LoginService, private ngModal: NgbModal, private departamentoService: DepartamentoService,
    private validacionService: ValidacionService, private router: Router, private municipioService: MunicipioService,
    private tipoAreaService: TipoAreaService, private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,private generoService: GeneroService, private tipoEmbarazoService: TipoEmbarazoService,
    private paisService: PaisService, private corresponsabilidadSuppvService: CorresponsabilidadSuppvService,
    private embarazoService: EmbarazoService, private cronogramaGestacionalService: CronograGestacionalService,
    private asignacionTitularSuppvService: AsignacionTitularSuppvService, private subsidioService: SubsidioService,
    private paqueteHabilitadoService: PaqueteHabilitadoService, private centroSaludService: CentroSaludService,
    private tipoEdadGestacionalService:TipoEdadGestacionalService, private paqueteMigradoService: PaqueteMigradoService) {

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
      this.router.navigate(['validacionSubsidio'])
    }
    this.dFormularioSuppvDTO = params.formulario;
    this.dbeneficiario = params.beneficiario;
    this.dgestion = params.gestion;

    this.getBeneficiario();
    this.getTipoEmbarazos();
    this.getAllCentroSaluds();
  }

  getAllDetalleFormulariosSuppv(){
    this.validacionService.getAllDetalleFormulariosSuppv(this.dgestion,this.dbeneficiario.idMadre)
    .subscribe((response) => {
      this.dFormularioSuppvDTO.detalleFormulario = response.detalleFormulariosSuppv;
    });
  }

  getAllCentroSaluds() {
    this.centroSaludService.getCentrosSaludAll()
    .subscribe((response) => {
      this.dcentroSaluds = response;
    });
  }

  getTipoEmbarazos() {
    this.tipoEmbarazoService.getAllTipoEmbarazo().subscribe((response) => {
      this.tiposEmbarazos = response;
      this.getEmbarazoBeneficiaria();
    });
  }

  volver(){
    this.router.navigate(['validacionSubsidio']);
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
          this.verFormulario=true;
          this.beneficiario= response.beneficiario[0];
          this.getAllDetalleFormulariosSuppv();
        } else {
          this.verFormulario=false;

          if(response.repetido=='si'){
            swal.fire(
              "Alerta - Registro Repetido",
              `${response.mensaje}`,
              "warning"
            );
          }else{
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
      this.pais = null;
      this.beneficiario.pioc = null;
    } else {
      this.beneficiario = item;
    }

    this.ngModal.open(verificar, this.modalOptions);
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

  close() {
    this.ngModal.dismissAll();
    this.router.navigate(['validacionSubsidio'], {
      state:{
        key:undefined,
        codEstablecimiento : null,
        gestion : null,
        dBeneficiarioSuppvDTO : null
      }
    });

  }

  createBeneficiario(): void {
    this.beneficiarioService.createBeneficiario(this.beneficiario).subscribe((response) => {
      this.ngModal.dismissAll();
      this.verFormulario = true;
      this.beneficiario = response.beneficiario;
      this.getAllDetalleFormulariosSuppv();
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

      this.embarazo = new EmbarazoDTO();
      this.embarazo.numeroEmbarazo = parseInt(response.corresponsabilidad.numeroEmbarazo);
      this.embarazo.fechaUltimaMenstruacion = response.corresponsabilidad.fechaUltimaMenstruacion;
      this.embarazo.fechaUltimoParto = response.corresponsabilidad.fechaUltimoParto;
      this.embarazo.talla = response.corresponsabilidad.talla;
      this.embarazo.idCorresponsabilidad = response.corresponsabilidad.id;

      if(response.corresponsabilidad == 0){
        this.embarazo.aro = false;
      }else{
        this.embarazo.aro = true;
      }
      this.embarazo.tipoEmbarazo = this.tiposEmbarazos.find(data => data.descripcion.toUpperCase === response.corresponsabilidad.embarazo.toUpperCase);
    });
  }

  nuevoFormulario(){
    this.mostrar = true;
    this.getDepartamentosUsuario(this.dusuario);
    this.getAllTipoPaquete();
    this.getAllTipoEdadGestacionalInactivos();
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
    this.tipoAreaService.getAllTipoAreaActivos()
    .subscribe((response) => {
      this.dtipoAreas = response;
    });
  }

  getAllTipoEdadGestacionalInactivos(){
    this.tipoEdadGestacionalService.getAllTipoEdadGestacionalActivos().subscribe((response) => {//cambiado a activos para cargar todos los cronogramas
      this.dtipoEdadGestacionals = response;

    })
  }

  elegir(formulario, fechaControl, paq){
    this.dFormularioNuevoSuppv.nroFormulario = formulario.nroFormulario;
    this.dFormularioNuevoSuppv.fum = formulario.fum;
    this.dFormularioNuevoSuppv.nroEmbarazo = formulario.nroEmbarazo;
    this.dFormularioNuevoSuppv.departamento = formulario.departamento;
    this.dFormularioNuevoSuppv.municipio = formulario.municipio;

    this.addDatosMigracion(formulario,paq);

    let paquete = {};
    let verificador = 0;
    for (let i = 0; i < this.dtipoEdadGestacionals.length; i++) {
      var cronogramaPaquete = null;
      this.cronogramaGestacionalService.getCronogramaxTipo(fechaControl, formulario.fum, this.dtipoEdadGestacionals[i].nombreTipo).subscribe((response) => {
        if(response.codigo == 1){
          cronogramaPaquete = response.cronogramaGestacional.find(data => data.nroPaquete == paq && data.fechaControl == fechaControl)

          if(cronogramaPaquete != null){
            console.info('cronograma Paquete con cronograma',cronogramaPaquete)
            this.dcronogramas = response.cronogramaGestacional;
            console.info('respuesta cronograma gestacional con cronograma',this.dcronogramas)

            const idCentroSalud = (this.dcentroSaluds.find(data => data.codigo == formulario.codigoCentroSalud)).idCentroSalud;
            paquete = {nroPaq:paq, fechaControl:fechaControl, idCentroSalud: idCentroSalud,establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:this.dtipoEdadGestacionals[i].nombreTipo};

            this.agregarCronogramaPaquete(cronogramaPaquete, paquete, paq);
            i = this.dtipoEdadGestacionals.length;
          }
          console.log('cronograma paquete estado',cronogramaPaquete)

        }else{
          if(i == (this.dtipoEdadGestacionals.length - 1)){
            //swal.fire('Alerta!', response.mensaje, 'warning');
            console.info('La fecha de control no pertenece al Cronograma:', fechaControl + '-' + this.dtipoEdadGestacionals[i].nombreTipo);
          }

          /* else{
            ///corregir esta lalamda ya que si ya fue marcado en anterior no deberia entrar por aca para no ocacionar doble marcado o mover a otro nivel mas talvez moviendo despues de respuesta a 1 y verificando que no este el paquet 
            if(verificador === 0){
              cronogramaPaquete = response.cronogramaGestacional.find(data => data.nroPaquete == paq)
              cronogramaPaquete.fechaControl = fechaControl;  
               
              console.info('respuesta cronograma gestacional sin cronograma',response.cronogramaGestacional)
              for (let p = 0; p < response.cronogramaGestacional.length; p++) {
                if(paq === response.cronogramaGestacional[p].nroPaquete){
                  response.cronogramaGestacional[p].fechaControl = fechaControl;
                }else{
                  response.cronogramaGestacional[p].fechaControl = null;
                }
              }

              this.dcronogramas = response.cronogramaGestacional; 

              console.info('respuesta cronograma gestacional sin cronograma corregido',this.dcronogramas)

              const idCentroSalud = (this.dcentroSaluds.find(data => data.codigo == formulario.codigoCentroSalud)).idCentroSalud;
              paquete = {nroPaq:paq, fechaControl:fechaControl, idCentroSalud: idCentroSalud,establecimiento:formulario.centroSalud, medico:formulario.medico, tipoCalculo:'WARA'};
  
              this.agregarCronogramaPaquete(cronogramaPaquete, paquete, paq);
              i = this.dtipoEdadGestacionals.length;
              verificador = 1;
            }
          }
           */
        }
      });
    }
  }

  agregarCronogramaPaquete(cronograma, paquete, paq){

    const cronogramaindex = this.cronograma.indexOf(this.cronograma.find(data => data.nroPaquete == paq))

    if(cronogramaindex != -1){
      this.cronograma.splice(cronogramaindex,1);
      this.cronograma.splice(cronogramaindex,0,cronograma);
    }else{
      this.cronograma.push(cronograma);
    }

    const paqueteindex = this.dFormularioNuevoSuppv.paquetes.indexOf(this.dFormularioNuevoSuppv.paquetes.find(data => data.nroPaq == paq))
    if(paqueteindex != -1){
      this.dFormularioNuevoSuppv.paquetes.splice(paqueteindex,1);
      this.dFormularioNuevoSuppv.paquetes.splice(paqueteindex,0,paquete);
    }else{
      this.dFormularioNuevoSuppv.paquetes.push(paquete);
    }
  }

  quitar(paquete){
    const cronogramaindex = this.cronograma.indexOf(this.cronograma.find(data => data.nroPaquete == paquete.nroPaq));
    const paqueteindex = this.dFormularioNuevoSuppv.paquetes.indexOf(paquete);
    const datoMigracionindex = this.ddatosMigracions.indexOf(this.ddatosMigracions.find(data => data.nroPaq == paquete.nroPaq))
    this.cronograma.splice(cronogramaindex,1);
    this.dFormularioNuevoSuppv.paquetes.splice(paqueteindex,1);
    this.ddatosMigracions.splice(datoMigracionindex,1);
  }

  addDatosMigracion(formulario,nropaq){
    const datoMigracionindex = this.ddatosMigracions.indexOf(this.ddatosMigracions.find(data => data.nroPaq == nropaq))
    if(datoMigracionindex != -1){
      this.ddatosMigracions.splice(datoMigracionindex,1);
      this.ddatosMigracions.splice(datoMigracionindex,0,{formulario,nroPaq:nropaq});
    }else{
      this.ddatosMigracions.push({formulario,nroPaq:nropaq});
    }
  }

  updatePaquetesWara(paquetes,idparametrica){
    console.log('paquetes a cambiar',paquetes)

    let dias ;

    if(idparametrica == 24){
      dias=90;
    }else{
      dias=45;
    }
console.log('dias',dias);
    for (let a = 0; a < paquetes.length; a++) {

      for (let b = 0; b < this.cronograma.length; b++) {

        if(paquetes[a].nroPaq == this.cronograma[b].nroPaquete && paquetes[a].tipoCalculo == 'WARA'){

          this.cronograma[b].desde = this.cronograma[b].fechaControl;
          this.cronograma[b].hasta = fecha(sumarDias(this.cronograma[b].fechaControl,dias));
        }
      }

    }
    console.info('cronogramas actualizados wara',this.cronograma);
  }

  guardarFormulario(){

    swal.fire({
      title: '<strong>Lea con Atencion!! </strong>',
      html:"<div class='note border-warning text-warning' style='border-left: solid !important;border: 1px solid'>"+
      "<div class='note-icon'><i class='fa fa-lightbulb fa-2x'></i></div>"+
      "<div class='note-content'>"+
        "<h4><b><u>DECLARACION JURADA</u></b></h4>"+
        " <p class='text-justify'>En calidad de servidor público dependiente del Ministerio de Salud y Deportes - Programa Bono Juana Azurduy, declaro que la informacion, "+
        " selecionada en el presente formulario de registro es fidedigna, informacion que tendrá la única finalidad de actualizar la informacion de el Subsidio Universal Prenatal por la Vida. del PBJA <br><br> "+
        " En el marco de las atribuciones y competencias conferidas al Ministerio de Salud y Deportes autorizo a esta "+
        " cartera de estado aplicar las sanciones pertinentes, si mi persona incurre en falta a la veracidad de la "+
        " información proporcionada.</p> "+
      "</div>"+
    "</div>"

,
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: '<i class="fa fa-check-circle"></i> Continuar',
      cancelButtonText:  '<i class="fa fa-times-circle"> Cancelar</i>',
      width:'50%',
      allowOutsideClick: false,
      allowEscapeKey: false,
      allowEnterKey :false
    })
    .then((result) => {
      if (result.value) {
        this.mostrar = false;

        if(this.cronograma.length != 4){

          let dCronogramaFiltrado = this.dcronogramas.filter(data => data.nroPaquete !== null);

          for (let i = 0; i < this.cronograma.length; i++) {
            for (let e = 0; e < this.dcronogramas.length; e++) {
              if(this.cronograma[i].nroPaquete == this.dcronogramas[e].nroPaquete){
                dCronogramaFiltrado.splice(dCronogramaFiltrado.indexOf(this.dcronogramas[e]),1);
              }
            }
          }
          this.cronograma = this.cronograma.concat(dCronogramaFiltrado);
          console.log('cronograma final',this.cronograma)
          //this.registrarEmbarazo()
          console.info('diferente de 4')
        }else{
          //this.registrarEmbarazo()
          console.info('igual 4')
        }
      }
    });

  }

  registrarEmbarazo() {

    swal.fire({
      title: '<strong>Se esta guardando la informacion. <br> Aguarde por favor!! </strong>',
      html:
      "<div class='alert alert-info m-t-10 text-center'> <span class='align-bottom'><i class='fa-pulse fa-spinner fas fa-2x'></i> <b>  CARGANDO INFORMACION ...</b> </span> </div>",
      icon: "info",
      width:'50%',
      allowOutsideClick: false,
      allowEscapeKey: false,
      allowEnterKey :false
    })

    this.dpaquete = this.dFormularioNuevoSuppv.paquetes.find(data => data.nroPaq <= 4);

    this.embarazo.fechaControl = this.dpaquete.fechaControl;
    this.embarazo.idPersona = this.beneficiario.idpersona;

    this.embarazoService.createEmbarazo(this.embarazo).subscribe((response) => {
      for (let i = 0; i < this.cronograma.length; i++) {
        const fila = this.cronograma[i];
        if(fila.nroPaquete!=null){
          this.cronogramaGestacionalService.createCronograma(fila, response.subsidio.idSubsidio).subscribe((response) => {
          });
        }
      }
      this.subsidio = response.subsidio;
      this.controlSubisidio = response.controlSubsidio;
      this.calcularFechaVigente('A', this.dpaquete);
    });
  }

  calcularFechaVigente(estado,paquete){
    this.paqueteHabilitadoDTO.idParametrica= this.dFormularioNuevoSuppv.idParametrica;
    this.paqueteHabilitadoService.calcularFechaVigencia(this.paqueteHabilitadoDTO.idParametrica, paquete.fechaControl).subscribe((response) => {
    this.paqueteHabilitadoDTO.fechaVigente = response.fechaVigente;
      if(estado=='A'){
        this.registrarPrimerPaquete();
        this.dFormularioNuevoSuppv.paquetes.splice(this.dFormularioNuevoSuppv.paquetes.indexOf(this.dpaquete),1);
      }
      if(estado=='M'){
        this.registrarPaquetes(paquete);
      }
    });
  }

  registrarPrimerPaquete(){
    this.paqueteHabilitadoDTO.idCentroSalud= this.dpaquete.idCentroSalud;
    this.paqueteHabilitadoDTO.idControlSubsidio= this.controlSubisidio.idControlSubsidio;
    this.paqueteHabilitadoDTO.idPersona= this.beneficiario.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio = this.subsidio.idSubsidio;

    this.paqueteHabilitadoService.createPaqueteHabilitadoValidacion(this.paqueteHabilitadoDTO).subscribe((response) => {
      this.registrarTitularSuppv();
      this.registrarPaqueteMigrado(response.paqueteHabilitado.controlSubsidio,this.dpaquete);
    });
  }

  registrarTitularSuppv(){
    this.asignacionTitularSuppvDTO.idPersona = this.beneficiario.idpersona;
    this.asignacionTitularSuppvDTO.idSubsidio = this.subsidio.idSubsidio;
    this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppvDTO).subscribe((response) => {
      this.finalizarPrimeraHabilitacion();
    });
  }

  finalizarPrimeraHabilitacion(){
    this.subsidioService.finalizarPrimeraHabilitacion(this.subsidio, this.subsidio.idSubsidio).subscribe((response) => {
      for (let i = 0; i < this.dFormularioNuevoSuppv.paquetes.length; i++) {
        const paquete = this.dFormularioNuevoSuppv.paquetes[i];
        this.calcularFechaVigente('M', paquete);
      }
      if(this.dFormularioNuevoSuppv.paquetes.length == 0){
        this.finalizar();
      }
    });
  }

  registrarPaquetes(paquete){
    this.paqueteHabilitadoDTO.idPersona= this.beneficiario.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio= this.subsidio.idSubsidio;

    this.paqueteHabilitadoDTO.idCentroSalud= paquete.idCentroSalud;
    this.paqueteHabilitadoDTO.numeroPaquete= paquete.nroPaq;
    this.paqueteHabilitadoDTO.fechaControl= paquete.fechaControl;


    this.paqueteHabilitadoService.createPaqueteHabilitadoDetalleValidacion(this.paqueteHabilitadoDTO).subscribe((response)=>{
      this.registrarPaqueteMigrado(response.causa.controlSubsidio, paquete);

      if(this.dFormularioNuevoSuppv.paquetes.indexOf(paquete) === this.dFormularioNuevoSuppv.paquetes.length-1){
        this.finalizar();
      }
    });
  }

  registrarPaqueteMigrado(controlSubisidio, paquete){
    this.dpaqueteMigrado = new PaqueteMigrado();
    this.dpaqueteMigrado.controlSubsidio =  controlSubisidio;
    const datoMigracion = this.ddatosMigracions.find(data => data.nroPaq == paquete.nroPaq);
    this.dpaqueteMigrado.datosMigracion = JSON.stringify(datoMigracion);
    this.paqueteHabilitadoDTO.idPersona= this.beneficiario.idpersona;

    this.paqueteMigradoService.createPaqueteMigrado(this.dpaqueteMigrado).subscribe((response)=>{

    });
  }

  finalizar(){

    let ultimoPaq = this.dFormularioNuevoSuppv.paquetes.find(data => data.nroPaq <= 4);
    if(ultimoPaq == undefined){ultimoPaq = this.dpaquete};

    let difmeses = (new Date(dfechaActual).getMonth()+1) - (new Date(ultimoPaq.fechaControl).getMonth()+1);

    if(difmeses <= 6 && ultimoPaq.nroPaq!=4){

      swal.fire('Registrado', `El subsidio actual fue registrado correctamente`, 'success');
      this.subsidio.numeroFormularioSuppv = this.dFormularioNuevoSuppv.nroFormulario.toString();

      this.validacionService.updateFormularioSuppv(this.subsidio,this.dFormularioSuppvDTO.idSuppv,"SI").subscribe((response) => {
      });

      this.router.navigate(['validacionSubsidio'], {
        state:{
          key:this.subsidio.idSubsidio,
          codEstablecimiento : this.dbeneficiario.codigo,
          gestion : this.dgestion,
          dBeneficiarioSuppvDTO : this.dbeneficiario
        }
      });

    }else{
      this.subsidio.fechaConclusion = dfechaActual;
      this.subsidio.motivo = 'Formulario Migrado Correctamente'

      this.subsidioService.finalizarSubsidio(this.subsidio, 'FINALIZADO').subscribe((response) => {
        swal.fire('Finalizado', `El subsidio actual fue finalizado correctamente`, 'success');

        this.subsidio.numeroFormularioSuppv = this.dFormularioNuevoSuppv.nroFormulario.toString();

        this.validacionService.updateFormularioSuppv(this.subsidio,this.dFormularioSuppvDTO.idSuppv,"SI").subscribe((response) => {
        });

        this.router.navigate(['validacionSubsidio'], {
          state:{
            key:this.subsidio.idSubsidio,
            codEstablecimiento : this.dbeneficiario.codigo,
            gestion : this.dgestion,
            dBeneficiarioSuppvDTO : this.dbeneficiario
          }
        });

      });
    }
  }


  cancelarFormulario(){
    this.mostrar = false;
    this.dFormularioNuevoSuppv = {paquetes:[]};
  }

}

