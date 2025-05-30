import { Component, OnInit } from '@angular/core';
import { Actividad } from '../../../entities/brigadas/actividad';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/municipio';
import { Gestion } from '../../../entities/bja/Gestion';
import { ParameterBrigade } from '../../../entities/Parametros/ParameterBrigade';
import { TipoActividad } from '../../../entities/brigadas/TipoActividad';
import { TipoArea } from '../../../entities/suppv/TipoArea';
import { MunicipioService } from '../services/municipio/municipio.service';
import { UsuarioService } from '../usuario/usuario.service';
import { ActividadService } from '../brigadas/actividades/actividad.service';
import { GestionService } from '../services/gestion/gestion.service';
import { TipoActividadService } from '../services/tipo-actividad/tipo-actividad.service';
import { TipoAreaService } from '../suupv/tipo-area/tipo-area.service';
import { catchError, tap } from 'rxjs/operators';
import { throwError } from 'rxjs';
import swal from 'sweetalert2';

@Component({
  selector: 'app-ampliacion-brigada',
  templateUrl: './ampliacion-brigada.component.html',
  styleUrls: ['./ampliacion-brigada.component.css'],
  styles: [
    `
      nz-select {
        width: 100%;
      }
    `,
  ],
})
export class AmpliacionBrigadaComponent implements OnInit {

    actividades: Actividad[];
    actividad: Actividad;
    tituloModal: string = "";
    modalOptions: NgbModalOptions;
    modalOptionsPDF: NgbModalOptions;
    modalOptionsMd: NgbModalOptions;
    urlActividadesBeneficiarios: string = "/actividadesBeneficiarios";
    agregarActividad: Boolean = false;
    meses: any = [
      { mes: "ENERO" },
      { mes: "FEBRERO" },
      { mes: "MARZO" },
      { mes: "ABRIL" },
      { mes: "MAYO" },
      { mes: "JUNIO" },
      { mes: "JULIO" },
      { mes: "AGOSTO" },
      { mes: "SEPTIEMBRE" },
      { mes: "OCTUBRE" },
      { mes: "NOVIEMBRE" },
      { mes: "DICIEMBRE" },
    ];
    departamentos: Departamento[];
    departamento: Departamento;
    municipios: Municipio[];
    tipos: any = [{ tipo: "BRIGADA" }, { tipo: "FERIA" }];
    gestion: Gestion = new Gestion();
    gestiones: Gestion[];
    parameterBrigade: ParameterBrigade = new ParameterBrigade;
    tipoActividades: TipoActividad[];
    tipoActividadesSearch: TipoActividad[];
    tipo:string;
    reporteUrl:string;
    cargando:boolean;
    tipoAreas: TipoArea[];
  
    /*TODO Para paginador*******/
    itemsPage: number;
    currenPage: number;
    totalElements: number;
    totalPages: number;
    pagina: number = 0;
  
    buscarMes: string = "*";
    buscarDepartamento: string = "*";
    buscarGestion: number = 2023;
    estado: string;
    pageSize: number;
    total: number = 0;
    /* Fin paginador */

  constructor(
      private ngModal: NgbModal,
      private municipiosServices: MunicipioService,
      private usuarioService: UsuarioService,
      private actividadService: ActividadService,
      private gestionService: GestionService,
      private tipoActividadService: TipoActividadService,
      private tipoAreaService: TipoAreaService
    ) {
      this.modalOptionsPDF = {
        backdrop: "static",
        backdropClass: "customBackdrop",
        keyboard: false,
        size: "xl",
      };
      this.modalOptions = {
        backdrop: "static",
        backdropClass: "customBackdrop",
        keyboard: false,
        size: "lg",
      };
      this.modalOptionsMd = {
        backdrop: "static",
        backdropClass: "customBackdrop",
        keyboard: false,
        size: "md",
      };
    }

  ngOnInit() {
      this.getAllDepartamento();
      this.getAllGestion();
      this.getAllTipoActivityEnable();
      this.getAllTipoActivityEnableEdith();
      this.getTipoAreaActivos();
      this.parameterBrigade.mes = '*';
    }
  
    getAllGestion() {
      this.gestionService.getAllGestion().subscribe((response) => {
        this.gestiones = response;
        if (this.gestiones.length != 0) {
          this.parameterBrigade.gestion = this.gestiones[0];
        }
      });
    }
  
