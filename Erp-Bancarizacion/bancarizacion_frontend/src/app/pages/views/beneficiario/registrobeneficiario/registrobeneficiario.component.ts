import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from "sweetalert2";
import { environment } from '../../../../../environments/environment';
import { Beneficiario } from '../../../../entities/beneficiario';
import { Departamento } from '../../../../entities/departamento';
import { PersonaBJA } from '../../../../entities/personaBJA';
import { Seguimiento } from '../../../../entities/seguimiento';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { PersonaBJAService } from '../../personaBJA/personaBJA.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { BeneficiarioService } from '../beneficiario.service';

@Component({
  selector: 'app-registrobeneficiario',
  templateUrl: './registrobeneficiario.component.html'
})
export class RegistrobeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dpersonasBJA: PersonaBJA[];
  dpersonaBJA: PersonaBJA;
  dseguimiento: Seguimiento;
  dseguimientos: Seguimiento[];
  dobservacionPersona: PersonaBJA[];
  total: number;
  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "REGISTRO BENEFICIARIOS";
  usuarioWara;
  dtipoCuentas = [];
  dabonoCuentas = [];
  
  /*******Para paginador*******/
 itemsPage:number;
 currenPage:number;
 totalElements:number;
 totalPages:number;
 pagina:number=0;  

 buscar:string;
 estado:string;
 pageSize:number;
  /****************************/  

  /*******Para LOGO*******/
  extractobancario: File;
  cartadesolicitud: File;
  host=`${environment.host}/api/beneficiario/mostrararchivo/`;
  progreso: number = 0;
  progreso1: number = 0;
  /****************************/ 
  carga: boolean = false;
  cargaobservacion: boolean = false;
  host_wara = `${environment.host_wara}`;

    /*******iamgen******/
    imagen1 : boolean;
    imagen2 : boolean;

  /*Usuario*/
  dusuario: Usuario = new Usuario();
  ddepartamentoUsuario: Departamento = new Departamento();
  habilitar: Boolean = false;

  constructor(private beneficiarioService: BeneficiarioService,private personaBJAService: PersonaBJAService, private ngModal:NgbModal, private loginService: LoginService,
    private usuarioService: UsuarioService ){ 
    this.modalOptions = {
      backdrop: 'static',
      size:'xl',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };

    this.modalOptionsDocumentos = {
      backdrop: 'static',
      size:'lg',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.estado = "NO";
    this.dabonoCuentas = [{id:'NO',desc:'NO'},{id:'EP',desc:'EN PROCESO'},{id:'SI',desc:'SI'},{id:'OBS',desc:'OBS'},{id:'CONSULTAR',desc:'VER ESTADO'}];
    this.dtipoCuentas = [{id:'2',desc:'Banca Bono Juana Azurduy'},{id:'1',desc:'Caja Ahorro'}];
    this.progreso = 0;
    this.progreso1 = 0;
    this.buscar = '*'
    this.imagen1 = false;
    this.imagen2 = false;
/*
    this.usuarioWara = JSON.parse(this.loginService.leerCookie('usuarioWara'));
    if(this.usuarioWara == null){
      swal
      .fire({
        title: "Usuario Wara no Existe?",
        text: "¡El usuario que esta Utilizando no proviene del Sistema Wara \n"+
           "para continuar Tiene que estar logueado con un Usuario del Sistema Wara!\n"+
           "por lo cual sera redireccionado al Usuario WARA",
        icon: "warning",
        showCancelButton: false,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Cerrar Session!",
        allowOutsideClick: false,
        allowEscapeKey: false,
        allowEnterKey :false
      })
      .then((result) => {
        if (result.value) {
          window.location.href= this.host_wara,true;
        }
      });
    }*/

    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getDepartamentosUsuario(this.dusuario);
  }

  getDepartamentosUsuario(dusuario) {
    this.usuarioService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentoUsuario = response.departamento;
    });
  }

  getPersonasSinCuentaPaginado(buscar:string,estado:string) {
    this.dpersonasBJA = null;
    this.carga = true;
    
    if(estado == 'NO'){
      this.personaBJAService.getPersonasSinAbonoCuentaEstado(this.pagina,buscar.toUpperCase(),estado) 
      .subscribe((response) => {
        this.dpersonasBJA = response.content;
        this.carga = false;
  
        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
    }

    if((estado == 'EP' || estado == 'SI' || estado == 'OBS')){
      this.personaBJAService.getPersonasSinAbonoCuentaDepartamento(this.pagina,buscar.toUpperCase(),estado,this.ddepartamentoUsuario.descripcion)  //this.usuarioWara.departamento 
      .subscribe((response) => {
        this.dpersonasBJA = response.content;
        this.carga = false;
  
        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
    }

    if(estado == 'CONSULTAR'){
      this.personaBJAService.getPersonasSinAbonoCuentaEstado(this.pagina,buscar.toUpperCase(),'SI') 
      .subscribe((response) => {
        this.dpersonasBJA = response.content;
        this.carga = false;
  
        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
    }
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
  };

  getBeneficiarioDocumentoIdentidad(personabja,am) {
    this.beneficiarioService.getBeneficiarioIdCodigoUnico(personabja.id,personabja.codigoUnico)
    .subscribe((response) => {
      this.dbeneficiario = response.Beneficiario;
      this.titulo = "Edicion de Registro Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
      this.ngModal.open(am, this.modalOptions);
    });
  }

  getPersonasObservaciones(carnet,codigoUnico) {
    this.cargaobservacion = true;
    this.personaBJAService.getPersonasObservaciones(carnet,codigoUnico)
    .subscribe((response) => {
      this.cargaobservacion = false;
      this.dobservacionPersona = response;
    });
  }

  aBeneficiario(personabja, am) {
    this.ngModal.open(am, this.modalOptions);

    this.nuevo = true;
    this.titulo = "Nuevo de Registro Beneficiario";
    this.dbeneficiario = new Beneficiario();

    this.dbeneficiario.usuarioInformatico = this.dusuario.usuario; //this.usuarioWara.usuario 
    this.dbeneficiario.departamento = personabja.departamentoBancarizacion// this.ddepartamentoUsuario.descripcion 

    this.dpersonaBJA = personabja;  
    this.dbeneficiario.primerNombre = this.dpersonaBJA.primerNombre;
    this.dbeneficiario.segundoNombre = this.dpersonaBJA.segundoNombre;
    this.dbeneficiario.tercerNombre = this.dpersonaBJA.tercerNombre;
    this.dbeneficiario.primerApellido = this.dpersonaBJA.primerApellido;
    this.dbeneficiario.segundoApellido = this.dpersonaBJA.segundoApellido;
    this.dbeneficiario.tercerApellido = this.dpersonaBJA.tercerApellido;
    this.dbeneficiario.documentoIdentidad = this.dpersonaBJA.documentoIdentidad;
    this.dbeneficiario.fechaNacimiento = this.dpersonaBJA.fechaNacimiento;
    this.dbeneficiario.celular = this.dpersonaBJA.celular;

    if(parseInt(this.dpersonaBJA.cuentaBancariaUsuario) !== 0){
      this.dbeneficiario.cuentaBanco = parseInt(this.dpersonaBJA.cuentaBancariaUsuario);
    }     

    this.getPersonasObservaciones(this.dpersonaBJA.documentoIdentidad,this.dpersonaBJA.codigoUnico);
  }

  mBeneficiario(personabja, am) {
    this.getBeneficiarioDocumentoIdentidad(personabja,am);
    this.dpersonaBJA = personabja;  
    this.nuevo = false;
  }

  create(form,amdocumentos): void {  
    if (form.form.valid) {

      this.dseguimiento = new Seguimiento();
      this.dbeneficiario.seguimientos = [];
      this.dseguimiento.usuario =  this.dusuario.usuario  //this.usuarioWara.usuario;
      this.dseguimiento.observacion = 'Creacion del Beneficiario en estado Espera';
      this.dseguimiento.fechaRegistro = new Date();
      this.dbeneficiario.seguimientos.push(this.dseguimiento);

      if(parseInt(this.dpersonaBJA.cuentaBancariaUsuario) !== 0){
        if(this.dbeneficiario.cuentaBanco.toString().length == 14)
        {
          if(this.dbeneficiario.cuentaBanco === this.dbeneficiario.cuentaBancoInformatico){
            this.dbeneficiario.id = this.dpersonaBJA.id;
            this.dbeneficiario.codigoUnico = this.dpersonaBJA.codigoUnico; 
     
            this.habilitar = true;
            this.beneficiarioService.createBeneficiario(this.dbeneficiario).subscribe((response) => {
              this.dbeneficiario = response.Beneficiario;
              this.ngModal.dismissAll();  
            
              this.ngModal.open(amdocumentos, this.modalOptions);    
              this.progreso = 0; this.progreso1 = 0;
              this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
            });
          }else{
            swal.fire(
              "Atencion!",
              "La Cuenta de Banco Registrada por el Medico no Coincide con la Cuenta de Banco Ingresada",
              "error"
            );
          }
        }else{
          swal.fire(
            "Cuenta de Banco no Valida!",
            "La Cuenta de Banco debe tener 14 Caracteres",
            "error"
          );
        }
      }else {

        if(this.dbeneficiario.cuentaBancoInformatico.toString().length == 14)
        {
          this.dbeneficiario.cuentaBanco = this.dbeneficiario.cuentaBancoInformatico;

          this.dbeneficiario.id = this.dpersonaBJA.id;
          this.dbeneficiario.codigoUnico = this.dpersonaBJA.codigoUnico; 
    
          this.habilitar = true;
          this.beneficiarioService.createBeneficiario(this.dbeneficiario).subscribe((response) => {
            this.dbeneficiario = response.Beneficiario;
            this.ngModal.dismissAll();

            this.ngModal.open(amdocumentos, this.modalOptions);   
            this.progreso = 0; this.progreso1 = 0;
            this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
          });
        }else{
          swal.fire(
            "Cuenta de Banco no Valida!",
            "La Cuenta de Banco debe tener 14 Caracteres",
            "error"
          );
        }
      }

    } else {
      swal.fire(
        "Atencion!",
        "Algunos campos del formulario no estan correctamente llenados",
        "error"
      );
    }
  }

  update(form): void {
    if (form.form.valid) {

      if(this.dbeneficiario.cuentaBanco != this.dbeneficiario.cuentaBancoInformatico){
        this.dbeneficiario.cuentaBanco = this.dbeneficiario.cuentaBancoInformatico
      }

      this.dbeneficiario.usuarioUpdate = this.dusuario.usuario //this.usuarioWara.usuario;

      this.dseguimiento = new Seguimiento();
      this.dseguimiento.usuario = this.dusuario.usuario //this.usuarioWara.usuario;
      this.dseguimiento.observacion = 'Modificacion de datos del beneficiario';
      this.dseguimiento.fechaRegistro = new Date();
      this.dbeneficiario.seguimientos.push(this.dseguimiento);

      this.beneficiarioService.updateBeneficiario(this.dbeneficiario).subscribe((response) => {
        this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
        
        this.ngModal.dismissAll();
        swal.fire(
          "Actualizacion Beneficiario",
          `<b>${(response.Beneficiario.primerNombre +' '+ response.Beneficiario.segundoNombre +' '+ response.Beneficiario.tercerNombre +' '+response.Beneficiario.primerApellido +' '+ 
          response.Beneficiario.segundoApellido+' '+ response.Beneficiario.tercerApellido)}</b> : ${response.mensaje}`,
          "success"
        );
      });
      }
      else {
        swal.fire('Atencion!', 'Algunos campos del formulario no estan correctamente llenados', 'error');
      }
  }

  amDocumentos(personabja, amdocumentos) {
    this.getBeneficiarioDocumentoIdentidad(personabja,amdocumentos);
    this.nuevo = false;
    this.progreso = 0; this.progreso1 = 0;
  }  

  seleccionarExtractoBancario(event) {
    this.extractobancario = event.target.files[0];
    this.progreso = 0;
    let nombreArchivoeb = event.target.files[0].name;
    let extencionesPermitidas =
      /(.jpg|.jpeg|.png|.gif)$/i;
    if (!extencionesPermitidas.exec(nombreArchivoeb)) {
      swal.fire(
        "Error al selecionar el Archivo",
        "El archivo debe pertenecer a uno de los siguientes tipos Imagen",
        "error"
      );
      this.extractobancario = null;
    }
  }

  seleccionarCartadeSolicitud(event) {
    this.cartadesolicitud = event.target.files[0];
    this.progreso1 = 0;
    let nombreArchivocs = event.target.files[0].name;
    let extencionesPermitidas =
      /(.jpg|.jpeg|.png|.gif)$/i;
    if (!extencionesPermitidas.exec(nombreArchivocs)) {
      swal.fire(
        "Error al selecionar el Archivo",
        "El archivo debe pertenecer a uno de los siguientes tipos Imagen",
        "error"
      );
      this.cartadesolicitud = null;
    }
  }

  updateDocumentos(form): void {
    if (form.form.valid) {
      if(this.dbeneficiario.extractoBancario == null && this.dbeneficiario.cartaSolicitud == null){
        if(this.extractobancario == undefined && this.cartadesolicitud == undefined){
          swal.fire('Atencion!', 'El Extracto bancario y la Carta de Solicitud son de Caracter !Obligatorio', 'error');
        }else{
          this.cargarDocumentos();
        }
      }else{
          this.cargarDocumentos();
      }
    } else {
      swal.fire(
        "Atencion!",
        "Algunos campos del formulario nos estan correctamente llenados",
        "error"
      );
    }
  }

  cargarDocumentos(){
    if (this.extractobancario == undefined) {
      this.extractobancario = new File(new Array<Blob>(), "Clear.jpg", {
        type: "application/jpg",
      });
    }
    if (this.cartadesolicitud == undefined) {
      this.cartadesolicitud = new File(new Array<Blob>(), "Clear.jpg", {
        type: "application/jpg",
      });
    }

    this.beneficiarioService.updateDocumentos(this.extractobancario, this.cartadesolicitud, this.dbeneficiario).subscribe((event) => {
      if (event.type === HttpEventType.UploadProgress) {
        this.progreso = Math.round((event.loaded / event.total) * 100);
      } else if (event.type === HttpEventType.Response) {
        let response: any = event.body;

        this.habilitar = false;
        //this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
        this.ngModal.dismissAll();
        swal.fire(
          "Actualizacion de Documentos Beneficiario Exitoso",
          `<b>${response.beneficiario.primerNombre} ${response.beneficiario.segundoNombre} ${response.beneficiario.tercerApellido} ${response.beneficiario.primerApellido} ${response.beneficiario.segundoApellido} ${response.beneficiario.tercerApellido}</b> : ${response.mensaje}`,
          "success"
        );
        this.extractobancario = null;
        this.cartadesolicitud = null;
        this.dpersonasBJA = [];
        
      };
    });
  }

  obsBeneficiario(personabja, obs) {
    this.getBeneficiarioDocumentoIdentidad(personabja,obs);
    this.dseguimiento = new Seguimiento();
    this.dpersonaBJA = personabja;  
    this.nuevo = false;
    this.progreso = 0; this.progreso1 = 0;
  }  

  normal(){
    this.imagen1 = false;
    this.imagen2 = false;
  }

  ampliar(imagen){
    if(imagen == 'img1'){
      this.imagen2 = true;
    }else{
      this.imagen1 = true;
    }
  }

  updateObservacion(form): void {
    if (form.form.valid) {  

      this.dbeneficiario.observado = false;
      this.dbeneficiario.cuentaBanco = this.dbeneficiario.cuentaBancoInformatico;
      this.dbeneficiario.usuarioUpdate = this.dusuario.usuario //this.usuarioWara.usuario;

      this.dseguimiento.usuario = this.dusuario.usuario //this.usuarioWara.usuario;
      this.dseguimiento.observacion = 'Correccion de observaciones';
      this.dseguimiento.fechaRegistro = new Date();
      this.dbeneficiario.seguimientos.push(this.dseguimiento);

      this.beneficiarioService.updateBeneficiario(this.dbeneficiario).subscribe((response) => {
        this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
        
        this.ngModal.dismissAll();
        swal.fire(
          "Observacion Corregida con Exito",
          `<b>${(response.Beneficiario.primerNombre +' '+ response.Beneficiario.segundoNombre +' '+ response.Beneficiario.tercerNombre +' '+response.Beneficiario.primerApellido +' '+ 
          response.Beneficiario.segundoApellido+' '+ response.Beneficiario.tercerApellido)}</b> : ${response.mensaje}`,
          "success"
        );
      });
    }
      else {
        swal.fire('Atencion!', 'Algunos campos del formulario no estan correctamente llenados', 'error');
      }
  }

  
  updateObservacionDocumentos(): void {

      this.dbeneficiario.observado = false;
      this.dbeneficiario.cuentaBanco = this.dbeneficiario.cuentaBancoInformatico;
      this.dbeneficiario.usuarioUpdate = this.dusuario.usuario //this.usuarioWara.usuario;

      this.dseguimiento.usuario = this.dusuario.usuario //this.usuarioWara.usuario;
      this.dseguimiento.observacion = 'Correccion de observaciones Documentos';
      this.dseguimiento.fechaRegistro = new Date();
      this.dbeneficiario.seguimientos.push(this.dseguimiento);

      this.beneficiarioService.updateBeneficiario(this.dbeneficiario).subscribe((response) => {
        this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
        
        this.ngModal.dismissAll();
        this.cargarDocumentos();
      });

  }

  close(): void {
    this.ngModal.dismissAll();
    this.dbeneficiario = null;
    this.dpersonaBJA = null;
  }
}
