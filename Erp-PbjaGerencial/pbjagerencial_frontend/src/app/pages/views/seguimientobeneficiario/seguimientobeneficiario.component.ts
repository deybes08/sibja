import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { environment } from '../../../../environments/environment';
import { Beneficiario } from '../../../entities/beneficiario';
import { CorresponsabilidadesBeneficiarioDTO } from '../../../entities/corresponsabilidadesBeneficiarioDTO';
import { PersonaBJA } from '../../../entities/personaBJA';
import { Seguimiento } from '../../../entities/seguimiento';
import { BeneficiarioService } from '../services/beneficiario/beneficiario.service';
import { PersonaBJAService } from '../services/personaBJA/personaBJA.service';
import { SeguimientobeneficiarioService } from './seguimientobeneficiario.service';

@Component({
  selector: 'app-seguimientobeneficiario',
  templateUrl: './seguimientobeneficiario.component.html'
})
export class SeguimientobeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dpersonasBJA: PersonaBJA[];
  dpersonaBJA: PersonaBJA = new PersonaBJA();
  dseguimiento: Seguimiento;
  dcorresponsabilidadesMadresDTO: CorresponsabilidadesBeneficiarioDTO[];
  dcorresponsabilidadesMenoresDTO: CorresponsabilidadesBeneficiarioDTO[];
  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrar: Boolean = false;
  mostrarlista: Boolean = false;
  carga: boolean = false;
  cargacorres: boolean = false;
  buscar:string;

  /*******imagen******/
  host=`${environment.host}/api/beneficiario/mostrararchivo/`;
  imagen1 : boolean;
  imagen2 : boolean;

  /*******Para paginador*******/
  pagina:number=0;  
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pageSize:number;


  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private personaBjaService: PersonaBJAService,
    private seguimientobeneficiarioService: SeguimientobeneficiarioService) {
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
    this.carga = true;
    this.personaBjaService.getAllPersonasBja(this.pagina,buscar)
    .subscribe((response) => {
      this.mostrar = true;
      this.carga = false;
      this.dpersonasBJA = response.content;
      if(this.dpersonasBJA.length == 1){
        this.mostrarlista = false;
        this.dpersonaBJA = this.dpersonasBJA[0];
        this.getfindAllCorresponsabilidadBeneficiario(this.dpersonaBJA.id);
      }else{
        this.mostrarlista = true;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      }
    });
  }

  getAllPersonasBja(){
    this.personaBjaService.getAllPersonasBja(this.pagina,this.buscar)
    .subscribe((response) => {
      this.dpersonasBJA = response.content;
    });
  }

  getElegirPersonaBja(personabja){
    this.mostrarlista = false;
    this.dpersonaBJA = personabja;
    this.getfindAllCorresponsabilidadBeneficiario(this.dpersonaBJA.id);
  }

  getfindAllCorresponsabilidadBeneficiario(idbeneficiario){
    this.cargacorres = true;
    this.seguimientobeneficiarioService.getfindAllCorresponsabilidadBeneficiario(idbeneficiario)
    .subscribe((response) => {
      this.cargacorres = false;
      this.dcorresponsabilidadesMadresDTO = response.Corresponsabilidad.filter((dat) => dat.tipo !== 'menor');
      this.dcorresponsabilidadesMenoresDTO = response.Corresponsabilidad.filter((dat) => dat.tipo !== 'madre');
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getAllPersonasBja();
  };

  getBeneficiarioDocumentoIdentidad(personabja,ammodal,tipo) {
    this.beneficiarioService.getBeneficiarioIdCodigoUnico(personabja.id,personabja.codigoUnico)
    .subscribe((response) => {
      this.dbeneficiario = response.Beneficiario;
      if(tipo === 'doc'){
        this.ngModal.open(ammodal, this.modalOptionsDocumentos);
      }else if(tipo === 'obs'){
        this.ngModal.open(ammodal, this.modalOptions);
      }
      this.titulo = "Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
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

  close(): void {
    this.ngModal.dismissAll();
    this.dbeneficiario = null;
  }

}
