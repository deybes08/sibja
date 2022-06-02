import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Administrativo } from '../../../entities/Administrativo';
import { AsignacionRedsaludCentrosalud } from '../../../entities/AsignacionRedsaludCentrosalud';
import { Departamento } from '../../../entities/departamento';
import { Empleado } from '../../../entities/empleado';
import { Genero } from '../../../entities/genero';
import { Infraestructura } from '../../../entities/infraestructura';
import { Medico } from '../../../entities/Medico';
import { Municipio } from '../../../entities/Municipio';
import { Oficina } from '../../../entities/oficina';
import { Piso } from '../../../entities/piso';
import { Provincia } from '../../../entities/Provincia';
import { RedSalud } from '../../../entities/red-salud';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { AsignacionRedsaludCentrosaludService } from '../asignacion-redsalud-centrosalud/asignacion-redsalud-centrosalud.service';
import { DepartamentoService } from '../departamento/departamento.service';
import { GeneroService } from '../genero/genero.service';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { MunicipioService } from '../municipio/municipio.service';
import { OficinaService } from '../oficina/oficina.service';
import { PisoService } from '../piso/piso.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { RedSaludService } from '../red-salud/red-salud.service';
import { TipodocumentoService } from '../tipodocumento/tipodocumento.service';
import { EmpleadoService } from './empleado.service';

@Component({
  selector: "app-empleado",
  templateUrl: "./empleado.component.html"
})
export class EmpleadoComponent implements OnInit {
  tituloPanel: string = "EMPLEADOS";
  empleados: Empleado[];
  empleado: Empleado;
  generos: Genero[];
  genero: Genero = new Genero();
  tipoDocumentos: TipoDocumento[];
  infraestructuras: Infraestructura[];
  infraestructura: Infraestructura;
  pisos: Piso[];
  piso: Piso;
  oficinas: Oficina[];
  oficina: Oficina;
  administrativos: Administrativo[];
  administrativo: Administrativo;
  medicos: Medico[];
  medico: Medico;
  departamentos: Departamento[];
  departamento: Departamento;
  redesSalud: RedSalud[];
  redSalud: RedSalud;
  asignaciones: AsignacionRedsaludCentrosalud[];
  asignacionRedsaludCentrosalud: AsignacionRedsaludCentrosalud;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  municipioAnterior: Municipio;
  oficinaAnterior: Oficina;

  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrarCampos: Boolean;
  tipoPersonal: string;
  verDescripcionMunicipio: Boolean = true;
  verDatoInfraestructura: Boolean = true;
  
  //progreso: number = 0;
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;

  progreso: number = 0;

  //generos: Object[];
  extension: Object[];
  documentoYaExiste: boolean = false;
  complementoYaExiste: boolean = false;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  

  buscar:string;
  estado:string;
  pageSize:number;
  /****************************/

  filtroNumeros: RegExp = /^[0-9]/;
  estadoBoton: boolean;
  date = new Date();
  maxDate = new Date(
    this.date.getFullYear() -
      16 +
      "/" +
      (this.date.getMonth() + 1) +
      "/" +
      this.date.getDay()
  );

  private fotoSeleccionada: File;

  constructor(
    private empleadoService: EmpleadoService,
    private ngModal: NgbModal,
    private tipoDocumentoService: TipodocumentoService,
    private generoService: GeneroService,
    private infraestructuraService: InfraestructuraService,
    private pisoService: PisoService,
    private oficinaService: OficinaService,
    private departamentoService: DepartamentoService,
    private redSaludService: RedSaludService,
    private asignacionService: AsignacionRedsaludCentrosaludService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
  }

  ngOnInit() {
    this.tipoPersonal = 'ADMINISTRATIVO';

    this.getAllTipoDocumentos();
    this.getAllGenero();

    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.empleadoService.notificarUpload.subscribe((administrativo) => {
      this.administrativos = this.administrativos.map((administrativoOriginal) => {
        if (administrativo.idpersona === administrativoOriginal.idpersona) {
          administrativoOriginal.foto = administrativo.foto;
        }
        return administrativoOriginal;
      });
    });

    this.empleadoService.notificarUploadMedico.subscribe((medico) => {
      this.medicos = this.medicos.map((medicoOriginal) => {
        if (medico.idpersona === medicoOriginal.idpersona) {
          medicoOriginal.foto = medico.foto;
        }
        return medicoOriginal;
      });
    });

    this.buscar = '';
    this.estadoBoton = true;
    this.getAllInfraestructura();
    this.getAllDepartamentos();
    this.getEmpleados('ADMINISTRATIVO');
  }

