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

  dbeneficiario: Beneficiario = new Beneficiario();
  dpersonasBJA: PersonaBJA[];
  dpersonaBJA: PersonaBJA;
  total: number;
  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "REGISTRO BENEFICIARIOS";
  estadoBoton: boolean;
  usuarioWara;
  dtipoCuentas = [];
  
  /*******Para paginador*******/
 itemsPage:number;
 currenPage:number;
 totalElements:number;
 totalPages:number;
 pagina:number=0;  

 buscar:string;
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
  }

  ngOnInit() {
    this.estadoBoton = true;

    this.usuarioWara = JSON.parse(this.loginService.leerCookie('usuarioWara'));
      this.dbeneficiario.usuarioInformatico = this.usuarioWara.usuario;
      console.log(this.dbeneficiario.usuarioInformatico);
  }

  getPersonasSinCuentaPaginado(buscar:string) {
    this.personaBJAService.getPersonasSinAbonoCuenta(this.pagina,buscar)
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
    this.getPersonasSinCuentaPaginado(this.buscar);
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

  amBeneficiario(personabja, am) {
    console.log(am)
    this.ngModal.open(am, this.modalOptions);

      this.titulo = "Nuevo de Registro";
     // this.dbeneficiario = new Beneficiario();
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
      this.nuevo = true;
      this.dtipoCuentas = [{id:'2',desc:'Banca Bono Juana Azurduy'},{id:'1',desc:'Caja Ahorro'}];
  }  

  seleccionarExtractoBancario(event) {
    this.extractobancario = event.target.files[0];
    this.progreso = 0;
    let nombreArchivo = event.target.files[0].name;
    let extencionesPermitidas =
      /(.jpg|.jpeg|.png|.gif)$/i;
    if (!extencionesPermitidas.exec(nombreArchivo)) {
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
    let nombreArchivo = event.target.files[0].name;
    let extencionesPermitidas =
      /(.jpg|.jpeg|.png|.gif)$/i;
    if (!extencionesPermitidas.exec(nombreArchivo)) {
      swal.fire(
        "Error al selecionar el Archivo",
        "El archivo debe pertenecer a uno de los siguientes tipos Imagen",
        "error"
      );
      this.cartadesolicitud = null;
    }
  }

  create(form,amdocumentos): void {
    if (form.form.valid) {
      if(this.dpersonaBJA.cuentaBancaria !== 0){
        console.log("beneficiario con cuenta ")
        if(this.dbeneficiario.cuentaBanco === this.dbeneficiario.cuentaBancoInformatico){
          this.dbeneficiario.verificado = false;
          this.dbeneficiario.id = this.dpersonaBJA.id;
          this.dbeneficiario.codigoUnico = this.dpersonaBJA.codigoUnico; 
    
          this.beneficiarioService.createBeneficiario(this.dbeneficiario).subscribe((response) => {
            //this.getPersonasSinCuentaPaginado('');
            //this.ngModal.dismissAll();
           /* swal.fire(
              "Nuevo Beneficiario",
              `<b>${response.beneficiario.nombreCompleto}</b> : ${response.mensaje}`,
              "success"
            );*/
            this.dbeneficiario = response.beneficiario;

            this.modalOptionsDocumentos = {
              backdrop: 'static',
              size:'xl',
              backdropClass: 'customBackdrop',      
              keyboard: false
            };

            this.ngModal.open(amdocumentos, this.modalOptionsDocumentos);
            this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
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
        this.dbeneficiario.verificado = false;
        this.dbeneficiario.id = this.dpersonaBJA.id;
        this.dbeneficiario.codigoUnico = this.dpersonaBJA.codigoUnico; 
  
        this.beneficiarioService.createBeneficiario(this.dbeneficiario).subscribe((response) => {
          //this.getPersonasSinCuentaPaginado('');
          //this.ngModal.dismissAll();
         /* swal.fire(
            "Nuevo Beneficiario",
            `<b>${response.beneficiario.nombreCompleto}</b> : ${response.mensaje}`,
            "success"
          );*/
          this.dbeneficiario = response.Beneficiario;
          
          this.modalOptionsDocumentos = {
            backdrop: 'static',
            size:'xl',
            backdropClass: 'customBackdrop',      
            keyboard: false
          };


          this.ngModal.open(amdocumentos, this.modalOptionsDocumentos);
          this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
        });
      }

    } else {
      swal.fire(
        "Atencion!",
        "Algunos campos del formulario nos estan correctamente llenados",
        "error"
      );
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

      this.beneficiarioService.updateDocumentos(this.extractobancario, this.cartadesolicitud, this.dbeneficiario)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.getPersonasSinCuentaPaginado('');
            this.ngModal.dismissAll();
            swal.fire(
              "Creado",
              `<b>${response.beneficiario.primerNombre} ${response.beneficiario.segundoNombre} ${response.beneficiario.primerApellido} ${response.beneficiario.segundoApellido} ${response.beneficiario.tercerApellido}</b> : ${response.mensaje}`,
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
  }
}
