import { Component, OnInit } from '@angular/core';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import swal from "sweetalert2";
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { UploadService } from '../../upload/upload.service';
import {HttpEventType} from '@angular/common/http';
import { AmpliacionService } from '../../services/ampliacion/ampliacion.service';

@Component({
  selector: 'app-ampliacion',
  templateUrl: './ampliacion.component.html',
  styleUrls: ['./ampliacion.component.css']
})
export class AmpliacionComponent implements OnInit {

  tituloPanel:string='Test Servicio SEDEM';
  buscarBeneficiario:any={
    nroDocumento: '8558768',
    fechaNacimiento: '1988-08-15'
  };
  total:number=0;
  carga:boolean=false;
  paquetes:any;
  beneficiario:any={};
  paqueteElegido:any={};
  modalOptions: NgbModalOptions;
  respaldo: File;
  motivo: string;
  nuevaFechaLimite:string;
  tab:number=0;
  ampliaciones:any=[];
  cargandoReporte: boolean=false;
  reporteUrl:string='';

  constructor(
    private paqueteHabilitadoService:PaqueteHabilitadoService,
    private ampliacionesService:AmpliacionService,
    private ngModal:NgbModal,
    private uploadService: UploadService,
  ) { 
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size:'lg'
    };
  }

  ngOnInit() {
    this.getServicio(); 
    this.respaldo = null;   
  }

  getHistorial(id) {
    this.ampliacionesService.getHistorialAmpliaciones(id).subscribe((response) => {
      this.ampliaciones = response;
    });
  }

  getServicio(){
    this.carga= true;
    if(this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined){
      this.paqueteHabilitadoService.servicioSedem(this.buscarBeneficiario).subscribe((response) => {   
        this.paquetes=response;
        this.total= this.paquetes.length;
        this.carga= false;
      });
    }else{
      swal.fire(
        "Alerta!!",
        `<b>Los campos</b> : Número de documento y Fecha de nacimiento no deben estar vacios`,
        "warning"
      );
      this.carga= false;
    }    
  }

  modalEntrega(item, mEntregaPaquete){
    this.getHistorial(item.codigo_paquete_habilitado);
    this.paqueteElegido= item;
    this.ngModal.open(mEntregaPaquete, this.modalOptions);   
    this.ampliaciones = [];
    this.motivo = '';
    this.nuevaFechaLimite = '';
    this.respaldo = null;
  }

  seleccionarArchivo(event) {    
    const file = event.target.files[0];
    this.respaldo = file;
    if (file.type!=='application/pdf') {
      swal.fire(
        'Error al selecionar el Archivo',
        'El archivo debe ser tipo PDF',
        'error'
      );
      this.respaldo = null;
    }
  }

  ampliarPaquete(){

    if (this.respaldo === undefined) {
      swal.fire('Atencion!', 'Debe seleccionar un archivo para poder subir', 'error');
    } else {

      this.uploadService.subirArchivoAmpliacion(this.respaldo, this.paqueteElegido.codigo_paquete_habilitado, this.motivo, this.nuevaFechaLimite).subscribe((event) => {
        if (event.type === HttpEventType.Response) {
          const response: any = event.body;
          this.ngModal.dismissAll();
          swal.fire(
            'El archivo se subio correctamente',
            `<b>mensaje</b> : ${response.mensaje}`,
            'success'
          );
          this.respaldo = null;
          this.getServicio();
        }
      });
    }

  }

  close() {
    this.reporteUrl='';
    this.ngModal.dismissAll();
  }

  b64toBlob (b64Data, contentType='', sliceSize=512) {
    const byteCharacters = atob(b64Data);
    const byteArrays = [];

    for (let offset = 0; offset < byteCharacters.length; offset += sliceSize) {
      const slice = byteCharacters.slice(offset, offset + sliceSize);

      const byteNumbers = new Array(slice.length);
      for (let i = 0; i < slice.length; i++) {
        byteNumbers[i] = slice.charCodeAt(i);
      }

      const byteArray = new Uint8Array(byteNumbers);
      byteArrays.push(byteArray);
    }

    const blob = new Blob(byteArrays, {type: contentType});
    return blob;
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }

  getCargarReporte(item) {

    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }

    //console.log(item);
    this.cargandoReporte = true;
    this.ampliacionesService.obtenerPdf(item.idAmpliacion).subscribe((response)=>{
      //console.log(response);
      let data = response.pdf;
      let fileblob = this.b64toBlob(data, 'application/pdf');
      this.reporteUrl = window.URL.createObjectURL(fileblob);      
      this.visualizarReporte(); 
      this.cargandoReporte = false;
    });     
  }

  deleteAmpliacion(item) {
    this.ampliacionesService.deleteAmpliacion(item.idAmpliacion).subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire(
        'Se eliminó la ampliación',
        'success'
      );
      this.getServicio();
    });
  }

}
