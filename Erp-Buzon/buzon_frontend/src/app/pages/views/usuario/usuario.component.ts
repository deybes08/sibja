import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { UsuarioService } from './usuario.service';

@Component({
  selector: 'app-usuario',
  templateUrl: './usuario.component.html',
  styles: []
})
export class UsuarioComponent implements OnInit {

  titulo: String;
  nuevo: Boolean = false;
  modalOptions: NgbModalOptions;

  constructor(private ngModal: NgbModal,private usuarioService: UsuarioService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      size: 'lg',
      keyboard: false
    }
  }

  ngOnInit() {
  }

}
