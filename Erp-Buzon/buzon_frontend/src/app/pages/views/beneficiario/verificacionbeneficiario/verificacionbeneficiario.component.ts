import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from "sweetalert2";
import { environment } from '../../../../../environments/environment';
import { Beneficiario } from '../../../../entities/beneficiario';
import { Departamento } from '../../../../entities/departamento';
import { Seguimiento } from '../../../../entities/seguimiento';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { BeneficiarioService } from '../beneficiario.service';

@Component({
  selector: 'app-verificacionbeneficiario',
  templateUrl: './verificacionbeneficiario.component.html'
})
export class VerificacionbeneficiarioComponent implements OnInit {

  dbeneficiario: Beneficiario;
  dbeneficiarios: Beneficiario[];
  dseguimiento: Seguimiento;
  dseguimientos: Seguimiento[];
  total: number;
  modalOptions:NgbModalOptions;
  modalOptionsObservacion:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "VERIFICACION DE BENEFICIARIOS";
  usuarioWara;
  dtipoCuentas = [];
  dabonoCuentas = [];
  ddepartamentos = [];
  departamento: string;
  
  /*******Para paginador*******/
 itemsPage:number;
 currenPage:number;
 totalElements:number;
 totalPages:number;
 pagina:number=0;  

 buscar:string;
 estado:boolean;
 pageSize:number;
  /****************************/  

  /*******Para LOGO*******/
  extractobancario: File;
  cartadesolicitud: File;
  host=`${environment.host}/api/beneficiario/mostrararchivo/`;
  progreso: number = 0;
  progreso1: number = 0;
  /****************************/ 

  host_wara=`${environment.host_wara}`;

  /*******iamgen******/
  imagen1 : boolean;
  imagen2 : boolean;

  /*Usuario*/
  dusuario: Usuario = new Usuario();
  ddepartamentoUsuario: Departamento = new Departamento();

  constructor(private beneficiarioService: BeneficiarioService, private ngModal:NgbModal, private loginService: LoginService,
    private usuarioService: UsuarioService) { 

    this.modalOptions = {
      backdrop: 'static',
      size:'xl',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
    this.modalOptionsObservacion = {
      backdrop: 'static',
      size:'lg',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.estado = false;
    this.buscar = '*'
    this.dabonoCuentas = [{id:false,desc:'PENDIENTE'},{id:true,desc:'VERIFICADO'}];
    //this.ddepartamentos = [{id:'*',desc:'TODOS'},{id:'CHUQUISACA',desc:'CHUQUISACA'},{id:'LA PAZ',desc:'LA PAZ'},{id:'COCHABAMBA',desc:'COCHABAMBA'},
   // {id:'ORURO',desc:'ORURO'},{id:'POTOSI',desc:'POTOSI'},{id:'TARIJA',desc:'TARIJA'},{id:'SANTA CRUZ',desc:'SANTA CRUZ'},{id:'BENI',desc:'BENI'},{id:'PANDO',desc:'PANDO'}];

    /*
    this.usuarioWara = JSON.parse(this.loginService.leerCookie('usuarioWara')); 
    if(this.usuarioWara == null){
      swal
      .fire({
        title: "Usuario Wara no Existe?",
        text: "¡El usuario que esta Utilizando no proviene del Sistema Wara \n"+
           "para continuar Tiene que estar logueado con un Usuario del Sistema Wara!\n"+
           "por lo cual sera redireccionado al Usuario WARA",
        icon: "warning",
        showCancelButton: false,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Cerrar Session!",
        allowOutsideClick: false,
        allowEscapeKey: false,
        allowEnterKey :false
      })
      .then((result) => {
        if (result.value) {
          window.location.href= this.host_wara,true;
        }
      });
    }*/

    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;

    this.getDepartamentosUsuario(this.dusuario);
  }

  getDepartamentosUsuario(dusuario) {
    this.usuarioService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
      this.ddepartamentoUsuario = response.departamento;
    });
  }

  verificarDepto(depto){
    if(depto === undefined || depto === "undefined"){
      this.departamento = '*';
    }else
    {
      this.departamento = depto;
    }
  }

