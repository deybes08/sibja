import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from "sweetalert2";
import { host } from '../../../config/constantes';
import { Beneficiario } from '../../../entities/beneficiario';
import { PersonaBJA } from '../../../entities/personaBJA';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import { BeneficiarioService } from './../beneficiario/beneficiario.service';

@Component({
  selector: 'app-verificacionbeneficiario',
  templateUrl: './verificacionbeneficiario.component.html'
})
export class VerificacionbeneficiarioComponent implements OnInit {

  dbeneficiarios: Beneficiario[];
  dbeneficiario: Beneficiario;
  total: number;
  modalOptions:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "VERIFICACION BENEFICIARIOS";
  estadoBoton: boolean;
  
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

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private activateRoute: ActivatedRoute) { 
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.estadoBoton = true;
  }

  getPersonasBeneficiarioPaginado(buscar:string) {
    this.beneficiarioService.getPersonasBeneficiarioPaginado(this.pagina,buscar)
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
    this.getPersonasBeneficiarioPaginado(this.buscar);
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

  amBeneficiario(beneficiario, am) {
    this.ngModal.open(am, this.modalOptions);

      this.titulo = "Edicion de Registro";
      this.dbeneficiario = beneficiario;
      this.nuevo = false;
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

  update(form): void{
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
    /*  
      this.beneficiarioService
      .updateBeneficiario(this.extractobancario, this.cartadesolicitud, this.dbeneficiario)
      .subscribe((event) => {
        this.getPersonasBeneficiarioPaginado('');
          this.ngModal.dismissAll();
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            swal.fire(
              "Actualizacion",
              `<b>${response.beneficiario.nombre}</b> : ${response.mensaje}`,
              "success"
            );
            this.extractobancario = null;
            this.cartadesolicitud = null;
          }
      });*/
    }
    else {
      swal.fire('Atencion!', 'Algunos campos del formulario nos estan correctamente llenados', 'error');
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
