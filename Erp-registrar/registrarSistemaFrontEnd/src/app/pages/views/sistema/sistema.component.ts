import { Component, OnInit } from '@angular/core';
import { Sistema } from '../../../entities/sistema';
import { SistemaService } from './sistema.service';
import swal from 'sweetalert2';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { TokenizeResult } from '@angular/compiler/src/ml_parser/lexer';

@Component({
  selector: 'app-sistema',
  templateUrl: './sistema.component.html',
  styles: []
})
export class SistemaComponent implements OnInit {

  dsistema: Sistema;
  dsistemas: Sistema[];
  total: number = 0;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;
  tituloPanel: String = "SISTEMAS";
  estadoBoton: boolean;

  iconomenu = [{id: 'fas fa-newspaper', label: 'Periodico'}, {id: 'fas fa-neuter', label: 'neuter'},
  {id: 'fas fa-address-book', label: 'address-book'}, {id: 'fas fa-hospital', label: 'hospital'},
  {id: 'fas fa-address-book', label: 'address-book'}, {id: 'fas fa-address-card', label: 'address-card'},
  {id: 'fas fa-adjust', label: 'adjust'}, {id: 'fas fa-briefcase', label: 'briefcase'},
  {id: 'fas fa-cloud', label: 'cloud'}, {id: 'fas fa-database', label: 'database'},
  {id: 'fas fa-desktop', label: 'desktop'}, {id: 'fas fa-dot-circle', label: 'dot-circle'},
  {id: 'fas fa-eject', label: 'eject'}, {id: 'fas fa-coffee', label: 'coffee'},
  {id: 'fas fa-industry', label: 'industry'}, {id: 'fas fa-laptop', label: 'laptop'},
  {id: 'fas fa-hourglass-half', label: 'hourglass-half'}, {id: 'fas fa-cogs', label: 'cogs'},
  {id: 'fas fa-cog', label: 'cog'}, {id: 'fas fa-suitcase', label: 'suitcase'},
  {id: 'fas fa-th-large', label: 'th-large'}, {id: 'fas fa-university', label: 'university'},
  {id: 'fas fa-unlock', label: 'unlock'}, {id: 'fas fa-hdd', label: 'hdd'},
  {id: 'fas fa-user', label: 'user'}, {id: 'fas fa-users', label: 'users'}
  ];

  constructor(private sistemaService: SistemaService, private ngModal: NgbModal) { 
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      size:'lg',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getall();
    this.estadoBoton=true;
  }

  getall() {
    this.sistemaService.getAllSistema()
      .subscribe((response) => {
        this.dsistemas = response;
        this.total = response.length;
      })
  }

  sacarSigla(nombreSistema) {
    let palabras = nombreSistema.split(" ");
    console.log(palabras.length);
    this.dsistema.sigla = palabras[0].charAt(0);
    for (var i = 1; i < palabras.length; i++) {
      this.dsistema.sigla = this.dsistema.sigla + palabras[i].charAt(0);
   }
  }

  delete(sistema) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
      .then((result) => {
        if (result.value) {
          this.sistemaService.deleteSistema(sistema.idsistema)
            .subscribe((response) => {
              this.dsistemas = this.dsistemas.filter(dat => dat !== sistema);
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  deshabilitar(sistema) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De dar de Baja!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar Baja!'
    })
    .then((result) => {
      if (result.value) {
        sistema.activo = false;
        this.sistemaService.updateSistema(sistema)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success')
          this.getall();
        })
      }
    });
  }

  habilitar(sistema) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        sistema.activo = true;
        this.sistemaService.updateSistema(sistema)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getall();
        })
      }
    });
  }

  amSistema(sistema,am){
    this.ngModal.open(am,this.modalOptions);

    if(sistema !== undefined){
      this.titulo='Edicion de Sistema';
      this.dsistema = sistema;
      this.nuevo = false;
    }else{
      this.titulo='Nuevo Sistema';
      this.dsistema = new Sistema();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true){
      this.estadoBoton = false;
      this.dsistema.activo = true;
      this.sistemaService.createSistema(this.dsistema)
      .subscribe((response) => {
        this.close();
        this.getall();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.sistema.nombre}</b>: Se ha creado correctamente en la Base de Datos`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });

      });
    }
    
  }

  update(): void {
    this.sistemaService.updateSistema(this.dsistema)
    .subscribe((response) => {
      this.getall();
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Sistema', `<b>${response.sistema.nombre}</b> : ${response.mensaje}`, 'success');
    });
  }

  close() {
    this.ngModal.dismissAll();
  }

}