  getBeneficiarioPaginado(buscar:string,estado:boolean,departamento:string) {
    this.verificarDepto(departamento);

    this.beneficiarioService.getBeneficiarioPaginado(this.pagina,buscar.toUpperCase(),estado,this.departamento,this.dusuario.idusuario.toString())
    .subscribe((response) => {
      this.dbeneficiarios = response.content;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;

      if(this.departamento === "*"){
        this.departamento = undefined;
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBeneficiarioPaginado(this.buscar,this.estado,this.departamento);
  };

 /* delete(beneficiario) {
    swal
      .fire({
        title: "Estás seguro?",
        text: "¡No podrás revertir esto!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Si, elimínalo!",
      })
      .then((result) => {
        if (result.value) {
          this.beneficiarioService
            .deleteBeneficiario(beneficiario.idbeneficiario)
            .subscribe((response) => {
              this.dbeneficiarios = this.dbeneficiarios.filter((dat) => dat !== beneficiario);
              swal.fire("Eliminado!", `${response.mensaje}`, "success");
            });
        }
      });
  }*/

  mBeneficiario(beneficiario, am) {
    this.dbeneficiario = beneficiario;
    this.dseguimiento = new Seguimiento();
    this.nuevo = false;
    this.ngModal.open(am, this.modalOptions);
    this.dtipoCuentas = [{id:'2',desc:'Banca Bono Juana Azurduy'},{id:'1',desc:'Caja Ahorro'}];

    this.titulo = "Verificacion de Registro Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);

    this.imagen1 = false;
    this.imagen2 = false;
  }

  normal(){
    this.imagen1 = false;
    this.imagen2 = false;
  }

  ampliar(imagen){
    if(imagen == 'img1'){
      this.imagen2 = true;
    }else{
      this.imagen1 = true;
    }
  }

  update(form): void {
    if (form.form.valid) {
      if(this.dbeneficiario.cuentaBanco === this.dbeneficiario.cuentaBancoInformatico && this.dbeneficiario.cuentaBancoInformatico === this.dbeneficiario.cuentaBancoEstadistico){
        this.confirmarUpdate();
      }else{
        swal.fire(
          "Atencion!",
          `La Cuenta de Banco Registrada por el <b> Informatico Nro:  ${this.dbeneficiario.cuentaBancoInformatico} </b> no Coincide con la <b> Cuenta de Banco Ingresada: 
          ${this.dbeneficiario.cuentaBancoEstadistico} </b>  Por Favor Ingrese de nuevo el Nro de Cuenta`,
          "error"
        );
      }

    }
      else {
        swal.fire('Atencion!', 'Algunos campos del formulario no estan correctamente llenados', 'error');
      }
  }

  confirmarUpdate():void{
    swal.fire({
      title: "Estás seguro?",
      html: `Si confirma se Procedera a Registrar a la Beneficiaria:`+ `<b> ${this.dbeneficiario.nombreCompleto} </b> ` +`como candidado de Abono a Cuenta con el Nro de Cuenta: <b> ${this.dbeneficiario.cuentaBancoEstadistico} </b>`,
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, estoy seguro!",
    })
    .then((result) => {
      if (result.value) {  

        this.dbeneficiario.usuarioEstadistico = this.dusuario.usuario //this.usuarioWara.usuario;
        this.dbeneficiario.verificado = true;       

        this.dseguimiento = new Seguimiento();
        this.dseguimiento.usuario = this.dusuario.usuario //this.usuarioWara.usuario;
        this.dseguimiento.observacion = 'Datos Beneficiario Verificado';
        this.dseguimiento.fechaRegistro = new Date();
        this.dbeneficiario.seguimientos.push(this.dseguimiento);
  
        this.beneficiarioService.updateBeneficiario(this.dbeneficiario).subscribe((response) => {
          this.getBeneficiarioPaginado(this.buscar,this.estado,this.departamento);
          
          this.ngModal.dismissAll();
          swal.fire(
            "Actualizacion Beneficiario",
            `<b>${(response.Beneficiario.primerNombre +' '+ response.Beneficiario.segundoNombre +' '+ response.Beneficiario.tercerNombre +' '+response.Beneficiario.primerApellido +' '+ 
            response.Beneficiario.segundoApellido+' '+ response.Beneficiario.tercerApellido)}</b> : ${response.mensaje}`,
            "success"
          );
        });
      }
    });
  }

  amDocumentos(beneficiario, amdocumentos) {    
    this.dbeneficiario = beneficiario;
    this.ngModal.open(amdocumentos, this.modalOptions);        
    this.titulo = "Subir Documento Beneficiario - " + (this.dbeneficiario.primerNombre +' '+ this.dbeneficiario.segundoNombre +' '+ this.dbeneficiario.tercerNombre +' '+this.dbeneficiario.primerApellido +' '+ this.dbeneficiario.segundoApellido+' '+ this.dbeneficiario.tercerApellido);
  }  

  createObservacion(form): void {
    if (form.form.valid) {

      this.dbeneficiario.usuarioEstadistico = this.dusuario.usuario //this.usuarioWara.usuario;
      this.dbeneficiario.observado = true;

      this.dseguimiento.usuario = this.dbeneficiario.usuarioEstadistico;
      this.dseguimiento.fechaRegistro = new Date();
      this.dbeneficiario.seguimientos.push(this.dseguimiento);

      this.beneficiarioService.updateBeneficiario(this.dbeneficiario).subscribe((response) => {
        this.getBeneficiarioPaginado(this.buscar,this.estado,this.departamento);
        
        this.ngModal.dismissAll();
        swal.fire(
          "Observacion Registrada con Exito",
          `<b>${(response.Beneficiario.primerNombre +' '+ response.Beneficiario.segundoNombre +' '+ response.Beneficiario.tercerNombre +' '+response.Beneficiario.primerApellido +' '+ 
          response.Beneficiario.segundoApellido+' '+ response.Beneficiario.tercerApellido)}</b> : ${response.mensaje}`,
          "success"
        );
      });
    }
      else {
        swal.fire('Atencion!', 'Algunos campos del formulario no estan correctamente llenados', 'error');
      }
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dbeneficiario = new Beneficiario();
  }
}
