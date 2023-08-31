import { Component, OnInit, ViewChild } from '@angular/core';
import { Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { dfechaActual } from '../../../../config/constantes';
import { Embarazo } from '../../../../entities/bja/embarazo';
import { Titular } from '../../../../entities/bja/titular';
import { CentroSalud } from '../../../../entities/centroSalud';
import { Departamento } from '../../../../entities/departamento';
import { Municipio } from '../../../../entities/municipio';
import { Provincia } from '../../../../entities/provincia';
import { BuscarBeneficiario } from '../../../../entities/suppv/Parametros/buscarBeneficiario';
import { BeneficiarioSuppvDTO } from '../../../../entities/suppv/beneficiarioSuppvDTO';
import { DetalleFormularioSuppvVerificadoDTO } from '../../../../entities/suppv/detalleFormularioSuppvVerificadoDTO';
import { FormularioSuppvDTO } from '../../../../entities/suppv/formularioSuppvDTO';
import { FormulariosSuppvVerificadosDTO } from '../../../../entities/suppv/formulariosSuppvVerificadoDTO';
import { Subsidio } from '../../../../entities/suppv/subsidio';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { CentroSaludService } from '../../services/centro-salud/centro-salud.service';
import { EmbarazoService } from '../../services/embarazo/embarazo.service';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import { SubsidioService } from '../../services/subsidio/subsidio.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { GestionSuppvDTO } from '../../../../entities/suppv/gestionSuppvDTO';
import { ValidacionService } from '../validacion/validacion.service'; 
import { ActivacionSubsidioService } from '../activacion-subsidio/activacion-subsidio.service';
import { ActivacionSubsidio } from '../../../../entities/suppv/ActivacionSubsidio';

@Component({
  selector: 'app-activacion-validacion',
  templateUrl: './activacion-validacion.component.html',
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class ActivacionValidacionComponent implements OnInit {

  tituloPanel: String = "Activacion SUPPV - Validacion => ";
  dactivacionSubsidio: ActivacionSubsidio = new ActivacionSubsidio();
  ddepartamentos = [];
  ddepartamento: string;
  ddepartamentoUsuario;
  dcentroSaluds: CentroSalud[];
  dcentroSalud: CentroSalud = new CentroSalud();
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
  buscar:string;
  dvalidado: string;
  dvalidados = [];

  @ViewChild('formulariosSuppv', { static: false }) modformulariosSuppv;

  constructor(private loginService : LoginService, private usuarioService: UsuarioService, private centroSaludService: CentroSaludService,
    private validacionService: ValidacionService,private ngModal:NgbModal, private router:Router,
    private embarazoService: EmbarazoService, private paqueteHabilitadoService: PaqueteHabilitadoService,
    private subsidioService: SubsidioService, private beneficiarioService: BeneficiarioService, private activacionSubsidioService: ActivacionSubsidioService) { 
      this.modalOptions = {
        backdrop: 'static',
        size:'xl',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };
    }

  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getActivacionEnProceso();

    const params = history.state;
    if(params.key != undefined){
      this.dcodEstablecimiento = params.codEstablecimiento;
      this.pagina = 0;
      this.dBeneficiarioSuppvDTO = params.dBeneficiarioSuppvDTO;
    }

  }

  getActivacionEnProceso() { 
    this.activacionSubsidioService.getActivacionEnProceso()
    .subscribe((response) => {
      this.dactivacionSubsidio = null;

      if(response.idActivacionSubsidio != null){
        this.dactivacionSubsidio = response;
        this.buscar = '*'
        this.getAllCentroSaluds();    
        this.dvalidados = [{id:1, desc:'NO'},{id:2, desc:'SI'}];
        this.getDepartamentosUsuario(this.dusuario);
      }
    });
  }

  getDepartamentosUsuario(dusuario) {
    this.usuarioService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
      this.ddepartamentoUsuario = response.departamento;

      let iddepto = '0';

      if(this.ddepartamentos.length == 1 || (this.ddepartamentos.length > 1 && this.ddepartamentos.length < 9)){
        iddepto = this.ddepartamentoUsuario.codigo;

        this.ddepartamento = iddepto;
      }
    });
  }

  getAllCentroSaluds() {
    this.centroSaludService.getAllCentrosSaludByMedico(this.dusuario.persona.idpersona)
    .subscribe((response) => {
      this.dcentroSaluds = response;
      
      if(this.dcodEstablecimiento != null){
        this.dcentroSalud = this.dcentroSaluds.find(data => data.codigo.toString() === this.dcodEstablecimiento.toString());
        this.getAllBeneficiariosSuppv();
        this.getFormularios(this.dBeneficiarioSuppvDTO,this.modformulariosSuppv);
      }
    });
  }

  getAllHealthCentreDepartment(department) {
    if(department === undefined || department === "undefined"){
      department = '0';
    }
    this.centroSaludService.getAllHealthCenterAssignedDepartment(department)
    .subscribe((response) => {
      this.dcentroSaluds = response;
      
      if(this.dcodEstablecimiento != null){
        this.dcentroSalud = this.dcentroSaluds.find(data => data.codigo.toString() === this.dcodEstablecimiento.toString());
        this.getAllBeneficiariosSuppv();
        this.getFormularios(this.dBeneficiarioSuppvDTO,this.modformulariosSuppv);
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getAllBeneficiariosSuppv();
    this.carga=true;
    this.mostrar = false;
  };

  getAllBeneficiariosSuppv() {
    (this.dvalidado==undefined || this.dvalidado=='undefined')?this.dvalidado='NO':this.dvalidado=this.dvalidado;
    
    this.validacionService.getAllBeneficiarySuppvActivation(this.pagina,this.dactivacionSubsidio.fechaInicial,this.dactivacionSubsidio.fechaFinal,this.dcentroSalud.codigo,this.buscar, this.dvalidado)
    .subscribe((response) => {
      this.carga = false;
      this.mostrar = true;

      this.dBeneficiarioSuppvDTOs = response.beneficiarioSuppv.content;
      this.itemsPage = response.beneficiarioSuppv.pageable.pageSize;
      this.currenPage = response.beneficiarioSuppv.pageable.pageNumber+1;
      this.totalElements = response.beneficiarioSuppv.totalElements;
      this.totalPages = response.beneficiarioSuppv.totalPages;
    });
  }

  getFormularios(beneficiarioSuppv,modal) {
    this.dBeneficiarioSuppvDTO = beneficiarioSuppv;
    this.titulo = "Formularios SUPPV";

    this.validacionService.getAllFormSuppvActivation(this.dactivacionSubsidio.fechaInicial,this.dactivacionSubsidio.fechaFinal,this.dBeneficiarioSuppvDTO.idMadre)
    .subscribe((response) => {
      this.dBeneficiarioSuppvDTO.formularios = response.formulariosSuppv; 
  
      this.getBeneficiario();
      this.ngModal.open(modal, this.modalOptions);
    });
  }

  getVerificarFormulario(formulario){
    this.dFormularioSuppvDTO = formulario;
    this.dBeneficiarioSuppvDTO.establecimiento = this.dcentroSalud.nombreCentroSalud;
    this.dBeneficiarioSuppvDTO.idestablecimiento = this.dcentroSalud.idCentroSalud;

    this.router.navigate(['validacionFormulario'], {
      state:{
        key:this.dBeneficiarioSuppvDTO.idMadre,
        formulario: this.dFormularioSuppvDTO,
        beneficiario: this.dBeneficiarioSuppvDTO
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
    //subsisdios activos
    this.subsidioService.verificarSubsidio(this.idPersona).subscribe((response) => {
      this.subsidios= response;
      response.forEach(data => {
        const subsidio = data as any;
        this.dFormularioSuppvVerificadoDTO = new FormulariosSuppvVerificadosDTO();
              
        this.dFormularioSuppvVerificadoDTO.idSubsidio = subsidio.idSubsidio
        this.obtenerEmbarazo(this.dFormularioSuppvVerificadoDTO);
      });      
    });
    // subsidios concluidos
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
    });    
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dBeneficiarioSuppvDTO = null;
    this.dFormularioSuppvVerificadoDTOs = []; 
  }

}
