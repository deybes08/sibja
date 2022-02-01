import { Component, OnInit, Input, OnChanges, SimpleChanges } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Empleado } from '../../../entities/empleado';
import { Genero } from '../../../entities/genero';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { GeneroService } from '../genero/genero.service';
import { TipodocumentoService } from '../tipodocumento/tipodocumento.service';
import { EmpleadoService } from './empleado.service';
import { ActivatedRoute, CanLoad } from '@angular/router';
import swal from 'sweetalert2';
import { HttpEventType } from '@angular/common/http';
import { host_local } from '../../../config/constantes';
import { catchError, map, tap } from 'rxjs/operators';
import { PaginadorComponent } from '../../../components/paginador/paginador.component';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { FormControl } from '@angular/forms';
import { datepickerAnimation } from 'ngx-bootstrap/datepicker/datepicker-animations';
import { PersonaService } from '../persona/persona.service';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { PisoService } from '../piso/piso.service';
import { Infraestructura } from '../../../entities/infraestructura';
import { Piso } from '../../../entities/piso';
import { Oficina } from '../../../entities/oficina';
import { OficinaService } from '../oficina/oficina.service';

@Component({
  selector: "app-empleado",
  templateUrl: "./empleado.component.html",
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class EmpleadoComponent implements OnInit {
  tituloPanel: string = "EMPLEADOS";
  empleados: Empleado[];
  empleado: Empleado;
  generos: Genero[];
  genero: Genero = new Genero();
  tipoDocumentos: TipoDocumento[];
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  mostrarCampos: Boolean;
  infraestructuras: Infraestructura[];
  infraestructura: Infraestructura;
  pisos: Piso[];
  piso: Piso;
  oficinas: Oficina[];
  oficina: Oficina;
  //progreso: number = 0;
  rutaImagen: string;
  rutaImagenDefault: string = `${host_local}/image/user.png`;

  //paginador: any;
  progreso: number = 0;
  b: any;
  ruta: any;

  //generos: Object[];
  extension: Object[];
  documentoYaExiste: boolean = false;
  complementoYaExiste: boolean = false;

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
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
    private paginadorService: PaginadorService,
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
    this.ruta = "/empleado/page";

    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.rutaImagen = `${host_local}/api/uploads/img/`;
    this.empleadoService.notificarUpload.subscribe((empleado) => {
      this.empleados = this.empleados.map((empleadoOriginal) => {
        if (empleado.idpersona === empleadoOriginal.idpersona) {
          empleadoOriginal.foto = empleado.foto;
        }
        return empleadoOriginal;
      });
    });

    this.getBuscarEmpleado("nombre", "*", "busqueda", 0, true); //Parametros para paginador
    this.estadoBoton = true;
    this.getAllInfraestructura();
  }

  getBuscarEmpleado(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if (disparador == "paginador") {
      if (
        this.buscar == null ||
        this.buscar === "" ||
        this.buscar === undefined
      ) {
        valor = "*";
      } else {
        valor = this.buscar;
      }
    } else {
      if (valor == null || valor === "" || valor === undefined) {
        valor = "*";
      }
    }

    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }

    if (ejecutarBusqueda == true) {
      this.empleadoService
        .getAllEmpleadosByNombre(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Empleado[]).forEach((empleado) => {});
          })
        )
        .subscribe((response) => {
          this.empleados = response.content as Empleado[];
          this.total = response.numberOfElements;

          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(
            pagina,
            response.totalPages
          );
          this.paginas.reverse(); // Correccion para problema con Nginx
        });
    }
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

  amEmpleado(empleado, am) {
    this.ngModal.open(am, this.modalOptions);
    
    if (empleado !== undefined) {
      this.infraestructura = empleado.oficina.piso.infraestructura;
      this.piso = empleado.oficina.piso;
      this.getAllPiso(this.infraestructura);
      this.getAllOficinas(this.piso);
      this.titulo = "Edicion de Registro";
      this.empleado = empleado;
      this.nuevo = false;

      if (empleado.extension != "") {
        this.mostrarCampos = true;
      } else {
        this.mostrarCampos = false;
      }
    } else {
      this.titulo = "Nuevo Registro";
      this.empleado = new Empleado();
      this.nuevo = true;
    }
  }

  validarCampos(tipoDocumento) {
    if (tipoDocumento.idTipoDocumento == 1) {
      this.mostrarCampos = true;
    } else {
      this.mostrarCampos = false;
      this.empleado.complemento = "";
      this.empleado.extension = null;
    }
    this.empleado.codigo = null;
  }

  habilitarBotonGuardar() {
    if (this.empleado.tipoDocumento.idTipoDocumento == 1) {
      if (
        (this.empleado.fechaNacimiento != undefined ||
          this.empleado.fechaNacimiento != null) &&
        this.empleado.tipoDocumento.tipoDocumento != "" &&
        this.empleado.nroDocumento != "" &&
        this.empleado.nroDocumento != undefined &&
        this.empleado.extension != "" &&
        this.empleado.extension != undefined &&
        this.empleado.nombres != "" &&
        this.empleado.primerApellido != "" &&
        this.empleado.genero != undefined &&
        this.empleado.genero.descripcion != "" &&
        this.empleado.tipoSangre != "" &&
        this.empleado.correoElectronico != "" &&
        this.empleado.direccion != "" &&
        (this.empleado.celular != undefined || this.empleado.celular != null) &&
        (this.empleado.codigo != undefined || this.empleado.codigo != null)
      ) {
        this.validarCorreo();
      } else {
        this.permitirActualizar = false;
      }
    } else {
      if (
        (this.empleado.fechaNacimiento != undefined ||
          this.empleado.fechaNacimiento != null) &&
        this.empleado.tipoDocumento.tipoDocumento != "" &&
        this.empleado.nroDocumento != "" &&
        this.empleado.nroDocumento != undefined &&
        this.empleado.nombres != "" &&
        this.empleado.primerApellido != "" &&
        this.empleado.genero != undefined &&
        this.empleado.genero.descripcion != "" &&
        this.empleado.tipoSangre != "" &&
        this.empleado.correoElectronico != "" &&
        this.empleado.direccion != "" &&
        (this.empleado.celular != undefined || this.empleado.celular != null) &&
        (this.empleado.codigo != undefined || this.empleado.codigo != null)
      ) {
        this.validarCorreo();
      } else {
        this.permitirActualizar = false;
      }
    }
  }

  generarCodigoA() {
    this.empleadoService
      .getDocumentoByNroDocumento(this.empleado.nroDocumento)
      .subscribe((response) => {
        if (response == 1) {
          this.documentoYaExiste = true;
        }else{
          this.documentoYaExiste = false;
        }
      });

    try {
      if (this.empleado.tipoDocumento.idTipoDocumento == 1) {
        try {
          if (this.filtroNumeros.test(this.empleado.nroDocumento)) {
            this.empleado.codigo = parseInt(this.empleado.nroDocumento);
          }
        } catch (err2) {
          //Ignorar
        }
      } else if (this.empleado.tipoDocumento.idTipoDocumento > 1) {
        let cadenaCodigo = "";
        this.empleadoService.getByIdTipoDocumento(this.empleado.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {
            
            cadenaCodigo += (80000000 + response + 1).toString();
            this.empleado.codigo = parseInt(cadenaCodigo);
          });
      }
    } catch (err1) {
      // Ignorar
    }
  }

  generarCodigoB() {
    if (this.empleado.complemento.length > 0) {
      let cadenaCodigo = "";

      this.empleadoService.getDocumentoByNroDocumentoAndComplemento(this.empleado.nroDocumento, this.empleado.complemento)
        .subscribe((response) => {
          if(response == 1){
            this.complementoYaExiste = true;
          }else{
            this.complementoYaExiste = false;
          }
        });


        this.empleadoService.getByIdTipoDocumento(this.empleado.tipoDocumento.idTipoDocumento)
          .subscribe((response) => {
            
            cadenaCodigo += (80000000 + response + 1).toString();
            this.empleado.codigo = parseInt(cadenaCodigo);
          });
    } else {
      this.empleado.codigo = parseInt(this.empleado.nroDocumento);
    }
  }

  validarCorreo() {
    if (this.filtroEmail.test(this.empleado.correoElectronico)) {
      this.permitirActualizar = true;
    } else {
      this.permitirActualizar = false;
      this.empleado.correoElectronico = "";
    }
  }

  create(): void {
    if (this.estadoBoton == true) {
      if (this.permitirActualizar == true) {
        if (
          this.empleado.extension == null ||
          this.empleado.extension == undefined
        ) {
          this.empleado.extension = "";
        }
        this.empleadoService
          .createEmpleado(this.empleado)
          .subscribe((response) => {
            this.close();
            this.buscar = "";
            this.getBuscarEmpleado("nombre", "*", "busqueda", 0, true);
            swal
              .fire({
                title: "Nuevo Registro",
                html: `<b>${response.empleado.nombres}</b> : ${response.mensaje}`,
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

  update(): void {
    if (this.permitirActualizar == true) {
      this.empleadoService
        .updateEmpleado(this.empleado)
        .subscribe((response) => {
          this.close();
          this.buscar = "";
          this.getBuscarEmpleado("nombre", "*", "busqueda", 0, true);
          swal.fire(
            "Actualizacion",
            `<b>${response.empleado.nombres}</b> : ${response.mensaje}`,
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

  modalSubir(empleado, modalSubir) {
    this.ngModal.open(modalSubir, this.modalOptions);
    this.empleado = empleado;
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

  close(): void {
    this.ngModal.dismissAll();
  }
}