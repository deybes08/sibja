import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/Municipio';
import { Provincia } from '../../../entities/Provincia';
import { PuntoDistribucionSedem } from '../../../entities/PuntoDistribucionSedem';
import { DepartamentoService } from '../departamento/departamento.service';
import { MunicipioService } from '../municipio/municipio.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { PuntoDistribucionService } from './punto-distribucion.service';
import swal from 'sweetalert2';
import { TipoPuntoDistribucion } from '../../../entities/tipo-punto-distribucion';
import { TipoPuntoDistribucionService } from '../tipo-punto-distribucion/tipo-punto-distribucion.service';
import { SucursalSedemService } from '../sucursal-sedem/sucursal-sedem.service';
import { RespuestaSedem } from '../../../entitiesSecondary/respuestaSedem';
import { SucursalSedem } from '../../../entities/SucursalSedem';

@Component({
  selector: 'app-punto-distribucion',
  templateUrl: './punto-distribucion.component.html'
})
export class PuntoDistribucionComponent implements OnInit {

  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  puntosDistribucionSedem: PuntoDistribucionSedem[];
  puntoDistribucionSedem: PuntoDistribucionSedem;
  tipoPuntoDistribuciones: TipoPuntoDistribucion[];
  tipoPuntoDistribucion: TipoPuntoDistribucion;
  
  tituloPanel: string = 'PUNTOS DE DISTRIBUCION';
  verComboProvincia: Boolean = true;
  verComboMunicipio: Boolean = true;
  verBotonSedem: Boolean = true;
  total: number = 0;
  modalOptions: NgbModalOptions;
  titulo: string;
  nuevo: boolean = false;
  respuestaSedem: RespuestaSedem;
  sucursalSedems: SucursalSedem[];
  mensajeCompletado: string = '';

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

  constructor(
    private puntoDistribucionService: PuntoDistribucionService,
    private departamentoService: DepartamentoService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
    private tipoPuntoDistribucionService: TipoPuntoDistribucionService,
    private sucursalSedemService: SucursalSedemService,
    private ngModal:NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {

    this.getAllDepartamentosActivos();
    this.getTipoPuntoDistribuciones();
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllProvinciasByDepartamentoActivos() {
    this.validar('DEPARTAMENTO');
    
    this.provinciaService.getAllProvinciasActivos(this.departamento)
    .subscribe((response) => {
      this.provincias = response;

      if( this.provincias.length > 0 ){ 
        this.verComboProvincia = false;
      }
    });
  }

  getAllMunicipiosByProvinciasActivos() {
    this.validar('PROVINCIA');

    this.municipioService.getAllMunicipiosActivos(this.provincia)
    .subscribe((response) => {
      this.municipios = response;

      if( this.municipios.length > 0 ){
        this.verComboMunicipio = false;
      }
    });
  }

  validar(valor) {
    
    if( valor == 'DEPARTAMENTO' ) {
      this.puntosDistribucionSedem = [];
      this.provincias = [];
      this.municipios = [];
      this.provincia = undefined;
      this.municipio = undefined;
    }

    if( valor == 'PROVINCIA' ) {
      this.puntosDistribucionSedem = [];
      this.municipios = [];
      this.municipio = undefined;
    }
  }

  getPuntosDistribucionByMunicipio() {
    this.puntoDistribucionService.getPuntoDistribucionByMunicipio(
      this.pagina,
      this.municipio
    )
    .pipe(
      tap(response => {
        (response.content as PuntoDistribucionSedem[]).forEach(puntosDistribucion => {});
      })
    ).subscribe( response => {
      this.puntosDistribucionSedem = response.content as PuntoDistribucionSedem[];
      
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    })
  }

  amPuntoDistribucion(puntoDistribucionSedem, am){
    this.ngModal.open(am, this.modalOptions);    
    if (puntoDistribucionSedem !== undefined) {      
      this.titulo = `Edicion de Registro`;
      this.puntoDistribucionSedem = puntoDistribucionSedem;
      this.nuevo = false;
    } else {
      this.titulo = `Nuevo Registro`;
      this.puntoDistribucionSedem = new PuntoDistribucionSedem();
      this.nuevo = true;
    }
  }

  create(): void {
    this.puntoDistribucionSedem.estado = true;
    this.puntoDistribucionSedem.municipio = this.municipio;
    this.puntoDistribucionService.createPuntoDistribucion(this.puntoDistribucionSedem)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Nuevo Piso', `<b>${response.puntoDistribucionSedem.nombre}</b> : ${response.mensaje}`, 'success');
      this.getPuntosDistribucionByMunicipio();
    });
  }

