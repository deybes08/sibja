import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Administrativo } from '../../../entities/Administrativo';
import { Empleado } from '../../../entities/empleado';
import { Genero } from '../../../entities/genero';
import { Infraestructura } from '../../../entities/infraestructura';
import { Oficina } from '../../../entities/oficina';
import { Piso } from '../../../entities/piso';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { GeneroService } from '../genero/genero.service';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { OficinaService } from '../oficina/oficina.service';
import { PisoService } from '../piso/piso.service';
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

  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrarCampos: Boolean;
  tipoPersonal: string;
  
  //progreso: number = 0;
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;

  //paginador: any;
  progreso: number = 0;
  b: any;
  ruta: any;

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

  permitirActualizar: boolean;
  filtroEmail: RegExp = /^([\w-]+(?:\.[\w-]+)*)@((?:[\w-]+\.)*\w[\w-]{0,66})\.([a-z]{2,6}(?:\.[a-z]{2})?)$/i;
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
    private oficinaService: OficinaService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
  }

  ngOnInit() {
    //this.ruta = "/empleado/page";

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

    this.buscar = '';
    this.estadoBoton = true;
    this.getAllInfraestructura();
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

  amAdministrativo(administrativo, am) {
    this.ngModal.open(am, this.modalOptions);
    
    if (administrativo !== undefined) {
      this.infraestructura = administrativo.oficina.piso.infraestructura;
      this.piso = administrativo.oficina.piso;
      this.getAllPiso(this.infraestructura);
      this.getAllOficinas(this.piso);
      this.titulo = "Edicion de Registro";
      this.administrativo = administrativo;
      this.nuevo = false;

      if (administrativo.extension != "") {
        this.mostrarCampos = true;
      } else {
        this.mostrarCampos = false;
      }
    } else {
      this.titulo = "Nuevo Registro";
      this.administrativo = new Administrativo();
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

  habilitarBotonGuardar() {
    if (this.administrativo.tipoDocumento.idTipoDocumento == 1) {
      if (
        (this.administrativo.fechaNacimiento != undefined ||
        this.administrativo.fechaNacimiento != null) &&
        this.administrativo.tipoDocumento.tipoDocumento != "" &&
        this.administrativo.nroDocumento != "" &&
        this.administrativo.nroDocumento != undefined &&
        this.administrativo.extension != "" &&
        this.administrativo.extension != undefined &&
        this.administrativo.nombres != "" &&
        this.administrativo.primerApellido != "" &&
        this.administrativo.genero != undefined &&
        this.administrativo.genero.descripcion != "" &&
        this.administrativo.tipoSangre != "" &&
        this.administrativo.correoElectronico != "" &&
        this.administrativo.direccion != "" &&
        (this.administrativo.celular != undefined || this.administrativo.celular != null) &&
        (this.administrativo.codigo != undefined || this.administrativo.codigo != null)
      ) {
        this.validarCorreo();
      } else {
        this.permitirActualizar = false;
      }
    } else {
      if (
        (this.administrativo.fechaNacimiento != undefined ||
        this.administrativo.fechaNacimiento != null) &&
        this.administrativo.tipoDocumento.tipoDocumento != "" &&
        this.administrativo.nroDocumento != "" &&
        this.administrativo.nroDocumento != undefined &&
        this.administrativo.nombres != "" &&
        this.administrativo.primerApellido != "" &&
        this.administrativo.genero != undefined &&
        this.administrativo.genero.descripcion != "" &&
        this.administrativo.tipoSangre != "" &&
        this.administrativo.correoElectronico != "" &&
        this.administrativo.direccion != "" &&
        (this.administrativo.celular != undefined || this.administrativo.celular != null) &&
        (this.administrativo.codigo != undefined || this.administrativo.codigo != null)
      ) {
        this.validarCorreo();
      } else {
        this.permitirActualizar = false;
      }
    }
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
      // Ignorar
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

  validarCorreo() {
    if (this.filtroEmail.test(this.administrativo.correoElectronico)) {
      this.permitirActualizar = true;
    } else {
      this.permitirActualizar = false;
      this.administrativo.correoElectronico = "";
    }
  }

  createAdministrativo(): void {

    if (this.estadoBoton == true) {
      if (this.permitirActualizar == true) {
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
            //this.getBuscarEmpleado("nombre", "*", "busqueda", 0, true);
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
      } else {
        swal.fire(
          "Error LLenar campos: ",
          "Los campos obligatorios deben ser llenados",
          "error"
        );
      }
    }
  }

  updateAdministrativo(): void {
    if (this.permitirActualizar == true) {
      this.empleadoService
        .updateAdministrativo(this.administrativo)
        .subscribe((response) => {
          this.close();
          this.buscar = "";
          //this.getBuscarEmpleado("nombre", "*", "busqueda", 0, true);
          swal.fire(
            "Actualizacion",
            `<b>${response.administrativo.nombres}</b> : ${response.mensaje}`,
            "success"
          );
        });
    } else {
      swal.fire(
        "Error LLenar campos: ",
        "Los campos obligatorios deben ser llenados",
        "error"
      );
    }
  }

  modalSubir(administrativo, modalSubir) {
    this.ngModal.open(modalSubir, this.modalOptions);
    this.administrativo = administrativo;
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

  getAllInfraestructura() {
    this.infraestructuraService.getAllInfraestructura()
    .subscribe((response) => {
      this.infraestructuras = response;
    });
  }

  getAllPiso(infraestructura) {
    this.pisoService.getAllPiso(infraestructura)
    .subscribe((response) => {
      this.pisos = response;
    });
  }

  getAllOficinas(piso) {
    this.oficinaService.getAllOficinasByPiso(piso)
    .subscribe((response) => {
      this.oficinas = response;
    });
  }

  getEmpleados(tipo){

    if(tipo == 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      console.log('empleados medicos');
    }
  }

  getEmpleadoAdminstrativoByDescripcion() {
    this.empleadoService.getEmpleadoAdministrativoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {
      this.administrativos = response.content;

      this.total = this.administrativos.length;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}