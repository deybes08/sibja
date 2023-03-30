import { Component, OnInit } from '@angular/core';
import { Usuario } from '../../../../entities/usuario';
import { GestionSuppvDTO } from '../../../../entities/suppv/gestionSuppvDTO';
import { LoginService } from '../../login/login.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { SaneamientoService } from './saneamiento.service';
import { CentroSalud } from '../../../../entities/centroSalud';

@Component({
  selector: 'app-saneamiento',
  templateUrl: './saneamiento.component.html',
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class SaneamientoComponent implements OnInit {

  tituloPanel :String = "Detalle Activacion Beneficiario";
  dgestions: GestionSuppvDTO[];
  dgestion: string;
  dcentroSaluds: CentroSalud[];
  dcentroSalud: CentroSalud;
  dusuario: Usuario = new Usuario();
  carga: boolean = false;

  constructor(private loginService : LoginService, private usuarioService: UsuarioService, private centroSaludService: CentroSaludService,
    private saneamientoService: SaneamientoService) { }

  ngOnInit() {
    this.getGestionActivacion();
    this.getAllCentroSaluds();
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
  }

  getGestionActivacion() { 
    this.activacionService.getGestionActivacion()
    .subscribe((response) => {
      this.dgestions = response;
    });
  }

  getAllCentroSaluds() {
    this.dparametrosReporte.centroSalud = "undefined";
    if(redSalud === undefined || redSalud === "undefined"){
      this.dcentroSaluds = [];
    }else{
      this.centroSaludService.getAllCentroSaludsRedSalud(redSalud.id)
      .subscribe((response) => {
        this.dcentroSaluds = response;
      });
    }
  }

}
