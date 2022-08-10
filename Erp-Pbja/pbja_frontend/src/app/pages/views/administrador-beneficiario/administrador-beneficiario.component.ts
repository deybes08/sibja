import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { Beneficiario } from '../../../entities/beneficiario';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { GeneroService } from '../genero/genero.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { formatdatepicker } from '../../../config/constantes';
import { TipoBeneficiarioService } from '../tipo-beneficiario/tipo-beneficiario.service';

@Component({
  selector: 'app-administrador-beneficiario',
  templateUrl: './administrador-beneficiario.component.html',
  styles: []
})
export class AdministradorBeneficiarioComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  beneficiarios: Beneficiario[];
  beneficiario: Beneficiario;
  nuevo: boolean;
  titulomodal: string;
  estadoBoton: boolean = true;
  
  rutaNuevoBeneficiario: any;

  buscarBeneficiario: BuscarBeneficiario;
  pipe: DatePipe;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

  formatdatepicker = formatdatepicker;

  constructor(private ngModal: NgbModal
    , private tipoDocumentoService: TipoDocumentoService
    , private generoService: GeneroService
    , private beneficiarioService: BeneficiarioService
    , private tipoBeneficiarioService: TipoBeneficiarioService
    , private activateRoute: ActivatedRoute) {
    
  }

  ngOnInit() {
    this.pipe = new DatePipe('en-US');
    this.tituloPanel = 'pagina Administrador Beneficiario';
    
    this.rutaNuevoBeneficiario = '/beneficiario';

    this.buscar = '';
    let fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };

    this.buscarBeneficiario = new BuscarBeneficiario();
    this.buscarBeneficiario.nroDocumento = '';
    this.buscarBeneficiario.fechaNacimiento = '';
    this.buscarBeneficiario.complemento = '';

  }

  buscaPersona(){
    // if(this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != ""){
    //   this.beneficiarioService.getBeneficiario(this.buscarBeneficiario)
    //     .subscribe(response => {
    //         if(response.length > 0){
    //           //existe beneficiario
    //           this.beneficiarios = response as Beneficiario[];
    //           this.total = this.beneficiarios.length;
    //         }
    //         else{
    //           //no existe en ningun lado
    //           swal.fire({
    //             title: 'Fin Búsqueda',
    //             text: '¡no se encontró a la Persona!',
    //             icon: 'warning',
    //             showCancelButton: true,
    //             confirmButtonColor: '#00acac',
    //             cancelButtonColor: '#d33',
    //             confirmButtonText: 'Registrar nuevo'
    //           })
    //           .then((result) => {
    //             if (result.value) {
    //               //this.amTitular (undefined, am);
    //               //swal.fire('nuevo', `nuevo titutlar suppv`, 'success');
    //             }
    //           });
    //         }
    //     });
    // }
    // else{
    //   swal.fire('Datos invalidos', `Debe de proporcionar <b>Documento de Identidad</b> y <b>Fecha Nacimiento</b>`
    //   , 'warning');
    // }
  }

}
