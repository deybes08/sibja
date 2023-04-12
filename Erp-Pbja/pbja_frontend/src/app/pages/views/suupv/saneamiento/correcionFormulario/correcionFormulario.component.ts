import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { TipoArea } from '../../../../../entities/suppv/tipoArea';
import { Departamento } from '../../../../../entities/departamento';
import { Municipio } from '../../../../../entities/municipio';
import { FormulariosSuppvDTO } from '../../../../../entities/suppv/formulariosSuppvDTO';
import { Usuario } from '../../../../../entities/usuario';
import { LoginService } from '../../../login/login.service';
import { DepartamentoService } from '../../../services/departamento/departamento.service';
import { MunicipioService } from '../../../services/municipio/municipio.service';
import { TipoAreaService } from '../../tipo-area/tipo-area.service';
import { SaneamientoService } from '../saneamiento.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-correcionFormulario',
  templateUrl: './correcionFormulario.component.html'
})
export class CorrecionFormularioComponent implements OnInit {

  tituloPanel: String = "Correccion de Formulario";
  dusuario: Usuario = new Usuario();
  dFormularioSuppvDTO: FormulariosSuppvDTO;
  dbeneficiario: Object
  dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbrazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  mostrar: Boolean = false; 
  ddepartamentos: Departamento[];
  ddepartamento: Departamento;
  dmunicipios: Municipio[];
  dmunicipio: Municipio;
  dtipoAreas: TipoArea[];
  dtipoArea: TipoArea;

  constructor(private loginService : LoginService, private departamentoService: DepartamentoService,
    private saneamientoService: SaneamientoService, private router: Router, private municipioService: MunicipioService,
    private tipoAreaService: TipoAreaService) { }

  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;

    const params = history.state;
    if(params.key == undefined){
      this.router.navigate(['saneamiento'])
    }
    this.dFormularioSuppvDTO = params.data;
    this.dbeneficiario = params.params;

   // this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbrazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  }

  volver(){
    this.router.navigate(['saneamiento']);
  }

  nuevoFormulario(){
    this.mostrar = true;
    this.getDepartamentosUsuario(this.dusuario);
    this.getAllTipoPaquete();
  }

  getDepartamentosUsuario(dusuario) { 
    this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
    });
  }

  getAllMunicipios(departamento) {    
    if(departamento === undefined || departamento === "undefined"){
      this.dmunicipios = [];
    }else{
      this.municipioService.getMunicipioXDepartamento(departamento)
      .subscribe((response) => {
        this.dmunicipios = response;
      });
   }
  }

  getAllTipoPaquete() { 
    this.tipoAreaService.getAllTipoArea()
    .subscribe((response) => {
      this.dtipoAreas = response;
    });
  } 

  elegir(formulario,paq){
    let paquete = {nroPaq:0, fechaControl:"", establecimiento:"", medico:"", tipoCalculo:""};

    switch (paq) {
      case 'paq1':
        paquete = {nroPaq:1, fechaControl:formulario.paq1, establecimiento:formulario.establecimientoPaq1, medico:formulario.medicoPaq1, tipoCalculo:"mensual"};
        break;
      case 'paq2':
        paquete = {nroPaq:2, fechaControl:formulario.paq2, establecimiento:formulario.establecimientoPaq2, medico:formulario.medicoPaq2, tipoCalculo:"mensual"};
        break;
      case 'paq3':
        paquete = {nroPaq:3, fechaControl:formulario.paq3, establecimiento:formulario.establecimientoPaq3, medico:formulario.medicoPaq3, tipoCalculo:"mensual"};
        break;
      case 'paq4':
        paquete = {nroPaq:4, fechaControl:formulario.paq4, establecimiento:formulario.establecimientoPaq4, medico:formulario.medicoPaq4, tipoCalculo:"mensual"};
        break;
    }
    /*let index = this.dFormularioNuevoSuppv.paquetes.indexOf(paquete);
    console.log(index)
   this.dFormularioNuevoSuppv.paquetes.splice(index,0);*/

    this.dFormularioNuevoSuppv.paquetes.push(paquete);


   

  }

  guardarFormulario(){
    Swal.fire('Guardado!', `Se Gurdaron los datos correctamente`, 'success');
    this.mostrar = false;
    this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbrazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  }


  cancelarFormulario(){
    this.mostrar = false;
    this.dFormularioNuevoSuppv = {nroFormulario:0, fum:"", nroEmbrazo:0, tipoArea:"", departamento:"", municipio:"",paquetes:[]};
  }


}
