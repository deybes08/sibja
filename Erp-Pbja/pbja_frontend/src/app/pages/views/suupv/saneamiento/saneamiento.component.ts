import { Component, OnInit, ViewChild } from '@angular/core';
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
import { Embarazo } from '../../../../entities/bja/embarazo';
import { Subsidio } from '../../../../entities/suppv/subsidio';
import { Titular } from '../../../../entities/bja/titular';
import { Municipio } from '../../../../entities/municipio';
import { Provincia } from '../../../../entities/provincia';
import { Departamento } from '../../../../entities/departamento';
import { EmbarazoService } from '../../services/embarazo/embarazo.service';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import { SubsidioService } from '../../services/subsidio/subsidio.service';
import { BuscarBeneficiario } from '../../../../entities/suppv/Parametros/buscarBeneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { DetalleFormularioSuppvVerificadoDTO } from '../../../../entities/suppv/detalleFormularioSuppvVerificadoDTO';
import { fecha } from '../../../../config/constantes';
import { dfechaActual } from '../../../../config/constantes';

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
  dDetalleFormularioSuppvVerificadoDTO: DetalleFormularioSuppvVerificadoDTO;

  titulo: String;
  modalOptions:NgbModalOptions;

  /*******Para paginador*******/
  pagina:number=0;  
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pageSize:number;

  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
  dcodEstablecimiento: String;
  idPersona: number;
  embarazo:Embarazo=new Embarazo();
  subsidio: Subsidio = new Subsidio();
  titular: Titular = new Titular();
  municipio : Municipio = new Municipio();
  provincia : Provincia = new Provincia();
  departamento : Departamento = new Departamento();
  paqueteHabilitado: any=[];
  subsidios:any=[];

  constructor(private loginService : LoginService, private usuarioService: UsuarioService, private centroSaludService: CentroSaludService,
    private saneamientoService: SaneamientoService,private ngModal:NgbModal, private router:Router,
    private embarazoService: EmbarazoService, private paqueteHabilitadoService: PaqueteHabilitadoService,
    private subsidioService: SubsidioService, private beneficiarioService: BeneficiarioService) { 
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

    const params = history.state;

    if(params.key != undefined){

      this.dcodEstablecimiento = params.codEstablecimiento;
      this.dgestion = params.gestion;

      this.pagina = 0;

      console.log('gestion', this.dgestion)
      console.log('codEstablecimiento', this.dcodEstablecimiento)
    }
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
      
      if(this.dcodEstablecimiento != null){
        this.dcentroSalud = this.dcentroSaluds.find(data => data.codigo.toString() === this.dcodEstablecimiento.toString());
        this.getAllBeneficiariosSuppv();
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getAllBeneficiariosSuppv();
  };

  getAllBeneficiariosSuppv() {
    console.log('ingreso a busqueda')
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

    this.getBeneficiario();
    this.ngModal.open(modal, this.modalOptions);
  }

  getVerificarFormulario(formulario){
    this.dFormularioSuppvDTO = formulario;
    this.dBeneficiarioSuppvDTO.establecimiento = this.dcentroSalud.nombreCentroSalud;
    this.dBeneficiarioSuppvDTO.idestablecimiento = this.dcentroSalud.idCentroSalud;

    this.router.navigate(['correcionFormulario'], {
      state:{
        key:this.dBeneficiarioSuppvDTO.idMadre,
        formulario: this.dFormularioSuppvDTO,
        beneficiario: this.dBeneficiarioSuppvDTO,
        gestion: this.dgestion
      }      
    });

    this.close();
  }

  getBeneficiario(){
    this.buscarBeneficiario.nroDocumento = this.dBeneficiarioSuppvDTO.documentoIdentidad;
    this.buscarBeneficiario.complemento = undefined;
    this.buscarBeneficiario.fechaNacimiento = this.dBeneficiarioSuppvDTO.fechaNacimiento;

    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {

      this.beneficiarioService.getGestanteV3(this.buscarBeneficiario)
      .subscribe((response) => { 
        if(response.origen == 'Postgres') {
          this.idPersona= response.beneficiario[0].idpersona; 
          this.listarSubsidiosAsignados();
        }   
      });
    }
    else {
      console.log('La Beneficiaria no cuenta con Formularios Migrados o registrados');
    }    
  }


  listarSubsidiosAsignados() {
    this.dFormularioSuppvVerificadoDTOs = []; 

    this.subsidioService.subsidiosAsignados(this.idPersona).subscribe((response) => {
      this.subsidios= response;
      response.forEach(data => {
        const subsidio = data as any;
        this.dFormularioSuppvVerificadoDTO = new FormulariosSuppvVerificadosDTO();
              
        this.dFormularioSuppvVerificadoDTO.idSubsidio = subsidio.idSubsidio
        this.obtenerEmbarazo(this.dFormularioSuppvVerificadoDTO);
      });
      
    });
  } 

  obtenerEmbarazo(formulario){
    this.dFormularioSuppvVerificadoDTO = formulario;

    this.embarazoService.getEmbarazoDetalleIdSubsidio(this.dFormularioSuppvVerificadoDTO.idSubsidio).subscribe((response) => {
      this.embarazo = response.embarazo;
      this.subsidio = response.subsidio;
      this.titular = response.titular;
      this.municipio = response.municipio;
      this.provincia = response.provincia;
      this.departamento = response.departamento;

      this.dFormularioSuppvVerificadoDTO.nroFormulario = response.subsidio.numeroFormularioSuppv;
      this.dFormularioSuppvVerificadoDTO.nroEmbarazo = response.embarazo.numeroEmbarazo;
      this.dFormularioSuppvVerificadoDTO.fum = response.embarazo.fechaUltimaMenstruacion;
      this.dFormularioSuppvVerificadoDTO.departamento = response.departamento;
      this.dFormularioSuppvVerificadoDTO.municipio = response.municipio;
      this.dFormularioSuppvVerificadoDTO.provincia = response.provincia;
      this.obtenerPaquete(this.dFormularioSuppvVerificadoDTO);
    });    
  }

  obtenerPaquete(formulario){
    this.dFormularioSuppvVerificadoDTO = formulario;

    this.paqueteHabilitadoService.getPaqueteHablitado(this.dFormularioSuppvVerificadoDTO.idSubsidio).subscribe((response) => {      
      response.paquetesHabilitado.forEach(item => {
        this.dDetalleFormularioSuppvVerificadoDTO = new DetalleFormularioSuppvVerificadoDTO();

            this.dDetalleFormularioSuppvVerificadoDTO.nroPaquete = item.numeroPaquete;
            this.dDetalleFormularioSuppvVerificadoDTO.tipoCalculo = 'MENSUAL';
            this.dDetalleFormularioSuppvVerificadoDTO.estado = item.estado;

          if(item.controlSubsidio !== null){
            this.dDetalleFormularioSuppvVerificadoDTO.fechaControl = item.controlSubsidio.fechaControl;
            this.dDetalleFormularioSuppvVerificadoDTO.establecimiento = item.asignacionCentroSalud.centroSalud.nombreCentroSalud;
            this.dDetalleFormularioSuppvVerificadoDTO.medico = item.asignacionCentroSalud.documentoAsignacion.medico.nombres + ' '+ item.asignacionCentroSalud.documentoAsignacion.medico.primerApellido  + ' '+ item.asignacionCentroSalud.documentoAsignacion.medico.segundoApellido;    
            this.dDetalleFormularioSuppvVerificadoDTO.tipoArea = item.tipoArea.descripcion;
          }else{
            this.dDetalleFormularioSuppvVerificadoDTO.fechaControl = dfechaActual;
            this.dDetalleFormularioSuppvVerificadoDTO.establecimiento = 0;
            this.dDetalleFormularioSuppvVerificadoDTO.medico = this.dusuario.persona.nombres;
            this.dDetalleFormularioSuppvVerificadoDTO.tipoArea = 'N/A';
          }
            this.dFormularioSuppvVerificadoDTO.detalleFormulario.push(this.dDetalleFormularioSuppvVerificadoDTO); 
            this.dFormularioSuppvVerificadoDTO.detalleFormulario.sort((a, b) => {
              if (a.nroPaquete > b.nroPaquete) {
                return 1;
              }
              if (a.nroPaquete < b.nroPaquete) {
                return -1;
              }
              return 0;
            });    
      });

      this.dFormularioSuppvVerificadoDTOs.push(this.dFormularioSuppvVerificadoDTO);      
      console.log('this.dFormularioSuppvVerificadoDTOs', this.dFormularioSuppvVerificadoDTOs);
    });    
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dBeneficiarioSuppvDTO = null;
  }

}
