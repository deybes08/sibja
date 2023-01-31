import { Component, HostListener, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { NavigationStart, Router } from '@angular/router';

import { CorresponsabilidadesBeneficiarioExtDTO } from './../../../entities/corresponsabilidadesBeneficiarioExtDTO';
import { BeneficiarioExtDTO } from './../../../entities/beneficiarioExtDTO';
import { environment } from './../../../../environments/environment';
import { BeneficiarioExtService } from './beneficiarioExt.service';
import pageSettings from '../../../config/page-settings';

@Component({
  selector: 'app-beneficiarioExt',
  templateUrl: './beneficiarioExt.component.html'
})
export class BeneficiarioExtComponent implements OnInit {


  modalOptions:NgbModalOptions;
  modalOptionsDocumentos:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrar: Boolean = false;
  mostrarlista: Boolean = false;
  carga: boolean = false;
  carnet:string;
  fechanacimiento:string;

  dbeneficiarioBJADTOs: BeneficiarioExtDTO[];

  dcorresponsabilidadesMadresDTO: CorresponsabilidadesBeneficiarioExtDTO[];
  dcorresponsabilidadesMenoresDTO: CorresponsabilidadesBeneficiarioExtDTO[];

  recurso = environment.recurso;
  pageSettings = pageSettings;

  constructor(private ngModal:NgbModal, private beneficiarioExtService: BeneficiarioExtService,private router: Router) {
    this.pageSettings.pageEmpty = true;
  }

  ngOnInit() {

  }

  getPersonaBja(carnet,fechanacimiento){
    this.mostrar = false;
    this.carga = true;
    this.beneficiarioExtService.getfindAllBeneficiarioExtBJA(carnet,fechanacimiento)
    .subscribe((response) => {
      this.mostrar = true;
      this.carga = false;
      this.dbeneficiarioBJADTOs = response.BeneficiarioExt;

      this.dcorresponsabilidadesMadresDTO = response.Corresponsabilidades.filter((dat) => dat.tipo !== 'menor');
      this.dcorresponsabilidadesMenoresDTO = response.Corresponsabilidades.filter((dat) => dat.tipo !== 'madre');

      this.mostrarlista = false;
        
       // this.getfindAllCorresponsabilidadBeneficiario(this.dpersonaBJA.id);

    });
  }

}
