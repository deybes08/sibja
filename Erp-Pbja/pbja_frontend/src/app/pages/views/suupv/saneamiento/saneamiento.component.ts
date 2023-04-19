import { Component, OnInit } from '@angular/core';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { SaneamientoService } from './saneamiento.service';
import { CentroSalud } from '../../../../entities/centroSalud';
import { GestionSuppvDTO } from './../../../../entities/suppv/gestionSuppvDTO';
import { AsignacionCentroSaludService } from '../../services/asignacion-centro-salud/asignacion-centro-salud.service';
import { BeneficiarioSuppvDTO } from '../../../../entities/suppv/beneficiarioSuppvDTO';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { FormulariosSuppvVerificadosDTO } from '../../../../entities/suppv/formulariosSuppvVerificadoDTO';
import { Router } from '@angular/router';
import { CentroSaludService } from '../../services/centro-salud/centro-salud.service';
import { FormularioSuppvDTO } from '../../../../entities/suppv/formularioSuppvDTO';

@Component({
  selector: 'app-saneamiento',
  templateUrl: './saneamiento.component.html',
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class SaneamientoComponent implements OnInit { 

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
  dFormularioSuppvDTO: FormularioSuppvDTO;

  dFormularioSuppvVerificadoDTOs: FormulariosSuppvVerificadosDTO[]; 
  dFormularioSuppvVerificadoDTO: FormulariosSuppvVerificadosDTO; 

  titulo: String;
  modalOptions:NgbModalOptions;

  /*******Para paginador*******/
  pagina:number=0;  
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pageSize:number;

  constructor(private loginService : LoginService, private usuarioService: UsuarioService, private centroSaludService: CentroSaludService,
    private saneamientoService: SaneamientoService,private ngModal:NgbModal, private router:Router) { 
      this.modalOptions = {
        backdrop: 'static',
        size:'xl',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };
    }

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
    this.centroSaludService.getAllCentrosSaludByMedico(this.dusuario.persona.idpersona)
    .subscribe((response) => {
      this.dcentroSaluds = response;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getAllBeneficiariosSuppv();
  };

  getAllBeneficiariosSuppv() {
    this.saneamientoService.getAllBeneficiariosSuppv(this.pagina,this.dgestion,this.dcentroSalud.codigo)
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

  getFormularios(beneficiarioSuppv,modal) {
    this.dBeneficiarioSuppvDTO = beneficiarioSuppv;
    console.log(this.dBeneficiarioSuppvDTO)
    this.titulo = "Formularios SUPPV";
    this.getAllFormulariosSuppvVerificados();
    this.ngModal.open(modal, this.modalOptions);
  }

  getVerificarFormulario(formulario){
    this.dFormularioSuppvDTO = formulario;
    let beneficiario = {nombreCompleto:this.dBeneficiarioSuppvDTO.nombreCompleto, documentoIdentidad:this.dBeneficiarioSuppvDTO.nombreCompleto, establecimiento: this.dcentroSalud.nombreCentroSalud};

    this.router.navigate(['correcionFormulario'], {
      state:{
        key:this.dBeneficiarioSuppvDTO.idMadre,
        data: this.dFormularioSuppvDTO,
        params: beneficiario
      }      
    });

    this.close();

  }

  getAllFormulariosSuppvVerificados() {
    this.saneamientoService.getAllFormulariosSuppvVerificados(this.dBeneficiarioSuppvDTO.idMadre)
    .subscribe((response) => {
      this.dFormularioSuppvVerificadoDTOs = response;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dBeneficiarioSuppvDTO = null;
  }

}
