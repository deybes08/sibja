import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Genero } from '../../../entities/genero';
import { Persona } from '../../../entities/persona';
import { PersonaBusqueda } from '../../../entities/personaBusqueda';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { TipoDocumentoSegip } from '../../../entities/TipoDocumentoSegip';
import { Titular } from '../../../entities/titular';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';
import { GeneroService } from '../genero/genero.service';
import { PersonaService } from '../persona/persona.service';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import { TipoDocumentoSegipService } from '../tipo-documento-segip/tipo-documento-segip.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { TitularSuppvService } from './titular-suppv.service';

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
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
  modalOptionsBuscaPersona: NgbModalOptions;
  modalOptionsCalendario: NgbModalOptions;
  estadoBoton: boolean = true;
  tipoDocumentos: TipoDocumento[];
  tipoDocumento: TipoDocumento;
  tipoDocumentoSegips: TipoDocumentoSegip[];
  tipoDocumentoSegip: TipoDocumentoSegip;
  generos: Genero[];
  mostrarComplemento: boolean;
  bloquearTipoDocumentoSegip: boolean;
  mostrarTipoDocumentoSegip: boolean;
  mostrarExtension: boolean;
  bloquearDatosPrioritarios: boolean;

  personaBusqueda: PersonaBusqueda;
  personas: Persona[];
  persona: Persona;
  personasBJA: PersonaBJA[];
  edadPersona: string;
  pipe: DatePipe;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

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
    , private tipoDocumentoSegipService: TipoDocumentoSegipService
    , private generoService: GeneroService
    , private personaService: PersonaService
    , private personaBjaService: PersonaBJAService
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
    this.tituloPanel = 'pagina titular SUPPV';
    this.buscar = '';
    this.estadoBoton = false;

    this.personaBusqueda = new PersonaBusqueda();
    this.personaBusqueda.nroDocumento = '';
    this.personaBusqueda.fechaNacimiento = '';
    this.personaBusqueda.complemento = '';

    this.getAllTipoDocumentos();
    this.getAllTipoDocumentoSegips();
    this.getAllGenero();
  }

  busquedaVentanaPersona (busquedaVentana) {
    this.ngModal.open(busquedaVentana, this.modalOptionsBuscaPersona);
    this.personaBusqueda = new PersonaBusqueda();
  }
  buscaPersona(am){
    this.titulares = new Array<Titular>();
    if(this.personaBusqueda.nroDocumento.length > 0 && this.personaBusqueda.fechaNacimiento.length > 0){
      var nacimientoFormato = this.pipe.transform(this.personaBusqueda.fechaNacimiento, 'yyyy-MM-dd');
      //verifico para las dos consultas
      var documento = this.personaBusqueda.nroDocumento;
      var complemento = '*';
      if(this.personaBusqueda.complemento != ""){
        complemento = this.personaBusqueda.complemento
        documento = this.personaBusqueda.nroDocumento + '-' + this.personaBusqueda.complemento;
      }
      //verifica en postgres
      this.personaService.getBuscarPersonaPorParametros(this.personaBusqueda.nroDocumento, nacimientoFormato, complemento)
        .subscribe(response => {
          this.personas = response as Persona[];
          this.total = this.personas.length;
  
          if(response.length > 0){
            //existe
          }
          else{
            //verifica en sql server
            this.personaBjaService.getBuscarPersonaPorParametros(documento, nacimientoFormato)
              .subscribe(response => {
                this.personasBJA = response as PersonaBJA[];
                
                if(response.length > 0){
                  var ltPersona = this.personasBJA.filter(persona => persona.tipo == 'GESTANTE');
                  if(ltPersona.length == 0){
                    ltPersona = this.personasBJA.filter(persona => persona.tipo == 'TITULAR');
                  }
                  this.total = ltPersona.length;

                  var i = 0;
                  ltPersona.forEach(element => {
                    var aux = new Titular();
                    aux.persona = new Persona();
                    aux.persona.primerApellido = element.primerApellido;
                    aux.persona.segundoApellido = element.segundoApellido;
                    // = element.tercerApellido;
                    aux.persona.nombres = element.primerNombre + ' ' + element.segundoNombre + ' ' + element.tercerNombre;
                    aux.persona.nroDocumento = element.documentoIdentidad;
                    aux.persona.complemento = element.complemento;
                    aux.persona.tipoDocumento = this.tipoDocumento;         
                    aux.persona.extension = element.expedido;
                    aux.persona.fechaNacimiento = element.fechaNacimiento;
                    // = element.defuncion;
                    aux.persona.correoElectronico = '';
                    if(element.email != null){
                      aux.persona.correoElectronico = element.email;
                    }
                    aux.persona.celular = 0;
                    if(element.celular != '' && element.celular != null){
                      aux.persona.celular = Number.parseInt(element.celular);
                    }
                    // = element.codigoUnico;
                    aux.persona.genero = this.generos.filter(sexo => sexo.abreviatura == element.sexo)[0];
                    switch (element.expedido) {
                      case 'QR':
                        aux.persona.tipoDocumentoSegip = this.tipoDocumentoSegips.filter(tipo => tipo.descripcion == 'QR')[0];
                        break;
                      case 'EXT':
                        aux.persona.tipoDocumentoSegip = this.tipoDocumentoSegips.filter(tipo => tipo.descripcion == 'NORMAL')[0];
                        break;
                      default:
                        aux.persona.tipoDocumentoSegip = this.tipoDocumentoSegips.filter(tipo => tipo.descripcion == 'NORMAL')[0];
                        aux.persona.extension = element.expedido;
                        break;
                    }

                    this.titulares.push(aux);
                    i++;
                  });

                  console.log(this.titulares);
                }
                else{
                  //no existe en ningun lado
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
                    this.amTitular (undefined, am);

                    if (result.value) {
                      //swal.fire('nuevo', `nuevo titutlar suppv`, 'success');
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

  getAllTitular() {
      this.titularService.getAllTitulares(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as Titular[]).forEach(titular => {});
        })
      ).subscribe(response => {
        this.titulares = response.content as Titular[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amTitular (titular, am) {
    this.ngModal.open(am, this.modalOptions);
    if (titular !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.titular = titular;

      var pEdad = this.calculoEdad(this.titular.persona.fechaNacimiento);
      this.edadPersona = pEdad;
      this.validarCamposTipoDocumento(this.titular.persona.tipoDocumento);

      this.bloquearDatosPrioritarios = false;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.titular = new Titular();
      this.titular.persona = new Persona();
      this.titular.persona.nroDocumento = this.personaBusqueda.nroDocumento;
      this.titular.persona.complemento = this.personaBusqueda.complemento;
      this.titular.persona.fechaNacimiento = new Date(this.personaBusqueda.fechaNacimiento);
      this.titular.persona.tipoDocumento = this.tipoDocumento;
      this.titular.persona.genero = new Genero();

      this.validarCamposTipoDocumento(this.titular.persona.tipoDocumento);
      var pEdad = this.calculoEdad(this.titular.persona.fechaNacimiento);
      this.edadPersona = pEdad;

      this.bloquearDatosPrioritarios = true;
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      if (this.titular.persona.extension == null ||
        this.titular.persona.extension == undefined) {
        this.titular.persona.extension = "";
      }

      this.personaService.createPersona(this.titular.persona)
      .subscribe((response) => {
        console.log(response);
        this.titular.persona = response;
        this.titularService.createTitular(this.titular)
        .subscribe((response) => {
          this.getAllTitular();
          this.close();
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${response.titular.persona.nroDocumentoIdentidad}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
            }
          });
        });
        
      });
    }
  }
  update(): void {
    this.titularService.updateTitular(this.titular)
    .subscribe((response) => {
      this.close();
      this.getAllTitular();
      swal.fire('Actualizacion', `<b>Titular</b> : ${response.mensaje}`, 'success');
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
          this.getAllTitular();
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
          this.getAllTitular();
        })
      }
    });
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response;
      this.tipoDocumento = this.tipoDocumentos[0];
    });
  }
  getAllTipoDocumentoSegips() {
    this.tipoDocumentoSegipService.getAllTipoDocumentoSegip().subscribe((response) => {
      this.tipoDocumentoSegips = response;
    });
  }
  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }
  validarCamposTipoDocumento(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      if(this.titular.persona.nroDocumento.indexOf("e-") != -1 
        || this.titular.persona.nroDocumento.indexOf("E-") != -1){

        this.titular.persona.tipoDocumentoSegip = this.tipoDocumentoSegips.filter(tipo => tipo.descripcion == 'NORMAL')[0];
        //ocultar
        this.mostrarComplemento = false;
        this.mostrarExtension = false;
        this.titular.persona.complemento = "";
        this.titular.persona.extension = null;
        //bloquear
        this.bloquearTipoDocumentoSegip = false;
      }
      else {
        this.mostrarComplemento = true;
        this.bloquearTipoDocumentoSegip = true;
        if(this.titular.persona.tipoDocumentoSegip != null){
          if(this.titular.persona.tipoDocumentoSegip.descripcion != 'QR'){
            this.mostrarExtension = true;
          }
          else{
            this.mostrarExtension = false;
          }
        }
        else{
          this.mostrarExtension = false;
          this.titular.persona.tipoDocumentoSegip = null;
          this.titular.persona.extension = null;
        }
      }
    } else {
      this.mostrarComplemento = false;
      this.mostrarTipoDocumentoSegip = false;
      this.mostrarExtension = false;
    }
  }
  validarCamposTipoDocumentoSegip(tipoDocumentoSegip) {
    this.titular.persona.extension = null;
    if (tipoDocumentoSegip.descripcion == "QR") {
      this.mostrarExtension = false;      
    } else {
      this.mostrarExtension = true;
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
  compararTipoDocumentoSegip(o1: TipoDocumentoSegip, o2: TipoDocumentoSegip): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }
  compararGenero(o1: Genero, o2: Genero): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllTitular();
  }
  close() {
    this.getAllTitular();
    this.ngModal.dismissAll();
  }

  closeBusqueda() {
    this.getAllTitular();
    this.ngModal.dismissAll();
  }

  calendarioModal (calendario) {
    this.ngModal.open(calendario, this.modalOptionsCalendario);    
  }
  cambioFecha(date){
    this.personaBusqueda.fechaNacimiento = this.pipe.transform(date, 'yyyy-MM-dd');
    this.ngModal.dismissAll();
  }
  closeCalendario() {
    this.personaBusqueda.fechaNacimiento = '';
    this.ngModal.dismissAll();
  }  
}
