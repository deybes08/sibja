import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { Router } from '@angular/router';
import { SistemaService } from '../services/sistema/sistema.service';
import { Sistema } from '../../../entities/sistema';
import { DomSanitizer, SafeUrl } from '@angular/platform-browser';
import { CentroSalud } from '../../../entities/centroSalud';
import { CentroSaludService } from '../services/centro-salud/centro-salud.service';
import { PackageToActivate } from '../../../entities/suppv/Dto/PackageToActivate';
import { PaqueteHabilitadoService } from '../services/paquete-habilitado/paquete-habilitado.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})

export class HomeComponent implements OnInit {
 
  total:number;
  dsistemas :Sistema[];
  dsistema :Sistema;
  tituloPanel :String = "INICIO";
  url: String = "localhost:4207";
  establecimientos: CentroSalud[];
  paqueteVigentes: PackageToActivate[];
  paqueteNoVigentes: PackageToActivate[];

  constructor(
    private loginService: LoginService,
    private router: Router,
    private sistemaService: SistemaService, 
    private sanitizer:DomSanitizer,
    private centroSaludService: CentroSaludService,
    private paqueteHabilitadoService: PaqueteHabilitadoService,
    ) { 
  }

  ngOnInit() {
    if(!this.loginService.isAuthenticated()){      
      this.router.navigate(['login']);      
    }

    this.listarEstablecimientos();
    this.listarPaquetesVigentes();
    this.listarPaquetesNoVigentes();

  }

  getLink(url:string):SafeUrl {
    //window.location.href=url
    return this.sanitizer.bypassSecurityTrustUrl(url);
}

  sanitize(url:string){
    console.log("llamando al enlace");
    //return window.location.href = 'http://'+url;
    return this.sanitizer.bypassSecurityTrustUrl(url);
  }

  listarEstablecimientos(){
    this.establecimientos = [];
    this.centroSaludService.getCentrosSaludAsignadosMedico().subscribe((response)=>{
      this.establecimientos = response;
    });
  }

  listarPaquetesVigentes(){
    this.paqueteVigentes = [];
    this.paqueteHabilitadoService.getPaqueteHabilitadoVigentes(0).subscribe((response)=>{
      this.paqueteVigentes = response.paquetesNoVigente;
    });
  }

  listarPaquetesNoVigentes(){
    this.paqueteNoVigentes = [];
       this.paqueteHabilitadoService.getPaqueteHabilitadoVigentes(1).subscribe((response)=>{
      this.paqueteNoVigentes = response.paquetesNoVigente;
    });
  }
}