import swal from 'sweetalert2';
import { Component, HostListener, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { NavigationStart, Router } from '@angular/router';

import { CorresponsabilidadesBeneficiarioExtDTO } from '../../../entities/corresponsabilidadesBeneficiarioExtDTO';
import { BeneficiarioExtDTO } from '../../../entities/beneficiarioExtDTO';
import { environment } from '../../../../environments/environment';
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
  carga: boolean = false;
  carnet:string;
  fechanacimiento:string;

  dbeneficiarioBJADTOs: BeneficiarioExtDTO[];

  dcorresponsabilidadesBeneficiarioExtDTOs: CorresponsabilidadesBeneficiarioExtDTO[];
  dmensaje: String;
  recurso = environment.recurso;
  pageSettings = pageSettings;

  /*mod screen*/
  mobileMode : boolean;
  desktopMode : boolean;

  constructor(private ngModal:NgbModal, private beneficiarioExtService: BeneficiarioExtService,private router: Router) {
    this.pageSettings.pageEmpty = true;
    if (window.innerWidth <= 767) {
      this.mobileMode = true;
      this.desktopMode = false;
    } else {
      this.mobileMode = false;
      this.desktopMode = true;
    }
  }

  ngOnInit() {
    this.carnet='';
  }

  @HostListener('window:resize', ['$event'])
  onWindowResize(event) {
    if (window.innerWidth <= 767) {
      this.mobileMode = true;
      this.desktopMode = false;
    } else {
      this.mobileMode = false;
      this.desktopMode = true;
    }
  }

  getPersonaBja(carnet,fechanacimiento){
    if(carnet !== '' && fechanacimiento !== ''){
      this.mostrar = false;
      this.carga = true;
      this.beneficiarioExtService.getfindAllBeneficiarioExtBJA(carnet,fechanacimiento).subscribe((response) => {
        this.mostrar = true;
        this.carga = false;
        this.dbeneficiarioBJADTOs = response.BeneficiarioExt;
        this.dcorresponsabilidadesBeneficiarioExtDTOs = response.Corresponsabilidades;
        this.dmensaje = response.mensaje;

        this.carnet = '';
        this.fechanacimiento = '';

      });
    }else{
      swal.fire('Atencion !', 'Debe Ingresar el Carnet y la Fecha de Nacimiento para proceder con la busqueda', 'warning');
    }

  }

    getPersonaCiBja(carnet){
    if(carnet !== ''){
      this.mostrar = false;
      this.carga = true;
      this.beneficiarioExtService.getfindAllBeneficiarioCiExtBJA(carnet).subscribe((response) => {
        this.mostrar = true;
        this.carga = false;
        this.dbeneficiarioBJADTOs = response.BeneficiarioExt;
        this.dcorresponsabilidadesBeneficiarioExtDTOs = response.Corresponsabilidades;
        this.dmensaje = response.mensaje;

        this.carnet = '';
      });
    }else{
      swal.fire('Atencion !', 'Debe Ingresar el Carnet para proceder con la busqueda', 'warning');
    }

  }

}