  update(): void {  
    this.puntoDistribucionService.updatePuntoDistribucion(this.puntoDistribucionSedem)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Piso', `<b>${response.puntoDistribucionSedem.nombre}</b> : ${response.mensaje}`, 'success');
      this.getPuntosDistribucionByMunicipio();
    });
  }

  getTipoPuntoDistribuciones() {
    this.tipoPuntoDistribucionService.getAllTipoPuntoDistribucion()
    .subscribe((response) => {
      this.tipoPuntoDistribuciones = response;
    });
  }

  darAlta(puntoDistribucion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        puntoDistribucion.estado = true;
        this.puntoDistribucionService.updatePuntoDistribucion(puntoDistribucion)
        .subscribe((response) => {
          this.getPuntosDistribucionByMunicipio();
          swal.fire('Exitoso!', `<b>Se dio de alta:</b> ${response.mensaje}`, 'success');
        });
      }
    });
  }

  darBaja(puntoDistribucion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        puntoDistribucion.estado = false; 
        this.puntoDistribucionService.updatePuntoDistribucion(puntoDistribucion)
        .subscribe((response) => {
          this.getPuntosDistribucionByMunicipio();
          swal.fire('Exitoso!', `<b>Se dio de baja:</b> ${response.mensaje}`, 'success');
        });
      }
    });
  }

  compararTipoPuntoDistribucion(o1: TipoPuntoDistribucion, o2: TipoPuntoDistribucion): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoPuntoDistribucion === o2.idTipoPuntoDistribucion;
  }

  actualizarPuntosSedem(){
    this.verBotonSedem = false;

    this.sucursalSedemService.getConsultaSucursalSedem()
    .subscribe((response) => {
      this.respuestaSedem = response;
      this.sucursalSedems =[];
      var nro = 0;
      this.respuestaSedem.Object.forEach(element => {

        var sucursal = new SucursalSedem();
        sucursal.codDepto = element.Coddepto;
        sucursal.codMunicipio = element.Codmunicipio;
        sucursal.codProvincia = element.Codprovincia;
        sucursal.codigoPuntoDistribucion = element.Codigo;
        sucursal.departamento = element.Departamento;
        sucursal.direccion = element.Direccion;
        sucursal.estado = element.Estado;
        sucursal.idGenUbicacion = element.idGenUbicacion;
        sucursal.lat = element.lat;
        sucursal.lon = element.Lon;
        sucursal.municipio = element.Municipio;
        sucursal.nombre = element.Nombre;
        sucursal.provincia = element.Provincia;

        this.sucursalSedemService.getSucursalSedemPorCodigoPuntoDistribucion(sucursal.codigoPuntoDistribucion)
        .subscribe((response) => {

          if(response.mensaje != 'OK'){
            this.sucursalSedemService.createSucursalSedem(sucursal)
            .subscribe((response) => {
              sucursal = response.sucursalSedem;
              this.sucursalSedems.push(sucursal);
    
              var punto = new PuntoDistribucionSedem();
              punto.codigoPuntoDistribucion = sucursal.codigoPuntoDistribucion;
              punto.direccion = sucursal.direccion;
              punto.estado = sucursal.estado;
              punto.nombre = sucursal.nombre;
              punto.latitud = sucursal.lat;
              punto.longitud = sucursal.lon;
              punto.tipoPuntoDistribucion = this.tipoPuntoDistribuciones[0];
    
              this.municipioService.getMunicipioPorCodigo(element.Codmunicipio)
              .subscribe((response) => {
                punto.municipio = response;
      
                this.puntoDistribucionService.createPuntoDistribucion(punto)
                .subscribe((response) => {
                  punto = response;
                  
                  nro++;
                  if(this.respuestaSedem.Object.length == nro){
                    this.mensajeCompletado = 'COMPLETADO';
                    this.verBotonSedem = true;
                  }
                  else{
                    if(this.mensajeCompletado.length < 5){
                      this.mensajeCompletado = this.mensajeCompletado + '.';
                    }
                    else{
                      this.mensajeCompletado = '.';
                    }
                  }

                });
              });
    
            });

          }
          else{
            if(response.sucursalSedem.estado != sucursal.estado){
              sucursal = response.sucursalSedem;
              this.sucursalSedemService.updateSucursalSedem(sucursal)
              .subscribe((response) => {
                this.sucursalSedems.push(sucursal);

                var punto = new PuntoDistribucionSedem();
                punto.codigoPuntoDistribucion = sucursal.codigoPuntoDistribucion;
                punto.direccion = sucursal.direccion;
                punto.estado = sucursal.estado;
                punto.nombre = sucursal.nombre;
                punto.latitud = sucursal.lat;
                punto.longitud = sucursal.lon;
                punto.tipoPuntoDistribucion = this.tipoPuntoDistribuciones[0];

                this.puntoDistribucionService.updatePuntoDistribucionPorCodigo(punto)
                .subscribe((response) => {
                  punto = response.puntoDistribucion;

                  nro++;
                  if(this.respuestaSedem.Object.length == nro){
                    this.mensajeCompletado = 'COMPLETADO';
                    this.verBotonSedem = true;
                  }
                  else{
                    if(this.mensajeCompletado.length < 5){
                      this.mensajeCompletado = this.mensajeCompletado + '.';
                    }
                    else{
                      this.mensajeCompletado = '.';
                    }
                  }

                });

              });
            }
            else{
              sucursal = response.sucursalSedem;
              console.log("sin cambios " + sucursal.codigoPuntoDistribucion);
              this.sucursalSedems.push(sucursal);
              nro++;
              if(this.respuestaSedem.Object.length == nro){
                this.mensajeCompletado = 'COMPLETADO';
                this.verBotonSedem = true;
              }
              else{
                if(this.mensajeCompletado.length < 5){
                  this.mensajeCompletado = this.mensajeCompletado + '.';
                }
                else{
                  this.mensajeCompletado = '.';
                }
              }
            }
            
          }
        });

      });

      swal.fire({
        title: 'Actualizar Registro',
        html:
        `<b>Se realiza la verificación, para la actualización de los Puntos de Distribución</b>`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      })
      .then((result) => {
        if (result.value) {
          
        }
      });

    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
