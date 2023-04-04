import { Component, OnInit } from '@angular/core';
import { Usuario } from '../../../../../entities/usuario';
import { LoginService } from '../../../login/login.service';
import { UsuarioService } from '../../../usuario/usuario.service';
import { SaneamientoService } from '../saneamiento.service';
import { CentroSalud } from '../../../../../entities/centroSalud';
import { GestionSuppvDTO } from '../../../../../entities/suppv/gestionSuppvDTO';
import { AsignacionCentroSaludService } from '../../../services/asignacion-centro-salud/asignacion-centro-salud.service';
import { BeneficiarioSuppvDTO } from '../../../../../entities/suppv/beneficiarioSuppvDTO';

@Component({
  selector: 'app-correcionFormulario',
  templateUrl: './correcionFormulario.component.html'
})
export class CorrecionFormularioComponent implements OnInit {

  tituloPanel: String = "Detalle Activacion Beneficiario";
  dgestions: GestionSuppvDTO[];
  dgestion: String;
  dcentroSaluds: CentroSalud[];
  dcentroSalud: CentroSalud;
  dusuario: Usuario = new Usuario();
  carga: boolean = false;
  mostrar: boolean = false;
  dBeneficiarioSuppvDTOs: BeneficiarioSuppvDTO[];
  dBeneficiarioSuppvDTO: BeneficiarioSuppvDTO;

  /*******Para paginador*******/
  pagina:number=0;  
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pageSize:number;

  constructor(private loginService : LoginService, private usuarioService: UsuarioService, private asignacionCentroSaludService: AsignacionCentroSaludService,
    private saneamientoService: SaneamientoService) { }

  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getGestionSuppv();
    this.getAllCentroSaluds();
  }

  getGestionSuppv() { 
    this.saneamientoService.getGestionesSuppv()
    .subscribe((response) => {
      this.dgestions = response;
    });
  }

  getAllCentroSaluds() {
    this.asignacionCentroSaludService.getCentrosSaludByMedico(this.dusuario.persona.idpersona)
    .subscribe((response) => {
      this.dcentroSaluds = response;
      console.log(this.dcentroSaluds)
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getAllBeneficiariosSuppv();
  };

  getAllBeneficiariosSuppv() {
    this.saneamientoService.getAllBeneficiariosSuppv(this.pagina,this.dcentroSalud.idCentroSalud)
    .subscribe((response) => {
      this.carga = false;
      this.mostrar = true;

      this.dBeneficiarioSuppvDTOs = response.content;
      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

}
