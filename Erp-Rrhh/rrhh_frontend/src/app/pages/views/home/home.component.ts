import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { Router } from '@angular/router';
import { SistemaService } from '../sistema/sistema.service';
import { Sistema } from '../../../entities/sistema';
import { Empleado } from '../../../entities/empleado';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { Infraestructura } from '../../../entities/infraestructura';
import { EmpleadoService } from '../empleado/empleado.service';
import { BirtDayEmpleadoDTO } from '../../../entitiesDto/BirtDayEmpleadoDTO';
import { environment } from '../../../../environments/environment';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {
 
  total:number;
  dsistemas :Sistema[];
  tituloPanel: string = "INICIO";
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;

  infraestructuras: Infraestructura[];
  infraestructura: Infraestructura = new Infraestructura();
  empleados: BirtDayEmpleadoDTO[];

  constructor(
    private loginService: LoginService,
    private router: Router,
    private sistemaService: SistemaService,
    private empleadoService: EmpleadoService,
    private infraestructuraService: InfraestructuraService 
  ) { 
  }

  ngOnInit() {
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
    if(!this.loginService.isAuthenticated()){      
      this.router.navigate(['login']);      
    }

    this.getAllInfraestructuras();
  }

  getAll(){
    this.sistemaService.getAllSistema().subscribe((response) => {
      this.dsistemas = response;
      this.total = response.length; 
    });
  }

  getAllInfraestructuras() {
    this.infraestructuraService.getAllInfraestructura()
    .subscribe((response) => {
      this.infraestructuras = response;
    })
  }

  getBirtDayEmpleado() {
    this.empleadoService.getAllEmpleadosBirtDay(this.infraestructura.idInfraestructura)
    .subscribe((response) => {
      this.empleados = response;
    })
  }
}