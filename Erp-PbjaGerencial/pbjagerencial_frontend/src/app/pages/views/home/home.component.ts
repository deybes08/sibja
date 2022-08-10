import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { Router } from '@angular/router';
import { SistemaService } from '../services/sistema/sistema.service'; 
import { Sistema } from '../../../entities/sistema';
import { DomSanitizer, SafeUrl } from '@angular/platform-browser';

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
  url: String = "localhost:4205";

  constructor(private loginService: LoginService,private router: Router,private sistemaService: SistemaService, private sanitizer:DomSanitizer) { 
  }

  ngOnInit() {
    if(!this.loginService.isAuthenticated()){      
      this.router.navigate(['login']);      
    }

    this.getAll(this.loginService._usuario.idusuario);
  }
 
  /*getAll(){
    this.sistemaService.getAllSistema().subscribe((response) => { 
      this.dsistemas = response;
      this.total = response.length; 
    });
  }*/

  getAll(idusuario:number){
    this.sistemaService.getAllSistemaByUsuario(idusuario).subscribe((response) => {
      this.dsistemas = response;
      this.total = response.length; 
    });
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
  
  
}