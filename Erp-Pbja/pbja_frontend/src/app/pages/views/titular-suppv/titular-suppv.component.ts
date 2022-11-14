import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params, Router } from '@angular/router';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Beneficiario } from '../../../entities/beneficiario';
import { Genero } from '../../../entities/genero';
import { Persona } from '../../../entities/persona';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { Titular } from '../../../entities/titular';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { GeneroService } from '../genero/genero.service';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { TitularSuppvService } from './titular-suppv.service';
import { formatdatepicker } from '../../../config/constantes';
import { TipoBeneficiarioService } from '../tipo-beneficiario/tipo-beneficiario.service';
import { TipoBeneficiario } from '../../../entities/TipoBeneficiario';
import { BeneficiarioCondicionService } from '../beneficiario-condicion/beneficiario-condicion.service';
import { BeneficiarioCondicion } from '../../../entities/BeneficiarioCondicion';
import { SubsidioService } from '../subsidio/subsidio.service';
import { Subsidio } from '../../../entities/Subsidio';
import { Embarazo } from '../../../entities/Embarazo';
import { AsignacionTitularSuppv } from '../../../entities/AsignacionTitularSuppv';
import { AsignacionTitularSuppvService } from '../asignacion-titular-suppv/asignacion-titular-suppv.service';
import { Pais } from '../../../entities/Pais';
import { Parentesco } from '../../../entities/parentesco';
import { CausaAutorizacionSubsidio } from '../../../entities/CausaAutorizacionSubsidio';
import { ParentescoService } from '../parentesco/parentesco.service';
import { CausaAutorizacionSubsidioService } from '../causa-autorizacion-subsidio/causa-autorizacion-subsidio.service';
import { PaisService } from '../pais/pais.service';
import { DetalleAutorizacionTitularSubsidio } from '../../../entities/DetalleAutorizacionTitularSubsidio';
import { DetalleAutorizacionTitularSubsidioService } from '../detalle-autorizacion-titular-subsidio/detalle-autorizacion-titular-subsidio.service';

