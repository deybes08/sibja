import { Component, OnInit,HostListener,Renderer2 } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { environment } from '../../../../../environments/environment';
import { Beneficiario } from '../../../../entities/beneficiario';
import { BeneficiarioBJADTO } from '../../../../entities/beneficiarioBJADTO';
import { CorresponsabilidadesBeneficiarioDTO } from '../../../../entities/corresponsabilidadesBeneficiarioDTO';
import { CorresponsabilidadesBJADTO } from '../../../../entities/corresponsabilidadesBJADTO';
import { PersonaBJA } from '../../../../entities/personaBJA';
import { Seguimiento } from '../../../../entities/seguimiento';
import { BeneficiarioService } from '../../services/beneficiario/beneficiario.service';
import { PersonaBJAService } from '../../services/personaBJA/personaBJA.service';
import { KardexbeneficiarioService } from '../kardexbeneficiario.service';
import { BeneficiarioBJAService } from './beneficiarioBJA.service';

import { Title } from '@angular/platform-browser';
import { NavigationStart, Router } from '@angular/router';
import pageSettings from '../../../../config/page-settings';

@Component({
  selector: 'app-beneficiarioBJA',
  templateUrl: './beneficiarioBJA.component.html'
})
export class PersonaBJAComponent implements OnInit {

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
  carnet:string;
  fechanacimiento:string;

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

  dbeneficiarioBJADTO: BeneficiarioBJADTO;
  dbeneficiarioBJADTOs: BeneficiarioBJADTO[];

  dcorresponsabilidadesBJAMadresDTO: CorresponsabilidadesBJADTO[];
  dcorresponsabilidadesBJAMenoresDTO: CorresponsabilidadesBJADTO[];

  pageSettings;

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private personaBjaService: PersonaBJAService,
    private kardexbeneficiarioService: KardexbeneficiarioService, private beneficiarioBJAService: BeneficiarioBJAService,
    private router: Router) {
        router.events.subscribe((e) => {
			if (e instanceof NavigationStart) {
			  if (window.innerWidth < 768) {
			    this.pageSettings.pageMobileSidebarToggled = false;
			  }
			}
    });
  }

  ngOnInit() {
          // page settings
    this.pageSettings = pageSettings;
  }

  getPersonaBja(carnet,fechanacimiento){
    this.mostrar = false;
    this.carga = true;
    this.beneficiarioBJAService.getfindAllBeneficiarioBJA(carnet,fechanacimiento)
    .subscribe((response) => {
      this.mostrar = true;
      this.carga = false;
      this.dbeneficiarioBJADTOs = response.PersonaBJA;

      this.dcorresponsabilidadesBJAMadresDTO = response.Controles.filter((dat) => dat.tipo !== 'menor');
      this.dcorresponsabilidadesBJAMenoresDTO = response.Controles.filter((dat) => dat.tipo !== 'madre');

      this.mostrarlista = false;
        
       // this.getfindAllCorresponsabilidadBeneficiario(this.dpersonaBJA.id);

    });
  }

  	// window scroll
      pageHasScroll;
      @HostListener('window:scroll', ['$event'])
      onWindowScroll($event) {
        var doc = document.documentElement;
        var top = (window.pageYOffset || doc.scrollTop)  - (doc.clientTop || 0);
        if (top > 0) {
          this.pageHasScroll = true;
        } else {
          this.pageHasScroll = false;
        }
      }
    
      // set page minified
      onToggleSidebarMinified(val: boolean):void {
          if (this.pageSettings.pageSidebarMinified) {
              this.pageSettings.pageSidebarMinified = false;
          } else {
              this.pageSettings.pageSidebarMinified = true;
          }
        }
    
      // set page right collapse
      onToggleSidebarRight(val: boolean):void {
          if (this.pageSettings.pageSidebarRightCollapsed) {
              this.pageSettings.pageSidebarRightCollapsed = false;
          } else {
              this.pageSettings.pageSidebarRightCollapsed = true;
          }
        }
    
      // hide mobile sidebar
      onHideMobileSidebar(val: boolean):void {
        if (this.pageSettings.pageMobileSidebarToggled) {
          if (this.pageSettings.pageMobileSidebarFirstClicked) {
            this.pageSettings.pageMobileSidebarFirstClicked = false;
          } else {
                this.pageSettings.pageMobileSidebarToggled = false;
          }
        }
        }
    
      // toggle mobile sidebar
      onToggleMobileSidebar(val: boolean):void {
        if (this.pageSettings.pageMobileSidebarToggled) {
              this.pageSettings.pageMobileSidebarToggled = false;
        } else {
              this.pageSettings.pageMobileSidebarToggled = true;
              this.pageSettings.pageMobileSidebarFirstClicked = true;
        }
        }
    
    
      // hide right mobile sidebar
      onHideMobileRightSidebar(val: boolean):void {
        if (this.pageSettings.pageMobileRightSidebarToggled) {
          if (this.pageSettings.pageMobileRightSidebarFirstClicked) {
            this.pageSettings.pageMobileRightSidebarFirstClicked = false;
          } else {
                this.pageSettings.pageMobileRightSidebarToggled = false;
          }
        }
        }
    
      // toggle right mobile sidebar
      onToggleMobileRightSidebar(val: boolean):void {
        if (this.pageSettings.pageMobileRightSidebarToggled) {
              this.pageSettings.pageMobileRightSidebarToggled = false;
        } else {
              this.pageSettings.pageMobileRightSidebarToggled = true;
              this.pageSettings.pageMobileRightSidebarFirstClicked = true;
        }
        }



}
