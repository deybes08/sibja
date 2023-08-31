import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { Router } from '@angular/router';
import { SistemaService } from '../sistema/sistema.service';
import { Sistema } from '../../../entities/sistema';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {
 
  total:number;
  dsistemas :Sistema[];
  tituloPanel :String = "INICIO";

  constructor(private loginService: LoginService,private router: Router,private sistemaService: SistemaService) { 
  }

  ngOnInit() {
  console.log("ingreso home")
    /*if(!this.loginService.isAuthenticated()){      
      this.router.navigate(['login']);      
    }

    this.getAll();*/
  }

  getAll(){
    this.sistemaService.getAllSistema().subscribe((response) => {
      this.dsistemas = response;
      this.total = response.length; 
    });
  }
}