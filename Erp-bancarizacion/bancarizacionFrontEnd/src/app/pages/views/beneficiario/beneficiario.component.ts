import { Component, OnInit } from '@angular/core';
import { Beneficiario } from '../../../entities/beneficiario';
import { BeneficiarioService } from './beneficiario.service';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { ActivatedRoute } from '@angular/router';
import swal from "sweetalert2";
import { host } from '../../../config/constantes';
import { HttpEventType } from '@angular/common/http';

@Component({
  selector: 'app-beneficiario',
  templateUrl: './beneficiario.component.html'
})
export class BeneficiarioComponent implements OnInit {

  dbeneficiarios: Beneficiario[];
  dbeneficiario: Beneficiario;
  total: number;
  modalOptions:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "BENEFICIARIOS";
  estadoBoton: boolean;
  
  /*******Para paginador*******/
 itemsPage:number;
 currenPage:number;
 totalElements:number;
 totalPages:number;
 pagina:number=0;  

 buscar:String;
 pageSize:number;
  /****************************/  

  /*******Para LOGO*******/
    extractobancario: File;
    cartadesolicitud: File;
    host=`${host}/api/multimedia/mostrararchivo/`;
    progreso: number = 0;
  /****************************/ 

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private activateRoute: ActivatedRoute) { 
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.getBeneficiarioVerificadoPaginado();
    this.estadoBoton = true;
    console.log("ingreso a controles beneficiario")
  }

  getBeneficiarioVerificadoPaginado() {
   /* this.beneficiarioService.getBeneficiarioVerificadoPaginado(this.pagina)
    .subscribe((response) => {
      this.dbeneficiarios = response.content;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });*/
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBeneficiarioVerificadoPaginado();
  };

  /*delete(beneficiario) {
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
  }

  amBeneficiario(beneficiario, am) {
    this.ngModal.open(am, this.modalOptions);
    if (beneficiario !== undefined) {
      this.titulo = "Edicion de Registro";
      this.dbeneficiario = beneficiario;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo de Registro";
      this.dbeneficiario = new Beneficiario();
      this.nuevo = true;
    }
  }*/  

  close(): void {
    this.ngModal.dismissAll();
  }

}
