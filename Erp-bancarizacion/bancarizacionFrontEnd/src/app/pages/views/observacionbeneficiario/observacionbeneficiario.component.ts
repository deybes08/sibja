import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from "sweetalert2";
import { host } from '../../../config/constantes';
import { Beneficiario } from '../../../entities/beneficiario';
import { LoginService } from '../login/login.service';
import { BeneficiarioService } from './../beneficiario/beneficiario.service';

@Component({
  selector: 'app-observacionbeneficiario',
  templateUrl: './observacionbeneficiario.component.html'
})
export class ObservacionbeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dbeneficiarios: Beneficiario[];
  total: number;
  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "BENEFICIARIOS OBSERVADOS";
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
 pageSize:number;
  /****************************/  

  /*******Para LOGO*******/
  extractobancario: File;
  cartadesolicitud: File;
  host=`${host}/api/beneficiario/mostrararchivo/`;
  progreso: number = 0;
  progreso1: number = 0;
  /****************************/ 

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private loginService: LoginService) { 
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
    this.dabonoCuentas = [{id:'NO',desc:'NO'},{id:'EP',desc:'EN PROCESO'},{id:'SI',desc:'SI'}];
  }

  getBeneficiarioObservadoPaginado(buscar:string) {
    this.beneficiarioService.getBeneficiarioObservadoPaginado(this.pagina,buscar)
    .subscribe((response) => {
      this.dbeneficiarios = response.content;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBeneficiarioObservadoPaginado(this.buscar);
  };

  mBeneficiario(beneficiario, am) {
    this.dbeneficiario = beneficiario;
    this.titulo = "Edicion de Registro Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
    this.ngModal.open(am, this.modalOptions);

    this.nuevo = false;
    this.dtipoCuentas = [{id:'2',desc:'Banca Bono Juana Azurduy'},{id:'1',desc:'Caja Ahorro'}];
  }

  update(form): void {
    if (form.form.valid) {

      if(this.dbeneficiario.cuentaBanco != this.dbeneficiario.cuentaBancoInformatico){
        this.dbeneficiario.cuentaBanco = this.dbeneficiario.cuentaBancoInformatico
      }

      this.usuarioWara = JSON.parse(this.loginService.leerCookie('usuarioWara')); 
      this.dbeneficiario.usuarioUpdate = this.usuarioWara.usuario;
      this.dbeneficiario.usuarioEstadistico = null;

      this.beneficiarioService.updateBeneficiario(this.dbeneficiario).subscribe((response) => {
        this.getBeneficiarioObservadoPaginado(this.buscar);
        
        this.ngModal.dismissAll();
        swal.fire(
          "Observacion Actualizada del Beneficiario",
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

  amDocumentos(beneficiario, amdocumentos) {
    this.dbeneficiario = beneficiario;
    this.titulo = "Edicion de Registro Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
    this.ngModal.open(amdocumentos, this.modalOptions);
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
            this.getBeneficiarioObservadoPaginado(this.buscar);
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
  }
}
