import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from "sweetalert2";
import { host } from '../../../config/constantes';
import { Beneficiario } from '../../../entities/beneficiario';
import { PersonaBJA } from '../../../entities/personaBJA';
import { LoginService } from '../login/login.service';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import { BeneficiarioService } from './../beneficiario/beneficiario.service';


@Component({
  selector: 'app-registrobeneficiario',
  templateUrl: './registrobeneficiario.component.html'
})
export class RegistrobeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dpersonasBJA: PersonaBJA[];
  dpersonaBJA: PersonaBJA;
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
  host=`${host}/api/multimedia/mostrararchivo/`;
  progreso: number = 0;
  progreso1: number = 0;
  /****************************/ 

  constructor(private beneficiarioService: BeneficiarioService,private personaBJAService: PersonaBJAService, private ngModal:NgbModal, private loginService: LoginService) { 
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
    this.dabonoCuentas = [{id:'NO',desc:'NO'},{id:'EP',desc:'EN PROCESO'},{id:'SI',desc:'SI'}];
  }

  getPersonasSinCuentaPaginado(buscar:string,estado:string) {
    this.personaBJAService.getPersonasSinAbonoCuenta(this.pagina,buscar,estado)
    .subscribe((response) => {
      this.dpersonasBJA = response.content;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
  };

 /* delete(beneficiario) {
    swal
      .fire({
        title: "Estás seguro?",
        text: "¡No podrás revertir esto!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Si, elimínalo!",
      })
      .then((result) => {
        if (result.value) {
          this.beneficiarioService
            .deleteBeneficiario(beneficiario.idbeneficiario)
            .subscribe((response) => {
              this.dbeneficiarios = this.dbeneficiarios.filter((dat) => dat !== beneficiario);
              swal.fire("Eliminado!", `${response.mensaje}`, "success");
            });
        }
      });
  }*/

  getBeneficiarioDocumentoIdentidad(personabja,am) {
    this.beneficiarioService.getBeneficiarioIdCodigoUnico(personabja.id,personabja.codigoUnico)
    .subscribe((response) => {
      this.dbeneficiario = response.Beneficiario;
      this.titulo = "Edicion de Registro Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
      this.ngModal.open(am, this.modalOptions);
    });
  }

  aBeneficiario(personabja, am) {
    this.ngModal.open(am, this.modalOptions);
    this.usuarioWara = JSON.parse(this.loginService.leerCookie('usuarioWara'));
    
    this.nuevo = true;
    this.titulo = "Nuevo de Registro Beneficiario";
    this.dbeneficiario = new Beneficiario();

    this.dbeneficiario.usuarioInformatico = this.usuarioWara.usuario;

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

    if(this.dpersonaBJA.cuentaBancaria !== 0){
      this.dbeneficiario.cuentaBanco = this.dpersonaBJA.cuentaBancaria;
    }      

    this.dtipoCuentas = [{id:'2',desc:'Banca Bono Juana Azurduy'},{id:'1',desc:'Caja Ahorro'}];
  }  


  mBeneficiario(personabja, am) {
    this.getBeneficiarioDocumentoIdentidad(personabja,am);
    this.dpersonaBJA = personabja;  
    this.nuevo = false;
    this.dtipoCuentas = [{id:'2',desc:'Banca Bono Juana Azurduy'},{id:'1',desc:'Caja Ahorro'}];
  }

  create(form,amdocumentos): void {
    if (form.form.valid) {
      if(this.dpersonaBJA.cuentaBancaria !== 0){
        console.log("beneficiario con cuenta ")
        if(this.dbeneficiario.cuentaBanco === this.dbeneficiario.cuentaBancoInformatico){
          this.dbeneficiario.id = this.dpersonaBJA.id;
          this.dbeneficiario.codigoUnico = this.dpersonaBJA.codigoUnico; 
    
          this.beneficiarioService.createBeneficiario(this.dbeneficiario).subscribe((response) => {
          // this.getPersonasSinCuentaPaginado('');
            this.dbeneficiario = response.Beneficiario;
            this.ngModal.dismissAll();
          //   swal.fire(
          //     "Nuevo Beneficiario",
          //     `<b>${(response.Beneficiario.primerNombre +' '+ response.Beneficiario.segundoNombre +' '+ response.Beneficiario.tercerNombre +' '+response.Beneficiario.primerApellido +' '+ 
          //     response.Beneficiario.segundoApellido+' '+ response.Beneficiario.tercerApellido)}</b> : ${response.mensaje}`,
          //     "success"
          //   );   
          
            this.ngModal.open(amdocumentos, this.modalOptions);    
            this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
          });
        }else{
          swal.fire(
            "Atencion!",
            "La Cuenta de Banco Registrada por el Medico no Coincide con la Cuenta de Banco Ingresada",
            "error"
          );
        }
      }else {
        console.log("beneficiario sin cuenta ");
        this.dbeneficiario.cuentaBanco = this.dbeneficiario.cuentaBancoInformatico;

        this.dbeneficiario.id = this.dpersonaBJA.id;
        this.dbeneficiario.codigoUnico = this.dpersonaBJA.codigoUnico; 
  
        this.beneficiarioService.createBeneficiario(this.dbeneficiario).subscribe((response) => {
          // this.getPersonasSinCuentaPaginado('');
          this.dbeneficiario = response.Beneficiario;
          this.ngModal.dismissAll();
          //   swal.fire(
          //     "Nuevo Beneficiario",
          //     `<b>${(response.Beneficiario.primerNombre +' '+ response.Beneficiario.segundoNombre +' '+ response.Beneficiario.tercerNombre +' '+response.Beneficiario.primerApellido +' '+ 
          //     response.Beneficiario.segundoApellido+' '+ response.Beneficiario.tercerApellido)}</b> : ${response.mensaje}`,
          //     "success"
          //   );

          this.ngModal.open(amdocumentos, this.modalOptions);    
          this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
        });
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

      this.usuarioWara = JSON.parse(this.loginService.leerCookie('usuarioWara')); 
      this.dbeneficiario.usuarioUpdate = this.usuarioWara.usuario;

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
    this.getBeneficiarioDocumentoIdentidad(personabja.id,personabja.codigoUnico);

    if(this.dbeneficiario != null){
      this.ngModal.open(amdocumentos, this.modalOptionsDocumentos);
  
      this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
    }else{
      console.log('no existen datos del beneficiario');
    }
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
            this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
            this.ngModal.dismissAll();
            swal.fire(
              "Registro Beneficiario Exitoso",
              `<b>${response.beneficiario.primerNombre} ${response.beneficiario.segundoNombre} ${response.beneficiario.tercerApellido} ${response.beneficiario.primerApellido} ${response.beneficiario.segundoApellido} ${response.beneficiario.tercerApellido}</b> : ${response.mensaje}`,
              "success"
            );
            this.extractobancario = null;
            this.cartadesolicitud = null;
            
          };
        });
    } else {
      swal.fire(
        "Atencion!",
        "Algunos campos del formulario nos estan correctamente llenados",
        "error"
      );
    }
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dbeneficiario = null;
    this.dpersonaBJA = null;
  }
}
