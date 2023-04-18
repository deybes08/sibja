import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { environment } from '../../../../environments/environment';
import { Beneficiario } from '../../../entities/beneficiario';
import { PersonaBJA } from '../../../entities/personaBJA';
import { Seguimiento } from '../../../entities/seguimiento';
import { LoginService } from '../login/login.service';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import { BeneficiarioService } from './../beneficiario/beneficiario.service';

import { ReporteBancarizacionBeneficiariaService } from './../reporte/reporte-beneficiaria.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-beneficiario',
  templateUrl: './beneficiario.component.html',
})
export class BeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dpersonasBJA: PersonaBJA[];
  dpersonaBJA: PersonaBJA;
  dseguimiento: Seguimiento;
  dseguimientos: Seguimiento[];
  total: number;
  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "LISTA DE BENEFICIARIOS";
  dabonoCuentas = [];

  modalOptionsPdf: NgbModalOptions;

  reporteUrl: string;
  tituloReporte: string = 'Reporte Bancarizacion Beneficiaria';

  cargandoReporte: boolean = false;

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
  host=`${environment.host}/api/beneficiario/mostrararchivo/`;
  /****************************/
  carga: boolean = false;

  /*******iamgen******/
  imagen1 : boolean;
  imagen2 : boolean;

  constructor(
    private beneficiarioService: BeneficiarioService,
    private reporteBancarizacionBeneficiariaService: ReporteBancarizacionBeneficiariaService,
    private personaBJAService: PersonaBJAService,
    private ngModal:NgbModal,
    private loginService: LoginService) {
    this.modalOptions = {
      backdrop: 'static',
      size:'lg',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

    this.modalOptionsDocumentos = {
      backdrop: 'static',
      size:'xl',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.estado = "NO";
    this.buscar = '*'
    this.dabonoCuentas = [{id:'NO',desc:'NO'},{id:'EP',desc:'EN PROCESO'},{id:'SI',desc:'SI'},{id:'OBS',desc:'OBS'},{id:'DB',desc:'DB'}];
  }

  getPersonasSinCuentaPaginado(buscar:string,estado:string) {
    this.dpersonasBJA = null;
    this.carga = true;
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

  cambioPagina(event) {
    this.pagina = event-1;
    this.getPersonasSinCuentaPaginado(this.buscar,this.estado);
  };

  getBeneficiarioDocumentoIdentidad(personabja,am,tipo) {
    this.beneficiarioService.getBeneficiarioIdCodigoUnico(personabja.id,personabja.codigoUnico)
    .subscribe((response) => {
      this.dbeneficiario = response.Beneficiario;
      this.titulo = "Edicion de Registro Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
      if(tipo === 'obs'){
        this.ngModal.open(am, this.modalOptions);
      }else if(tipo === 'doc'){
        this.ngModal.open(am, this.modalOptionsDocumentos);
      }
    });
  }

  amDocumentos(personabja, amdocumentos) {
    this.getBeneficiarioDocumentoIdentidad(personabja,amdocumentos,'doc');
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

  obsBeneficiario(personabja, obs) {
    this.getBeneficiarioDocumentoIdentidad(personabja,obs,'obs');
    this.dseguimiento = new Seguimiento();
    this.dpersonaBJA = personabja;
    this.nuevo = false;
  }



  //-- Reportes de Beneficiarias --//

  getCargarReporte(mPdf) {
    this.ngModal.open(mPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijo();
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizadorr');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteBancarizacionBeneficiario();
  }

  getReporteBancarizacionBeneficiario() {
    this.reporteBancarizacionBeneficiariaService.getReporteBancarizacionBeneficiariaPdf(this.estado, this.buscar).pipe(
      catchError(e => {
        Swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizadorr').appendChild(reporte);
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dbeneficiario = null;
    this.dpersonaBJA = null;
  }
  /*close() {
    this.ngModal.dismissAll();
  }*/

}