@Component({
  selector: 'app-titular-suppv',
  templateUrl: './titular-suppv.component.html',
  styles: []
})
export class TitularSuppvComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  titulares: Titular[];
  titular: Titular;
  beneficiarios: Beneficiario[];
  beneficiario: Beneficiario;
  tipoBeneficiario: TipoBeneficiario;
  beneficiarioCondicion: BeneficiarioCondicion;
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
  modalOptionsBuscaPersona: NgbModalOptions;
  modalOptionsCalendario: NgbModalOptions;
  estadoBoton: boolean = true;
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  mostrarComplemento: boolean;
  bloquearTipoDocumentoSegip: boolean;
  mostrarTipoDocumentoSegip: boolean;
  mostrarExtension: boolean;
  bloquearDatosPrioritarios: boolean;
  bloquearDatosPrioritariosTipoDocumento: boolean;
  bloquearDatos: boolean = false;
  carga: Boolean = false;

  buscarBeneficiario: BuscarBeneficiario;
  personas: Persona[];
  persona: Persona;
  personasBJA: PersonaBJA[];
  paises: Pais[];
  edadPersona: string;
  pipe: DatePipe;
  titularRepetido: boolean;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  subsidio: Subsidio;
  ruta: string;
  asignacionTitularSuppv: AsignacionTitularSuppv;
  asignacionTitularSuppvHistorial: AsignacionTitularSuppv;
  asignacionesTitularSuppv: AsignacionTitularSuppv[];
  asignacionesTitularSuppvHistorial: AsignacionTitularSuppv[];
  parentescos: Parentesco[];
  causaAutorizacionSubsidios: CausaAutorizacionSubsidio[];
  detalleAutorizacionTitularSubsidio: DetalleAutorizacionTitularSubsidio;

  formatdatepicker = formatdatepicker;
  rutaImagenDefault: string = `${environment.host_rrhh}/image/user.png`;
  menorDeEdadMensaje: string = '';

  filtroNumeros: RegExp = /^[0-9]/;
  date = new Date();
  maxDate = new Date(
    this.date.getFullYear() -
      16 +
      "/" +
      (this.date.getMonth() + 1) +
      "/" +
      this.date.getDay()
  );

  constructor(private titularService: TitularSuppvService, private ngModal: NgbModal
    , private tipoDocumentoService: TipoDocumentoService
    , private generoService: GeneroService
    , private beneficiarioService: BeneficiarioService
    , private personaBjaService: PersonaBJAService
    , private tipoBeneficiarioService: TipoBeneficiarioService
    , private beneficiarioCondicionService: BeneficiarioCondicionService
    , private subsidioService: SubsidioService
    , private asignacionTitularSuppvService: AsignacionTitularSuppvService
    , private parentescoService: ParentescoService
    , private causaAutorizacionSubsidioService: CausaAutorizacionSubsidioService
    , private paisService: PaisService
    , private detalleAutorizacionTitularSubsidioService: DetalleAutorizacionTitularSubsidioService
    , private router: Router
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: "xl",
    };
    this.modalOptionsBuscaPersona = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
    this.modalOptionsCalendario = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: "sm",
    };
  }

  ngOnInit() {
    this.pipe = new DatePipe('en-US');
    this.tituloPanel = 'pagina Persona Autorizada SUPPV';
    let fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };

    this.ruta = '/administradorSuppv';
    
    this.buscarBeneficiario = new BuscarBeneficiario();
    this.buscarBeneficiario.nroDocumento = '';
    this.buscarBeneficiario.fechaNacimiento = '';
    this.buscarBeneficiario.complemento = '';
    this.subsidio = new Subsidio();
    this.subsidio.embarazo = new Embarazo();
    this.subsidio.embarazo.beneficiarioCondicion = new BeneficiarioCondicion();
    this.subsidio.embarazo.beneficiarioCondicion.beneficiario = new Beneficiario();

    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.subsidioService.getSubsidio(params.idsubsidio)
        .subscribe((response) => {
          this.subsidio = response;

          this.getAllTitular();
        });
      }
    );
    
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
    this.getAllTipoBeneficiarios();
    //this.getAllParentescos();
    this.getAllcausaAutorizacionSubsidios();
  }

  busquedaVentanaPersona (busquedaVentana) {
    this.ngModal.open(busquedaVentana, this.modalOptionsBuscaPersona);
    this.buscarBeneficiario = new BuscarBeneficiario();
  }

  buscaPersona(am){
    this.titulares = new Array<Titular>();
    if(this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != ""){
      //verifico para las dos consultas      
      //verifica en postgres
      this.titularService.getTitular(this.buscarBeneficiario)
      .subscribe(response => {
          this.carga = true;
          if(response.length > 0){//existe titular
            this.titulares = response as Titular[];
            this.total = this.titulares.length;
            this.titularRepetido = true;
            this.carga = false;
          }
          else{//no existe y se verifica en el sql server
            this.beneficiarioService.getBeneficiarioPostgres(this.buscarBeneficiario)
            .subscribe(response => {
                if(response.length > 0){//existe beneficiario
                  this.beneficiarios = response as Beneficiario[];
                  this.total = this.beneficiarios.length;

                  this.beneficiarios.forEach(element => {
                    var aux = new Titular();
                    aux.idTitular = 0;
                    aux.beneficiario = element;
                    this.titulares.push(aux);
                  });
                  
                  this.titularRepetido = true;
                  this.carga = false;
                }
                else{//verifica en sql server
                  this.personaBjaService.getBuscarPersonaPorParametros(this.buscarBeneficiario)
                    .subscribe(response => {
                      this.personasBJA = response.personaBja as PersonaBJA[];
                      
                      if(this.personasBJA.length > 0){//existe en el sql server

                        if(response.repetido == 'no')
                          this.titularRepetido = true;
                        else{
                          this.titularRepetido = false;
                          swal.fire('Cuidado', `<b>Mensaje</b> : ${response.mensaje}`, 'warning');
                        }
                        
                        var ltPersona = this.personasBJA.filter(persona => persona.tipo == 'MADRE');
                        if(ltPersona.length == 0){
                          ltPersona = this.personasBJA.filter(persona => persona.tipo == 'TITULAR');
                        }
                        this.total = ltPersona.length;
      
                        var i = 0;
                        ltPersona.forEach(element => {
                          var aux = new Titular();
                          aux.idTitular = 0;
                          aux.beneficiario = new Beneficiario();
                          aux.beneficiario.primerApellido = element.primerApellido;
                          aux.beneficiario.segundoApellido = element.segundoApellido;
                          aux.beneficiario.tercerApellido = element.tercerApellido;
                          aux.beneficiario.nombres = element.primerNombre + ' ' + element.segundoNombre + ' ' + element.tercerNombre;
                          aux.beneficiario.nroDocumento = element.documentoIdentidad;
                          aux.beneficiario.complemento = element.complemento;        
                          aux.beneficiario.extension = element.expedido;
                          aux.beneficiario.fechaNacimiento = element.fechaNacimiento;

                          // var auxNac = new Date(this.paqueteHabilitadoNuevoEdicion.controlSubsidio.fechaControl + ' 00:00:00');
                          // auxNac.setDate(auxNac.getDate() + this.paqueteHabilitadoNuevoEdicion.controlSubsidio.subsidio.tipoArea.diasLimiteRecojo);
                          // this.fechaHastaVigenciaNuevoEdicion = auxNac.getFullYear().toString() 
                          //     + "-" + (((auxNac.getMonth() + 1) > 10) ? (auxNac.getMonth() + 1).toString() : "0" + (auxNac.getMonth() + 1).toString())
                          //     + "-" + ((auxNac.getDate() > 10) ? auxNac.getDate().toString() : "0" + auxNac.getDate().toString());

                          aux.beneficiario.defuncion = element.defuncion;
                          aux.beneficiario.correoElectronico = '';
                          if(element.email != null){
                            aux.beneficiario.correoElectronico = element.email;
                          }
                          aux.beneficiario.celular = 0;
                          if(element.celular != '' && element.celular != null){
                            aux.beneficiario.celular = Number.parseInt(element.celular);
                          }                          
                          aux.beneficiario.genero = this.generos.filter(sexo => sexo.abreviatura == element.sexo)[0];
                          switch (element.expedido) {
                            case 'QR':
                              aux.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO QR')[0];
                              break;
                            case 'EXT':
                              aux.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];
                              break;
                            default:
                              aux.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];
                              aux.beneficiario.extension = element.expedido;
                              break;
                          }
                          aux.beneficiario.codigoUnicoMigrado = element.codigoUnico;
                          aux.beneficiario.idBeneficiarioMigrado = element.id;
                          aux.beneficiario.tipoMigrado = element.tipo;
      
                          this.titulares.push(aux);
                          i++;
                        });
                        this.carga = false;
                      }
                      else{//no existe en ningun lado
                        this.carga = false;
                        swal.fire({
                          title: 'Fin Búsqueda',
                          text: '¡no se encontró a la Persona!',
                          icon: 'warning',
                          showCancelButton: true,
                          confirmButtonColor: '#00acac',
                          cancelButtonColor: '#d33',
                          confirmButtonText: 'Registrar nuevo'
                        })
                        .then((result) => {
                          if (result.value) {
                            this.amTitular (undefined, am);
                          }
                        });
                      }
                    });
                }
            });
          }
      });

    }
    else{
      swal.fire('Datos invalidos', `Debe de proporcionar <b>Documento de Identidad</b> y <b>Fecha Nacimiento</b>`
      , 'warning');
    }
  }

  amTitular (titular, am) {
    this.ngModal.open(am, this.modalOptions);
    if (titular != undefined) {
      if(titular.idTitular == 0){//NUEVO (EXISTE COMO BENEFICIARIO)
        this.titulomodal = 'Nuevo Registro Persona Autorizada';
        this.titular = titular;
        
        this.getAllParentescos(this.titular.beneficiario.genero.descripcion);
        var pEdad = this.calculoEdad(this.titular.beneficiario.fechaNacimiento);
        this.edadPersona = pEdad;
        this.validarCamposTipoDocumento(this.titular.beneficiario.tipoDocumento);
        this.titular.beneficiario.pais = this.paises.filter(pais => pais.descripcionPais == "BOLIVIA")[0];
        this.titular.beneficiario.pioc = false;
        this.detalleAutorizacionTitularSubsidio = new DetalleAutorizacionTitularSubsidio();

        this.bloquearDatos = true;
        this.bloquearDatosPrioritarios = false;
        this.bloquearDatosPrioritariosTipoDocumento = false;
        this.nuevo = true;
      }
      else{//EDICION (YA REGISTRADO)
        this.titulomodal = 'Edición de Registro';
        this.titular = titular;
        
        this.getAllParentescos(this.titular.beneficiario.genero.descripcion);
        this.titular.beneficiario.correoElectronico = '';
        var pEdad = this.calculoEdad(this.titular.beneficiario.fechaNacimiento);
        this.edadPersona = pEdad;
        this.validarCamposTipoDocumento(this.titular.beneficiario.tipoDocumento);

        this.detalleAutorizacionTitularSubsidioService.getDetalleAutorizacionTitularSubsidioPorIdSubsidioAndIdTitular(
          this.subsidio.idSubsidio,this.titular.idTitular)
        .subscribe((response) => {
          if(response.mensaje == 'OK'){
            this.detalleAutorizacionTitularSubsidio = response.detalleAutorizacionTitularSubsidio;
          }
        });

        this.bloquearDatos = false;
        this.bloquearDatosPrioritarios = false;
        this.bloquearDatosPrioritariosTipoDocumento = false;
        this.nuevo = false;
      }
    } else {//NUEVO
      this.titulomodal = 'Nuevo Registro';
      
      this.getAllParentescos("");
      this.titular = new Titular();
      this.titular.idTitular = 0;
      this.titular.beneficiario = new Beneficiario();
      this.titular.beneficiario.nroDocumento = this.buscarBeneficiario.nroDocumento;
      this.titular.beneficiario.complemento = this.buscarBeneficiario.complemento;
      console.log(this.buscarBeneficiario.fechaNacimiento);
      this.titular.beneficiario.fechaNacimiento = new Date(formatdatepicker(this.buscarBeneficiario.fechaNacimiento));
      this.titular.beneficiario.correoElectronico = '';
      this.titular.beneficiario.segundoApellido = '';
      this.titular.beneficiario.tercerApellido = '';
      this.titular.beneficiario.codigoUnicoMigrado = 0;
      this.titular.beneficiario.idBeneficiarioMigrado = 0;
      this.titular.beneficiario.tipoMigrado = '';
      this.titular.beneficiario.tipoSangre = '';
      this.titular.beneficiario.pioc = false;

      this.titular.beneficiario.genero = new Genero();
      this.detalleAutorizacionTitularSubsidio = new DetalleAutorizacionTitularSubsidio();

      this.titular.beneficiario.pais = this.paises.filter(pais => pais.descripcionPais == "BOLIVIA")[0];

      var pEdad = this.calculoEdad(this.titular.beneficiario.fechaNacimiento);
      this.edadPersona = pEdad;

      this.bloquearDatos = true;
      this.bloquearDatosPrioritarios = true;
      this.bloquearDatosPrioritariosTipoDocumento = true;
      this.nuevo = true;
    }
  }

  create(): void {
    swal.fire({
      title: 'Pregunta',
      html: `¿Está seguro de habilitar como Persona Autorizada de Subsidio a <b>
        ${this.titular.beneficiario.primerApellido} ${this.titular.beneficiario.segundoApellido} ${this.titular.beneficiario.nombres}</b> ?`,
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'SI'
    })
    .then((result) => {
      if (result.value) {
        if (this.estadoBoton) {
          this.estadoBoton = false;
    
          if (this.titular.beneficiario.extension == null ||
            this.titular.beneficiario.extension == undefined) {
            this.titular.beneficiario.extension = "";
          }
          
          if(this.titular.idTitular != 0){//existe el titular
            this.titularService.updateTitular(this.titular)
            .subscribe((response) => {

              this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(this.subsidio.idSubsidio)
              .subscribe((response) => {
                this.asignacionesTitularSuppv = response as AsignacionTitularSuppv[];

                if(this.asignacionesTitularSuppv.length > 0){//tiene asignado por lo menos a 1 titular

                  var auxasignacionesTitular = this.asignacionesTitularSuppv.filter(
                    asignacionTitularSuppv => asignacionTitularSuppv.titular.idTitular == this.titular.idTitular)[0];
                  if(auxasignacionesTitular != undefined){//el titular ya fue asignado anteriormente
                    this.asignacionesTitularSuppv.forEach(element => {//todos los titulares se los da de baja
                      if(element.titular.idTitular != auxasignacionesTitular.titular.idTitular){
                        element.estado = false;
                        this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                        .subscribe((response) => { });
                      }
                    });

                    auxasignacionesTitular.estado = true;
                    this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(auxasignacionesTitular)
                    .subscribe((response) => {
                      
                      swal.fire({
                        title: 'Nuevo Registro',
                        html:
                        `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                        icon: 'success',
                        confirmButtonColor: '#3085d6',
                        confirmButtonText: 'Si'
                      })
                      .then((result) => {
                        if (result.value) {
                          this.close();
                          this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                        }
                      });
                    });

                  }
                  else{//no fue asignado como titular al SUPPV
                    this.asignacionesTitularSuppv.forEach(element => {//todos los titulares se los da de baja
                      element.estado = false;
                      this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                      .subscribe((response) => {
                        
                      });
                    });

                    this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                    this.asignacionTitularSuppv.titular = this.titular;
                    this.asignacionTitularSuppv.subsidio = this.subsidio;
                    this.asignacionTitularSuppv.estado = true;
                    
                    this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                    .subscribe((response) => {
                      this.detalleAutorizacionTitularSubsidio.asignacionTitularSuppv = response.asignacionTitularSuppv;

                      this.detalleAutorizacionTitularSubsidioService.createDetalleAutorizacionTitularSubsidio(this.detalleAutorizacionTitularSubsidio)
                      .subscribe((response) => {
                        this.detalleAutorizacionTitularSubsidio = response.detalleAutorizacionTitularSubsidio;

                        swal.fire({
                          title: 'Nuevo Registro',
                          html:
                          `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                          icon: 'success',
                          confirmButtonColor: '#3085d6',
                          confirmButtonText: 'Si'
                        })
                        .then((result) => {
                          if (result.value) {
                            this.close();
                            this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                          }
                        });

                      });

                    });

                  }
                }
                else{//no tiene asignado un titular
                  this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                  this.asignacionTitularSuppv.titular = this.titular;
                  this.asignacionTitularSuppv.subsidio = this.subsidio;
                  this.asignacionTitularSuppv.estado = true;
                  
                  this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                  .subscribe((response) => {
                    this.detalleAutorizacionTitularSubsidio.asignacionTitularSuppv = response.asignacionTitularSuppv;

                    this.detalleAutorizacionTitularSubsidioService.createDetalleAutorizacionTitularSubsidio(this.detalleAutorizacionTitularSubsidio)
                    .subscribe((response) => {
                      this.detalleAutorizacionTitularSubsidio = response.detalleAutorizacionTitularSubsidio;

                      swal.fire({
                        title: 'Nuevo Registro',
                        html:
                        `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                        icon: 'success',
                        confirmButtonColor: '#3085d6',
                        confirmButtonText: 'Si'
                      })
                      .then((result) => {
                        if (result.value) {
                          this.close();
                          this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                        }
                      });

                    });

                  });
                }
                
              });

            });
          }
          else{//no existe el titular
            this.titularService.createTitular(this.titular)
            .subscribe((response) => {
              this.titular = response.titular;
              
              this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(this.subsidio.idSubsidio)
              .subscribe((response) => {
                this.asignacionesTitularSuppv = response as AsignacionTitularSuppv[];

                if(this.asignacionesTitularSuppv.length > 0){//tiene asignado por lo menos a 1 titular

                  var auxasignacionesTitular = this.asignacionesTitularSuppv.filter(
                    asignacionTitularSuppv => asignacionTitularSuppv.titular.idTitular == this.titular.idTitular)[0];
                  if(auxasignacionesTitular != undefined){//el titular ya fue asignado anteriormente
                    this.asignacionesTitularSuppv.forEach(element => {//todos los titulares se los da de baja
                      element.estado = false;
                      this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                      .subscribe((response) => { });
                    });

                    auxasignacionesTitular.estado = true;
                    this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(auxasignacionesTitular)
                    .subscribe((response) => {
                      
                      // this.detalleAutorizacionTitularSubsidioService.updateDetalleAutorizacionTitularSubsidio()
                      // .subscribe((response) => {

                      // });
                      swal.fire({
                        title: 'Nuevo Registro',
                        html:
                        `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                        icon: 'success',
                        confirmButtonColor: '#3085d6',
                        confirmButtonText: 'Si'
                      })
                      .then((result) => {
                        if (result.value) {
                          this.close();
                          this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                        }
                      });
                    });

                  }
                  else{//no fue asignado como titular al SUPPV
                    this.asignacionesTitularSuppv.forEach(element => {//todos los titulares se los da de baja
                      element.estado = false;
                      this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                      .subscribe((response) => { });
                    });

                    this.beneficiarioCondicion = new BeneficiarioCondicion();
                    this.beneficiarioCondicion.beneficiario = this.titular.beneficiario;
                    this.beneficiarioCondicion.estado = true;
                    this.beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;
                    
                    this.beneficiarioCondicionService.createBeneficiarioCondicion(this.beneficiarioCondicion)
                    .subscribe((response) => {
                      this.beneficiarioCondicion = response;
            
                      this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                      this.asignacionTitularSuppv.titular = this.titular;
                      this.asignacionTitularSuppv.subsidio = this.subsidio;
                      this.asignacionTitularSuppv.estado = true;
                      
                      this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                      .subscribe((response) => {
                        this.detalleAutorizacionTitularSubsidio.asignacionTitularSuppv = response.asignacionTitularSuppv;

                        this.detalleAutorizacionTitularSubsidioService.createDetalleAutorizacionTitularSubsidio(this.detalleAutorizacionTitularSubsidio)
                        .subscribe((response) => {
                          this.detalleAutorizacionTitularSubsidio = response.detalleAutorizacionTitularSubsidio;

                          swal.fire({
                            title: 'Nuevo Registro',
                            html:
                            `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                            icon: 'success',
                            confirmButtonColor: '#3085d6',
                            confirmButtonText: 'Si'
                          })
                          .then((result) => {
                            if (result.value) {
                              this.close();
                              this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                            }
                          });
                        });
                        
                      });
                      
                    });

                  }
                }
                else{//no tiene asignado un titular
                  this.beneficiarioCondicion = new BeneficiarioCondicion();
                  this.beneficiarioCondicion.beneficiario = this.titular.beneficiario;
                  this.beneficiarioCondicion.estado = true;
                  this.beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;
                  
                  this.beneficiarioCondicionService.createBeneficiarioCondicion(this.beneficiarioCondicion)
                  .subscribe((response) => {
                    this.beneficiarioCondicion = response.beneficiarioCondicion;
          
                    this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                    this.asignacionTitularSuppv.titular = this.titular;
                    this.asignacionTitularSuppv.subsidio = this.subsidio;
                    this.asignacionTitularSuppv.estado = true;
                    
                    this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                    .subscribe((response) => {
                      this.detalleAutorizacionTitularSubsidio.asignacionTitularSuppv = response.asignacionTitularSuppv;

                      this.detalleAutorizacionTitularSubsidioService.createDetalleAutorizacionTitularSubsidio(this.detalleAutorizacionTitularSubsidio)
                      .subscribe((response) => {
                        this.detalleAutorizacionTitularSubsidio = response.detalleAutorizacionTitularSubsidio;

                        swal.fire({
                          title: 'Nuevo Registro',
                          html:
                          `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                          icon: 'success',
                          confirmButtonColor: '#3085d6',
                          confirmButtonText: 'Si'
                        })
                        .then((result) => {
                          if (result.value) {
                            this.close();
                            this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                          }
                        });
                      });
          
                    });
                    
                  });
                }
              });
              
            });

          }
          
        }

      }
    });
  }
  update(titularAux): void {
    var aux = this.titular;
    if(titularAux != undefined){
      aux = titularAux;
    }
    swal.fire({
      title: 'Pregunta',
      html: `¿Está seguro de habilitar como Persona Autorizada de Subsidio a <b>
        ${aux.beneficiario.primerApellido} ${aux.beneficiario.segundoApellido} ${aux.beneficiario.nombres}</b> ?`,
      icon: 'question',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'SI'
    })
    .then((result) => {
      if (result.value) {
        if(titularAux != undefined){
          this.titular = titularAux;
        }

        this.titularService.updateTitular(this.titular)
        .subscribe((response) => {

          this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(this.subsidio.idSubsidio)
          .subscribe((response) => {
            this.asignacionesTitularSuppv = response as AsignacionTitularSuppv[];

            if(this.asignacionesTitularSuppv.length > 0){//tiene asignado por lo menos a 1 titular
              
              var auxasignacionesTitular = this.asignacionesTitularSuppv.filter(
                asignacionTitularSuppv => asignacionTitularSuppv.titular.idTitular == this.titular.idTitular)[0];
                
              if(auxasignacionesTitular != undefined){//el titular ya fue asignado anteriormente
                this.asignacionesTitularSuppv.forEach(element => {//todos los titulares se los da de baja
                  if(element.titular.idTitular != auxasignacionesTitular.titular.idTitular){
                    element.estado = false;
                    this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                    .subscribe((response) => {

                    });
                  }
                });

                auxasignacionesTitular.estado = true;
                this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(auxasignacionesTitular)
                .subscribe((response) => {

                  swal.fire({
                    title: 'Nuevo Registro',
                    html:
                    `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                    icon: 'success',
                    confirmButtonColor: '#3085d6',
                    confirmButtonText: 'Si'
                  })
                  .then((result) => {
                    if (result.value) {
                      this.close();
                      this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                    }
                  });
                });

              }
              else{//no fue asignado como titular al SUPPV
                this.asignacionesTitularSuppv.forEach(element => {//todos los titulares se los da de baja
                  if(element.titular.idTitular != this.titular.idTitular){
                    element.estado = false;
                    this.asignacionTitularSuppvService.updateAsignacionTitularSuppv(element)
                    .subscribe((response) => {

                    });
                  }
                });

                this.asignacionTitularSuppv = new AsignacionTitularSuppv();
                this.asignacionTitularSuppv.titular = this.titular;
                this.asignacionTitularSuppv.subsidio = this.subsidio;
                this.asignacionTitularSuppv.estado = true;
                
                this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
                .subscribe((response) => {
                  
                  swal.fire({
                    title: 'Nuevo Registro',
                    html:
                    `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                    icon: 'success',
                    confirmButtonColor: '#3085d6',
                    confirmButtonText: 'Si'
                  })
                  .then((result) => {
                    if (result.value) {
                      this.close();
                      this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                    }
                  });
      
                });

              }

            }
            else{//no tiene asignado un titular
              this.asignacionTitularSuppv = new AsignacionTitularSuppv();
              this.asignacionTitularSuppv.titular = this.titular;
              this.asignacionTitularSuppv.subsidio = this.subsidio;
              this.asignacionTitularSuppv.estado = true;
              
              this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppv)
              .subscribe((response) => {
                
                swal.fire({
                  title: 'Nuevo Registro',
                  html:
                  `<b>${this.titular.beneficiario.nroDocumento}</b> : ${response.mensaje}`,
                  icon: 'success',
                  confirmButtonColor: '#3085d6',
                  confirmButtonText: 'Si'
                })
                .then((result) => {
                  if (result.value) {
                    this.close();
                    this.router.navigate([this.ruta, this.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona]);
                  }
                });
    
              });
            }
            
          });

        });

      }
    });    
  }
  deshabilitar(titular) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De dar de Baja!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        titular.estado = false;
        this.titularService.updateTitular(titular)
        .subscribe((response) => {
          this.buscaPersona(undefined);
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(titular) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        //titular.estado = true;
        this.titularService.updateTitular(titular)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.buscaPersona(undefined);
        })
      }
    });
  }

  getAllTitular() {
    this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdsubsidio(this.subsidio.idSubsidio)
    .subscribe((response) => {
      this.asignacionesTitularSuppvHistorial = response;
    });
  }
  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response.filter(persona => persona.tipoDocumento != 'PASAPORTE');
    });
  }
  getAllTipoBeneficiarios() {
    this.tipoBeneficiarioService.getAllTipoBeneficiario().subscribe((response) => {
      this.tipoBeneficiario = response.filter(tipo => tipo.descripcion != 'TITULAR')[0];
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
    if (tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD' || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO DE BARRAS'
      || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO QR') {
      if(this.titular.beneficiario.nroDocumento.indexOf("e-") != -1 
        || this.titular.beneficiario.nroDocumento.indexOf("E-") != -1){
        this.titular.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];

        this.mostrarComplemento = false;
        this.mostrarExtension = false;
        this.titular.beneficiario.complemento = "";
        this.titular.beneficiario.extension = null;
      }
      else {
        this.mostrarComplemento = true;
        if(this.titular.beneficiario.tipoDocumento != null){
          if(this.titular.beneficiario.tipoDocumento.tipoDocumento != 'CEDULA DE IDENTIDAD CODIGO QR'){
            this.mostrarExtension = true;
          }
          else{
            this.mostrarExtension = false;
          }
        }
        else{
          this.mostrarExtension = false;
          this.titular.beneficiario.extension = null;
        }
      }
    } else {
      this.mostrarComplemento = false;
      this.mostrarExtension = false;
    }
  }
  calculoEdad(nacimiento) {
    var fechaNace = new Date(nacimiento);
    var fechaActual = new Date();
 
    var dias_tranascurridos = Math.floor(
      ((fechaActual.getTime() - fechaNace.getTime()) / (1000 * 60 * 60 * 24) )); 
	  var anios = Math.floor(dias_tranascurridos/365);
    var meses_1 = dias_tranascurridos % 365;
    var meses = Math.floor(meses_1/30);
    //var dias = meses_1 % 30; 
    
    var edadCadena = anios.toString() + ' años';
    if(anios < 18){
      this.menorDeEdadMensaje = 'BENEFICIARIA MENOR DE EDAD';
    }
    else if(anios > 35){
      this.menorDeEdadMensaje = 'BENEFICIARIA MAYOR DE EDAD';
    }
    else{
      this.menorDeEdadMensaje = '';
    }
    if(meses > 1){
      edadCadena = edadCadena + ' y ' + meses.toString() + ' meses';
    }    
    if(meses == 1){
      edadCadena = edadCadena + ' y ' + meses.toString() + ' mes';
    }
    return edadCadena;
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
  compararCausaAutorizacionSubsidio(o1: CausaAutorizacionSubsidio, o2: CausaAutorizacionSubsidio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }
  compararParentesco(o1: Parentesco, o2: Parentesco): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParentesco === o2.idParentesco;
  }

  cambioPagina(event) {
    this.buscaPersona(undefined);
  }
  close() {
    this.ngModal.dismissAll();
  }

  closeBusqueda() {
    this.buscaPersona(undefined);
    this.ngModal.dismissAll();
  }

  calendarioModal (calendario) {
    this.ngModal.open(calendario, this.modalOptionsCalendario);    
  }
  cambioFecha(date){
    this.buscarBeneficiario.fechaNacimiento = this.pipe.transform(date, 'yyyy-MM-dd');
    this.ngModal.dismissAll();
  }
  closeCalendario() {
    this.buscarBeneficiario.fechaNacimiento = '';
    this.ngModal.dismissAll();
  }
  verHistorialTitular(historialTutor){
    this.ngModal.open(historialTutor, this.modalOptions);
  }
  getAllParentescos(genero) {
    this.parentescoService.getAllParentesco()
    .subscribe((response) => {
      this.parentescos = response;
      switch (genero) {
        case "FEMENINO":
          this.parentescos = this.parentescos.filter(aux => aux.descripcionParentesco != 'PADRE' && aux.descripcionParentesco != 'ESPOSO');
          break;
        case "MASCULINO":
          this.parentescos = this.parentescos.filter(aux => aux.descripcionParentesco != 'MADRE');
          break;
        default:
          break;
      }
    });
  }
  getAllcausaAutorizacionSubsidios() {
    this.causaAutorizacionSubsidioService.getAllCausaAutorizacionSubsidio()
    .subscribe((response) => {
      this.causaAutorizacionSubsidios = response;
    });
  }
}
