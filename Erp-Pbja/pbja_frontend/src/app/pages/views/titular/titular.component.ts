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
import { Titular } from '../../../entities/titular';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';
import { GeneroService } from '../genero/genero.service';
import { PersonaService } from '../persona/persona.service';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { TitularService } from './titular.service';

@Component({
  selector: 'app-titular',
  templateUrl: './titular.component.html',
  styles: []
})
export class TitularComponent implements OnInit {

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
  generos: Genero[];
  mostrarCampos: boolean;

  personaBusqueda: PersonaBusqueda;
  personas: Persona[];
  persona: Persona;
  personasBJA: PersonaBJA[];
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

  constructor(private titularService: TitularService, private ngModal: NgbModal
    , private tipoDocumentoService: TipoDocumentoService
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
    this.tituloPanel = 'pagina titular';
    this.buscar = '';
    this.estadoBoton = false;

    this.personaBusqueda = new PersonaBusqueda();
    this.personaBusqueda.nroDocumento = '';
    this.personaBusqueda.fechaNacimiento = '';
    this.personaBusqueda.complemento = '';

    this.getAllTipoDocumentos();
    this.getAllGenero();
  }

  busquedaVentanaPersona (busquedaVentana) {
    this.ngModal.open(busquedaVentana, this.modalOptionsBuscaPersona);
    this.personaBusqueda = new PersonaBusqueda();
  }
  buscaPersona(){
    if(this.personaBusqueda.nroDocumento.length > 0 && this.personaBusqueda.fechaNacimiento.length > 0){
      var nacimientoFormato = this.pipe.transform(this.personaBusqueda.fechaNacimiento, 'yyyy-MM-dd');
      var complemento = '';
      if(this.personaBusqueda.complemento == ""){
        complemento = '*';
      }
      else{
        complemento = this.personaBusqueda.complemento
      }
      //verifica en postgres
      this.personaService.getBuscarPersonaPorParametros(
        this.personaBusqueda.nroDocumento, nacimientoFormato, complemento)
        .subscribe(response => {
          this.personas = response as Persona[];
          this.total = this.personas.length;
  
          if(response.length > 0){
            //existe
          }
          else{
            //verifica en sql server
            var nroDoc = this.personaBusqueda.nroDocumento;
            if(this.personaBusqueda.complemento != ""){
              nroDoc = this.personaBusqueda.nroDocumento + '-' + this.personaBusqueda.complemento;
            }
            this.personaBjaService.getBuscarPersonaPorParametros(nroDoc, nacimientoFormato)
              .subscribe(response => {
                this.personasBJA = response as PersonaBJA[];
                this.total = this.personasBJA.length;
        
                if(response.length > 0){
                  var i = 0;
                  this.personasBJA.forEach(element => {
                    
                    var aux = new Persona();
                    aux.primerApellido = element.primerApellido;
                    aux.segundoApellido = element.segundoApellido;
                    // = element.tercerApellido;
                    aux.nombres = element.primerNombre + ' ' + element.segundoNombre + ' ' + element.tercerNombre;
                    aux.nroDocumento = element.documentoIdentidad;
                    aux.complemento = element.complemento;
                    // = element.tipoDocumentoIdentidad;
                    aux.extension = element.expedido;
                    aux.fechaNacimiento = element.fechaNacimiento;
                    // = element.defuncion;
                    aux.correoElectronico = element.email;
                    aux.celular = Number.parseInt(element.celular);
                    // = element.codigoUnico;
                    this.generos.forEach(sexo =>{
                      if(sexo.abreviatura == element.sexo){
                        aux.genero = sexo;
                      }
                    });

                    this.personas[i] = aux;
                    i++;
                  });
                  //console.log(this.personas);
                }
                else{
                  swal.fire('Fin Búsqueda', `no se encontró a la <b>Persona</b>`, 'warning');
                }
              });
          }
        });
    }
    else{
      swal.fire('Datos invalidos', `Debe de proporcionar <b>Documento de Identidad</b> y <b>Fecha Nacimiento</b>`, 'warning');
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
      this.validarCampos(this.titular.persona.tipoDocumento);

      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.titular = new Titular();
      this.titular.persona = new Persona();
      this.mostrarCampos = false;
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
      this.titularService.createTitular(this.titular)
      .subscribe((response) => {
        this.getAllTitular();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.causa.descripcionCausa}</b> : ${response.mensaje}`,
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
    });
  }
  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }
  validarCampos(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      this.mostrarCampos = true;
    } else {
      this.mostrarCampos = false;
      this.titular.persona.complemento = "";
      this.titular.persona.extension = null;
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
    this.personaBusqueda.fechaNacimiento = null;
    this.ngModal.dismissAll();
  }
}
