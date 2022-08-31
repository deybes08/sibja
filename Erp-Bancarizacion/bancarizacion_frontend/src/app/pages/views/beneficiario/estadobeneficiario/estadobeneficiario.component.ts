import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { environment } from '../../../../../environments/environment';
import { Beneficiario } from '../../../../entities/beneficiario';
import { ControlesBeneficiario } from '../../../../entities/controlesBeneficiario';
import { ControlesObservados } from '../../../../entities/controlesObservados';
import { PersonaBJA } from '../../../../entities/personaBJA';
import { Seguimiento } from '../../../../entities/seguimiento';
import { PersonaBJAService } from '../../personaBJA/personaBJA.service';
import { BeneficiarioService } from '../beneficiario.service';
import { EstadobeneficiarioService } from './estadobeneficiario.service';

@Component({
  selector: 'app-estadobeneficiario',
  templateUrl: './estadobeneficiario.component.html'
})
export class EstadobeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dpersonaBJA: PersonaBJA = new PersonaBJA();
  dseguimiento: Seguimiento;
  dcontrolesBeneficiariosActivados: ControlesBeneficiario[];
  dcontrolesBeneficiariosPagados: ControlesBeneficiario[];
  dcontrolesObservados: ControlesObservados[];
  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrar: Boolean = false;
  buscar:string;

  /*******imagen******/
  host=`${environment.host}/api/beneficiario/mostrararchivo/`;
  imagen1 : boolean;
  imagen2 : boolean;

  /*******Para paginador*******/
  paginaActivado:number=0;  
  itemsPageActivado:number;
  currenPageActivado:number;
  totalElementsActivado:number;
  totalPagesActivado:number;


  paginaPagado:number=0;  
  itemsPagePagado:number;
  currenPagePagado:number;
  totalElementsPagado:number;
  totalPagesPagado:number;

  paginaObs:number=0;  
  itemsPageObs:number;
  currenPageObs:number;
  totalElementsObs:number;
  totalPagesObs:number;

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private personaBjaService: PersonaBJAService,
    private estadobeneficiarioService: EstadobeneficiarioService) {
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
  }

  getPersonaBja(buscar){
    this.mostrar = false;
    this.personaBjaService.getPersonaBja(buscar)
    .subscribe((response) => {
      this.mostrar = true;
      this.dpersonaBJA = response.persona;
      this.buscar = this.dpersonaBJA.documentoIdentidad;
      this.getControlesActivadosUltimaActivacionPaginado();
      this.getfindAllControlesPagadosAbonoPaginado();
      this.getfindAllControlesObservadosAbonoPaginado();
    });
  }

  getControlesActivadosUltimaActivacionPaginado() {
    this.estadobeneficiarioService.getControlesActivadosUltimaActivacionPaginado(this.paginaActivado,this.buscar)
    .subscribe((response) => {
      this.dcontrolesBeneficiariosActivados = response.content;

      this.itemsPageActivado = response.pageable.pageSize;
      this.currenPageActivado = response.pageable.pageNumber+1;
      this.totalElementsActivado = response.totalElements;
      this.totalPagesActivado = response.totalPages;
    });
  }

  getfindAllControlesPagadosAbonoPaginado() {
    this.estadobeneficiarioService.getfindAllControlesPagadosAbonoPaginado(this.paginaPagado,this.buscar)
    .subscribe((response) => {
      this.dcontrolesBeneficiariosPagados = response.content;

      this.itemsPagePagado = response.pageable.pageSize;
      this.currenPagePagado = response.pageable.pageNumber+1;
      this.totalElementsPagado = response.totalElements;
      this.totalPagesPagado = response.totalPages;
    });
  }

  getfindAllControlesObservadosAbonoPaginado() {
    this.estadobeneficiarioService.getfindAllControlesObservadosAbonoPaginado(this.paginaObs,this.buscar)
    .subscribe((response) => {
      this.dcontrolesObservados = response.content;

      this.itemsPageObs = response.pageable.pageSize;
      this.currenPageObs = response.pageable.pageNumber+1;
      this.totalElementsObs = response.totalElements;
      this.totalPagesObs = response.totalPages;
    });
  }

  cambioPaginaActivado(event) {
    this.paginaActivado = event-1; 
    this.getControlesActivadosUltimaActivacionPaginado();
  };

  cambioPaginaPagado(event) {
    this.paginaPagado = event-1; 
    this.getfindAllControlesPagadosAbonoPaginado();
  };

  cambioPaginaObservado(event) {
    this.paginaObs = event-1; 
    this.getfindAllControlesObservadosAbonoPaginado();
  };

  getBeneficiarioDocumentoIdentidad(personabja) {
    this.beneficiarioService.getBeneficiarioIdCodigoUnico(personabja.id,personabja.codigoUnico)
    .subscribe((response) => {
      this.dbeneficiario = response.Beneficiario;
      this.titulo = "Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
    });
  }

  amDocumentos(personabja, amdocumentos) {
    this.getBeneficiarioDocumentoIdentidad(personabja);
    this.ngModal.open(amdocumentos, this.modalOptionsDocumentos);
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
    this.getBeneficiarioDocumentoIdentidad(personabja);
    this.ngModal.open(obs, this.modalOptions);
    this.dseguimiento = new Seguimiento();
    this.dpersonaBJA = personabja;  
    this.nuevo = false;
  }  

  close(): void {
    this.ngModal.dismissAll();
    this.dbeneficiario = null;
  }

}
