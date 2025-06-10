import { Component, OnInit } from "@angular/core";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { Actividad } from "../../../../entities/brigadas/actividad";
import { Departamento } from "../../../../entities/departamento";
import { Municipio } from "../../../../entities/municipio";
import { MunicipioService } from "../../services/municipio/municipio.service";
import { ActividadService } from "./actividad.service";
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import { tap } from "rxjs/operators";
import { GestionService } from "../../services/gestion/gestion.service";
import { Gestion } from "../../../../entities/bja/Gestion";
import { ParameterBrigade } from "../../../../entities/Parametros/ParameterBrigade";
import { TipoActividadService } from "../../services/tipo-actividad/tipo-actividad.service";
import { TipoActividad } from "../../../../entities/brigadas/TipoActividad";
import { UsuarioService } from "../../usuario/usuario.service";
import { TipoAreaService } from "../../suupv/tipo-area/tipo-area.service";
import { TipoArea } from "../../../../entities/suppv/TipoArea";
import { fecha } from "../../../../config/constantes";

@Component({
  selector: "app-actividades",
  templateUrl: "./actividades.component.html",
  styleUrls: ["./actividades.component.css"],
  styles: [
    `
      nz-select {
        width: 100%;
      }
    `,
  ],
})
export class ActividadesComponent implements OnInit {
  actividades: Actividad[];
  actividad: Actividad;
  tituloModal: string = "";
  modalOptions: NgbModalOptions;
  modalOptionsPDF: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  urlActividadesBeneficiarios: string = "/actividadesBeneficiarios";
  agregarActividad: Boolean = false;
  
  mesesCombo: any = [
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

  meses: {mes: string}[] = [];
  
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
    this.meses = this.actividadService.obtenerMesesRestantes();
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

    const formatoFechaSeguro = (cadena) => {
        const partes = cadena.split("-");
        let anio = Number(partes[0]); // ⚠️ Aquí el año está en la primera posición, lo corregimos
        const mes = Number(partes[1]) - 1; // Ajuste porque JavaScript usa base 0 para meses
        const dia = Number(partes[2]); // ⚠️ Aquí el día está en la última posición, lo corregimos

        if (anio < 100) {
            anio += 2000; // Si el año es menor a 100, asumimos que pertenece al siglo XXI
        }

        return new Date(anio, mes, dia);
    };

    const fechaActual = new Date();
    fechaActual.setHours(0, 0, 0, 0); // Asegurar que Fecha Actual esté bien

    const desde = formatoFechaSeguro(this.actividad.desde);
    const hasta = formatoFechaSeguro(this.actividad.hasta);

    // Extraer solo los años
    const anioDesde = new Date(desde).getFullYear();
    const anioHasta = new Date(hasta).getFullYear();
    const anioActual = fechaActual.getFullYear();

    if(desde < fechaActual) {
      swal.fire('Alerta:', `<b>La fecha "desde" no debe ser menor a la fecha Actual</b>`, 'warning');
      return;
    }

    if(hasta < fechaActual) {
      swal.fire('Alerta:', `<b>La fecha "hasta" no debe ser menor a la fecha Actual</b>`, 'warning');
      return;
    }

    if(anioDesde > anioActual) {
      swal.fire('Alerta:', `<b>El año de la fecha "desde" no debe ser mayor al año actual</b>`, 'warning');
      return;
    }

    if(anioHasta > anioActual) {
      swal.fire('Alerta:', `<b>El año de la fecha "hasta" no debe ser mayor al año actual</b>`, 'warning');
      return;
    }

    if (desde < fechaActual || hasta < fechaActual) {
        swal.fire('Alerta:', `<b>Las fechas "desde" y "hasta" no pueden ser menores a la fecha actual</b>`, 'warning');
    } else {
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
  }

  update(): void {
    this.actividadService.updateActivity(this.actividad)
    .subscribe((response) => {
      this.close();
      this.listarActividades();
      swal.fire('Actualizacion', `<b>${response.actividad.tipo}</b> : ${response.mensaje}`, 'success');
    });
  }

  finishActivity(actividad) {
    swal.fire({
      title: 'Estás seguro?',
      text: `Se finalizara la actividad.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Finalizar!'
    })
      .then((result) => {
        if (result.value) {
          this.actividadService.finishActivity(actividad)
            .subscribe((response) => {
              if(response.status==200){
                swal.fire('Alerta', response.mensaje, 'warning');
              } else if(response.status == 201){
                this.listarActividades();
                swal.fire('Se finalizo la ACTIVIDAD!', `${response.mensaje}`, 'success');
              } else {
                swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
              }
            });
        }
      });
  }

  cancelActivity(actividad) {
    swal.fire({
      title: 'Estás seguro?',
      text: `Se anulará la actividad.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Anular!'
    })
      .then((result) => {
        if (result.value) {
          this.actividadService.cancelActivity(actividad)
            .subscribe((response) => {
              swal.fire('Se anulo la ACTIVIDAD!', `${response.mensaje}`, 'success');
              this.listarActividades();
            });
        }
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

  getCargarReporte(mPdf, item, tipo:string){
    this.cargando = true;
    let id = item.idActividad;
    if (tipo === 'pdf') {
      this.ngModal.open(mPdf, this.modalOptionsPDF);
      this.tipo = 'pdf';
      this.deletehijo(id);
    } else {
      this.tipo = 'xlsx';
      this.getReporte(id);
    }
  }

  deletehijo(id) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporte(id);
  }

  getReporte(id:number) { 
    this.actividadService.getReporteActividad(id, this.tipo).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });    
  }

  visualizarReporte() {
    if (this.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = 'Actividad.' + this.tipo;
      reporte.click();
    }

  }
}