  getAllEmpleados() {
    this.empleadoService.getAllEmpleados().subscribe((response) => {
      this.empleados = response;
      this.total = this.empleados.length;
    });
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response;
    });
  }

  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }

  amAdministrativo(administrativo, amAdmin) {
    this.ngModal.open(amAdmin, this.modalOptions);
    
    if (administrativo !== undefined) {
      this.infraestructura = administrativo.oficina.piso.infraestructura;
      this.piso = administrativo.oficina.piso;
      
      this.titulo = "Edicion de Registro";
      this.administrativo = administrativo;
      this.nuevo = false;

      if (administrativo.extension != "") {
        this.mostrarCampos = true;
      } else {
        this.mostrarCampos = false;
      }

      this.oficinaAnterior = administrativo.oficina;
      this.verDatoInfraestructura = false;

      this.getAllPiso('UPDATE');
      this.getAllOficinas('UPDATE');
    } else {
      this.titulo = "Nuevo Registro";
      this.administrativo = new Administrativo();
      this.nuevo = true;
    }
  }

  amMedico(medico, amMedico) {
    this.ngModal.open(amMedico, this.modalOptions);
    
    if (medico !== undefined) {
      this.municipio = medico.municipio;
      this.provincia = medico.municipio.provincia;
      this.departamento = medico.municipio.provincia.departamento;
      this.municipioAnterior = medico.municipio;

      this.getAllProvinciasByDepartamentoActivos('UPDATE');
      this.getAllMunicipiosByProvinciasActivos('UPDATE');

      this.titulo = "Edicion de Registro";
      this.medico = medico;
      this.nuevo = false;
      this.verDescripcionMunicipio = false;

      if (medico.extension != "") {
        this.mostrarCampos = true;
      } else {
        this.mostrarCampos = false;
      }
    } else {
      this.titulo = "Nuevo Registro";
      this.medico = new Medico();
      this.nuevo = true;
    }
  }

  validarCampos(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      this.mostrarCampos = true;
    } else {
      this.mostrarCampos = false;
      this.administrativo.complemento = "";
      this.administrativo.extension = null;
    }
    this.administrativo.codigo = null;
  }

  validarCamposMedico(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      this.mostrarCampos = true;
    } else {
      this.mostrarCampos = false;
      this.medico.complemento = "";
      this.medico.extension = null;
    }
    this.medico.codigo = null;
  }

  generarCodigoA() {
    this.empleadoService
      .getDocumentoByNroDocumento(this.administrativo.nroDocumento)
      .subscribe((response) => {
        if (response == 1) {
          this.documentoYaExiste = true;
        }else{
          this.documentoYaExiste = false;
        }
      });

    try {
      if (this.administrativo.tipoDocumento.idTipoDocumento == 1) {
        try {
          if (this.filtroNumeros.test(this.administrativo.nroDocumento)) {
            this.administrativo.codigo = parseInt(this.administrativo.nroDocumento);
          }
        } catch (err2) {
          //Ignorar
        }
      } else if (this.administrativo.tipoDocumento.idTipoDocumento > 1) {
        let cadenaCodigo = "";
        this.empleadoService.getByIdTipoDocumento(this.administrativo.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {
            
            cadenaCodigo += (80000000 + response + 1).toString();
            this.administrativo.codigo = parseInt(cadenaCodigo);
          });
      }
    } catch (err1) {
      console.log(err1);
    }
  }

  generarCodigoAMedico() {
    this.empleadoService
      .getDocumentoByNroDocumento(this.medico.nroDocumento)
      .subscribe((response) => {
        if (response == 1) {
          this.documentoYaExiste = true;
        }else{
          this.documentoYaExiste = false;
        }
      });

    try {
      if (this.medico.tipoDocumento.idTipoDocumento == 1) {
        try {
          if (this.filtroNumeros.test(this.medico.nroDocumento)) {
            this.medico.codigo = parseInt(this.medico.nroDocumento);
          }
        } catch (err2) {
          console.log(err2);
        }
      } else if (this.medico.tipoDocumento.idTipoDocumento > 1) {
        let cadenaCodigo = "";
        this.empleadoService.getByIdTipoDocumento(this.medico.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {
            
            cadenaCodigo += (80000000 + response + 1).toString();
            this.medico.codigo = parseInt(cadenaCodigo);
          });
      }
    } catch (err1) {
      console.log(err1);
    }
  }

  generarCodigoB() {
    if (this.administrativo.complemento.length > 0) {
      let cadenaCodigo = "";

      this.empleadoService.getDocumentoByNroDocumentoAndComplemento(this.administrativo.nroDocumento, this.administrativo.complemento)
        .subscribe((response) => {
          if(response == 1){
            this.complementoYaExiste = true;
          }else{
            this.complementoYaExiste = false;
          }
        });


        this.empleadoService.getByIdTipoDocumento(this.administrativo.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {
            
            cadenaCodigo += (80000000 + response + 1).toString();
            this.administrativo.codigo = parseInt(cadenaCodigo);
          });
    } else {
      this.administrativo.codigo = parseInt(this.administrativo.nroDocumento);
    }
  }

  createAdministrativo(): void {

    if (this.estadoBoton == true) {
      if (
        this.administrativo.extension == null ||
        this.administrativo.extension == undefined
      ) {
        this.administrativo.extension = "";
      }
      
      this.empleadoService
        .createAdministrativo(this.administrativo)
        .subscribe((response) => {
          this.close();
          this.buscar = "";
          this.getEmpleados(this.tipoPersonal);
          swal
            .fire({
              title: "Nuevo Registro",
              html: `<b>${response.administrativo.nombres}</b> : ${response.mensaje}`,
              icon: "success",
              confirmButtonColor: "#3085d6",
              confirmButtonText: "Si",
            })
            .then((result) => {
              if (result.value) {
                this.estadoBoton = true;
              }
            });
        });
    }
  }

  createMedico(): void {

    if (this.estadoBoton == true) {
      if (
        this.medico.extension == null ||
        this.medico.extension == undefined
      ) {
        this.medico.extension = "";
      }
      
      this.empleadoService
        .createMedico(this.medico)
        .subscribe((response) => {
          this.close();
          this.buscar = "";
          this.getEmpleados(this.tipoPersonal);
          swal
            .fire({
              title: "Nuevo Registro",
              html: `<b>${response.medico.nombres}</b> : ${response.mensaje}`,
              icon: "success",
              confirmButtonColor: "#3085d6",
              confirmButtonText: "Si",
            })
            .then((result) => {
              if (result.value) {
                this.estadoBoton = true;
              }
            });
        });
    }
  }

  updateAdministrativo(): void {

    this.empleadoService
      .updateAdministrativo(this.administrativo)
      .subscribe((response) => {
        this.close();
        this.buscar = "";
        this.getEmpleados(this.tipoPersonal);
        swal.fire(
          "Actualizacion",
          `<b>${response.administrativo.nombres}</b> : ${response.mensaje}`,
          "success"
        );
      });
      this.verDatoInfraestructura = true;
  }

  updateMedico(): void {

    this.empleadoService
      .updateMedico(this.medico)
      .subscribe((response) => {
        this.close();
        this.buscar = "";
        this.getEmpleados(this.tipoPersonal);
        swal.fire(
          "Actualizacion",
          `<b>${response.medico.nombres}</b> : ${response.mensaje}`,
          "success"
        );
      });
      this.verDescripcionMunicipio = true;
  }

  modalSubir(administrativo, modalSubir) {
    this.ngModal.open(modalSubir, this.modalOptions);
    this.administrativo = administrativo;
    this.titulo = "Subir Foto";
    this.progreso = 0;
  }

  modalSubirFotoMedico(medico, modalSubir) {
    this.ngModal.open(modalSubir, this.modalOptions);
    this.medico = medico;
    this.titulo = "Subir Foto";
    this.progreso = 0;
  }

  seleccionarFoto(event) {
    this.fotoSeleccionada = event.target.files[0];
    if (this.fotoSeleccionada.type.indexOf("image") < 0) {
      swal.fire(
        "Error Seleccionar Imagen: ",
        "El archivo debe ser del tipo imagen",
        "error"
      );
      this.fotoSeleccionada = null;
    }
  }

  subirFoto() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFoto(this.fotoSeleccionada, this.empleado.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.empleado = response.empleado as Empleado;

            this.empleadoService.notificarUpload.emit(this.empleado);
            swal.fire(
              "La foto se ha subido completamente!",
              response.mensaje,
              "success"
            );
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  subirFotoAdministrativo() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFotoAdministrativo(this.fotoSeleccionada, this.administrativo.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.administrativo = response.administrativo as Administrativo;

            this.empleadoService.notificarUpload.emit(this.administrativo);
            swal.fire(
              "La foto se ha subido completamente!",
              response.mensaje,
              "success"
            );
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  subirFotoMedico() {
    if (!this.fotoSeleccionada) {
      swal.fire("Error Upload", "Debe Seleccionar una foto", "error");
    } else {
      this.empleadoService
        .subirFotoMedico(this.fotoSeleccionada, this.medico.idpersona)
        .subscribe((event) => {
          if (event.type === HttpEventType.UploadProgress) {
            this.progreso = Math.round((event.loaded / event.total) * 100);
          } else if (event.type === HttpEventType.Response) {
            let response: any = event.body;
            this.medico = response.medico as Medico;

            this.empleadoService.notificarUploadMedico.emit(this.medico);
            swal.fire(
              "La foto se ha subido completamente!",
              response.mensaje,
              "success"
            );
            this.fotoSeleccionada = null;
          }
        });
    }
  }

  getAllInfraestructura() {
    this.infraestructuraService.getAllInfraestructura()
    .subscribe((response) => {
      this.infraestructuras = response;
    });
  }

  getAllPiso(valor) {

    if( valor == 'NUEVO' ) {
      this.pisos = [];
      this.oficinas = [];
      this.piso = null;
      this.administrativo.oficina = null;
    }

    this.pisoService.getAllPiso(this.infraestructura)
    .subscribe((response) => {
      this.pisos = response;
    });
  }

  getAllPisoMedico(infraestructura, valor) {

    if( valor == 'NUEVO' ) {
      this.pisos = [];
      this.oficinas = [];
      this.piso = null;
      this.medico.oficina = null;
    }

    this.pisoService.getAllPiso(infraestructura)
    .subscribe((response) => {
      this.pisos = response;
    });
  }

  getAllOficinas(valor) {

    if( valor == 'NUEVO' ){
      this.oficinas = [];
      this.administrativo.oficina = null; 
    }

    this.oficinaService.getAllOficinasByPiso(this.piso)
    .subscribe((response) => {
      this.oficinas = response;
    });
  }

  getAllOficinasMedico(piso, valor) {

    if( valor == 'NUEVO' ){
      this.oficinas = [];
      this.medico.oficina = null; 
    }

    this.oficinaService.getAllOficinasByPiso(piso)
    .subscribe((response) => {
      this.oficinas = response;
    });
  }

  getEmpleados(tipo){

    if(tipo == 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.getEmpleadoMedicoByDescripcion();
    }
  }

  getEmpleadoAdminstrativoByDescripcion() {

    this.administrativos = [];

    this.empleadoService.getEmpleadoAdministrativoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {
      this.administrativos = response.content;

      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getEmpleadoMedicoByDescripcion() {

    this.medicos = [];

    this.empleadoService.getEmpleadoMedicoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {
      this.medicos = response.content;

      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getAsignacionesByRedSalud(redSalud, valor) {

    if( valor == 'NUEVO' ) {
      this.asignaciones = [];
    }

    this.asignacionService.getAsignacionByRedSalud(redSalud)
    .subscribe((response) => {
      this.asignaciones = response;
    });
  }

  getRedSaludByDepartamento(departamento, valor) {

    if( valor == 'NUEVO' ) {
      this.redesSalud=[];
      this.redSalud = null;
      this.asignaciones = [];
    }

    this.redSaludService.getAllRedesSaludActivosByDepartamento(departamento)
    .subscribe((response) => {
      this.redesSalud = response;
      this.departamento = this.departamento;
    });
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllProvinciasByDepartamentoActivos(valor) {

    if( valor == 'NUEVO' ) {
      this.provincias = [];
      this.provincia = null;
      this.municipios = [];
      this.medico.municipio = null;
    }

    this.provinciaService.getAllProvinciasActivos(this.departamento)
    .subscribe((response) => {
      this.provincias = response;
    });
  }

  getAllMunicipiosByProvinciasActivos(valor) {

    if( valor == 'NUEVO' ) {
      this.municipios = [];
      this.medico.municipio = null;  
    }
    this.municipioService.getAllMunicipiosActivos(this.provincia)
    .subscribe((response) => {
      this.municipios = response;
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 

    if( this.tipoPersonal === 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.getEmpleadoMedicoByDescripcion();
    }
  };

  compararTipoDocumento(o1: TipoDocumento, o2: TipoDocumento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoDocumento === o2.idTipoDocumento;
  }

  compararGenero(o1: Genero, o2: Genero): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararInfraestructura(o1: Infraestructura, o2: Infraestructura): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInfraestructura === o2.idInfraestructura;
  }

  compararPiso(o1: Piso, o2: Piso): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPiso === o2.idPiso;
  }

  compararOficina(o1: Oficina, o2: Oficina): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idOficina === o2.idOficina;
  }

  compararDepartamento(o1: Departamento, o2: Departamento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idDepartamento === o2.idDepartamento;
  }

  compararProvincia(o1: Provincia, o2: Provincia): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idProvincia === o2.idProvincia;
  }

  compararMunicipio(o1: Municipio, o2: Municipio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idMunicipio === o2.idMunicipio;
  }

  closeModalMedico(): void {
    this.medico.municipio = this.municipioAnterior;
    this.verDescripcionMunicipio = true;
    this.ngModal.dismissAll();
  }

  closeModalAdministrativo(): void {
    this.administrativo.oficina = this.oficinaAnterior;
    this.verDatoInfraestructura = true;
    this.ngModal.dismissAll();
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}