    getAllTipoActivityEnable() {
      this.tipoActividadService.getAllTipoActivityEnable().subscribe((response) => {
        this.tipoActividadesSearch = response;
        if (this.tipoActividadesSearch.length != 0) {
          this.parameterBrigade.tipoActividad = this.tipoActividadesSearch[0];
        }
      });
    }
  
    getAllTipoActivityEnableEdith() {
      this.tipoActividadService.getAllTipoActivityEnableEdith().subscribe((response) => {
        this.tipoActividades = response;
      });
    }
  
    listarActividades() {
      this.parameterBrigade.pagina = this.pagina;
      this.actividadService
        .getAllActividad(this.parameterBrigade)
        .pipe(
          tap((response) => {
            (response.content as Actividad[]).forEach((actividad) => {});
          })
        )
        .subscribe((response) => {
          this.actividades = response.content as Actividad[];
          this.total = response.totalElements;
          this.itemsPage = response.pageable.pageSize;
          this.currenPage = response.pageable.pageNumber + 1;
          this.totalElements = response.totalElements;
          this.totalPages = response.totalPages;
        });
    }
  
    cambioPagina(event) {
      this.pagina = event - 1;
      this.listarActividades();
    }
  
    getAllDepartamento () {
      this.usuarioService.getAllDepartamentosUsuarioBase().subscribe((data) => {
        this.departamentos = data.departamentos;
        if (this.departamentos.length != 0) {
          this.parameterBrigade.departamento = this.departamentos[0];
          this.listarActividades();
        }
      });
    }
  
    getAllMunicipios(id: number) {
      this.municipiosServices
        .getMunicipioXDepartamento(id)
        .subscribe((response) => {
          this.municipios = response;
        });
    }
  
    compararDepartamento(o1: Departamento, o2: Departamento): boolean {
      return o1 === null || o2 === null || o1 === undefined || o2 === undefined
        ? false
        : o1.idDepartamento === o2.idDepartamento;
    }
  
    compararMunicipio(o1: Municipio, o2: Municipio): boolean {
      return o1 === null || o2 === null || o1 === undefined || o2 === undefined
        ? false
        : o1.idMunicipio === o2.idMunicipio;
    }
  
    compararTipoActividad(o1: TipoActividad, o2: TipoActividad): boolean {
      return o1 === null || o2 === null || o1 === undefined || o2 === undefined
        ? false
        : o1.idParametrica === o2.idParametrica;
    }
  
    compararTipoArea(o1: TipoArea, o2: TipoArea): boolean {
      return o1 === null || o2 === null || o1 === undefined || o2 === undefined
        ? false
        : o1.idParametrica === o2.idParametrica;
    }
  
    close() {
      this.ngModal.dismissAll();
    }
  
    amActividad(modalActividad, item) {
      if (item == null || item == undefined) {
        this.actividad = new Actividad();
        this.tituloModal = "Agregar Actividad";
        this.agregarActividad = true;
      } else {
        this.actividad = item;
        this.departamento = this.actividad.municipio.provincia.departamento;
        this.getAllMunicipios(
          this.actividad.municipio.provincia.departamento.idDepartamento
        );
        this.tituloModal = "Editar Actividad";
        this.agregarActividad = false;
      }
      this.ngModal.open(modalActividad, this.modalOptions);
    }
  
    registrar() {
      this.actividad.gestion = this.parameterBrigade.gestion;
      this.actividadService.createActividad(this.actividad)
        .subscribe((response) => {
          if(response.status==200){
            swal.fire('Alerta', response.mensaje, 'warning');
          } else if (response.status==201) {
            this.listarActividades();
            swal.fire('Creación!', `${response.mensaje}`, 'success');
          } else {
            swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
          }
          this.ngModal.dismissAll();
        });
    }
  
    update(): void {
      this.actividadService.updateActivityInformatico(this.actividad)
      .subscribe((response) => {
        this.close();
        this.listarActividades();
        swal.fire('Actualizacion', `<b>${response.actividad.nombreBrigada}</b> : ${response.mensaje}`, 'success');
      });
    }
  
    bajaActividad(modalBajaActividad, item) {
      this.ngModal.open(modalBajaActividad, this.modalOptionsMd);
    }
  
    verActividad(mActividad, item) {
      this.actividad = item;
      this.ngModal.open(mActividad, this.modalOptions);
    }
  
    getTipoAreaActivos() {
      this.tipoAreas = [];
      this.tipoAreaService.getAllTipoAreaActivos().subscribe((response) => {
        this.tipoAreas = response;
      });
    }
}
