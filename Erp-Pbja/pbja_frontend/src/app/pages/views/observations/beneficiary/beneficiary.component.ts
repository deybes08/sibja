import { Component, OnInit} from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { environment } from '../../../../../environments/environment';
import { Beneficiario } from '../../../../entities/observations/beneficiario';
import { PersonaBJA } from '../../../../entities/observations/personaBJA';
import { Seguimiento } from '../../../../entities/observations/seguimiento';
import { PersonaBJAService } from './../../services/personaBJA/personaBJA.service';
import { BeneficiarioService } from './../../services/beneficiario/beneficiario.service';
import { BeneficiaryService } from './beneficiary.service';


@Component({
  selector: 'app-beneficiary',
  templateUrl: './beneficiary.component.html'
})
export class BeneficiaryComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dpersonasBJA: PersonaBJA[];
  dpersonaBJA: PersonaBJA = new PersonaBJA();
  dseguimiento: Seguimiento;
  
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
  host=`${environment.host_bancarizacion}/api/beneficiario/mostrararchivo/`;
  imagen1 : boolean;
  imagen2 : boolean;

  /*******Para paginador*******/
  pagina:number=0;  
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pageSize:number;

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private personaBjaService: PersonaBJAService, private beneficiaryService: BeneficiaryService) {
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
       // this.getfindAllCorresponsabilidadBeneficiario(this.dpersonaBJA.id); modificar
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
    //this.getfindAllCorresponsabilidadBeneficiario(this.dpersonaBJA.id); modificar
  }

 /* getfindAllCorresponsabilidadBeneficiario(idbeneficiario){ //modificar
    this.cargacorres = true;
    this.kardexbeneficiarioService.getfindAllCorresponsabilidadBeneficiario(idbeneficiario)
    .subscribe((response) => {
      this.cargacorres = false;
      // this.dcorresponsabilidadesMadresDTO = response.Corresponsabilidad.filter((dat) => dat.tipo !== 'menor');
      // this.dcorresponsabilidadesMenoresDTO = response.Corresponsabilidad.filter((dat) => dat.tipo !== 'madre');
    });
  }*/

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
