import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { Beneficiario } from '../../../entities/beneficiario';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { GeneroService } from '../genero/genero.service';
import { TipoDocumentoService } from '../tipo-documento/tipo-documento.service';
import { formatdatepicker } from '../../../config/constantes';
import { TipoBeneficiarioService } from '../tipo-beneficiario/tipo-beneficiario.service';

import { environment } from '../../../../environments/environment';
import { CorresponsabilidadSuppv } from '../../../entitiesSecondary/CorresponsabilidadSuppv';

@Component({
  selector: 'app-administrador-suppv',
  templateUrl: './administrador-suppv.component.html',
  styles: []
})
export class AdministradorSuppvComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  beneficiarios: Beneficiario[];
  beneficiario: Beneficiario;
  nuevo: boolean;
  titulomodal: string;
  estadoBoton: boolean = true;
  
  buscarBeneficiario: BuscarBeneficiario;
  pipe: DatePipe;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;

  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  corresponsabilidadesSuppv: CorresponsabilidadSuppv[];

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
    this.tituloPanel = 'pagina Administrador Beneficiario SUPPV';
    
    
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.corresponsabilidadesSuppv= new Array();
        this.corresponsabilidadesSuppv.push(params as CorresponsabilidadSuppv);

        //this.getEmpleado(params.idempleado);
      }
    );
  }

}
