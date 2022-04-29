import { Component, OnInit } from '@angular/core';
import { Menu } from '../../../entities/menu';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { MenuService } from './menu.service';
import { ActivatedRoute } from '@angular/router';
import swal from 'sweetalert2';
import { Sistema } from '../../../entities/sistema';
import { SistemaService } from '../sistema/sistema.service';

@Component({
  selector: 'app-menu',
  templateUrl: './menu.component.html'
})
export class MenuComponent implements OnInit {

  dmenus: Menu[];
  dmenu: Menu;
  sistemas: Sistema[];
  sistema: Sistema;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: string;
  nuevo: Boolean;
  tituloPanel: string = "MENUS";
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

  constructor(private menuService: MenuService, private ngModal: NgbModal, private activateRoute: ActivatedRoute,
    private sistemaService: SistemaService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllSistema();
    this.estadoBoton = true;
  }

  getAllMenuSistema(sistema) {
    this.menuService.getListaMenuBySistema(sistema)
    .subscribe((response) => {
      this.dmenus = response;
      this.total = this.dmenus.length;
    });
  }

  getAllSistema() {
    this.sistemaService.getAllSistemaActivos()
    .subscribe((response) => {
      this.sistemas = response;
    });
  }

  getAllMenu() {
    this.menuService.getAll()
    .subscribe((response) => {
      this.dmenus = response;
    });
  }

  delete(menu) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
    .then((result) => {
      if (result.value) {
        this.menuService.deleteMenu(menu.idmenu)
        .subscribe((response) => {
          this.dmenus = this.dmenus.filter(dat => dat !== menu);
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  amMenu (menu, am) {
    this.ngModal.open(am, this.modalOptions);
    if (menu !== undefined) {
      this.titulo = 'Edición De Registro';
      this.dmenu = menu;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.dmenu = new Menu();
      this.nuevo = true;
    }
  }

  create(sistema): void {
    if (this.estadoBoton == true){
      this.estadoBoton = false;
      this.dmenu.caret = true;
      this.dmenu.sistema = sistema;
      this.dmenu.estado = true;
      this.menuService.createMenu(this.dmenu)
      .subscribe((response) => {
        this.close();
        this.getAllMenuSistema(sistema);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.menu.title}</b>: Se ha creado correctamente en la Base de Datos`,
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

  update(sistema): void {
    this.menuService.updateMenu(this.dmenu)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getAllMenuSistema(sistema);
      swal.fire('Actualización', `<b>${response.menu.title}</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(menu) {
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
        menu.estado = false;
        this.menuService.updateMenu(menu)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success')
          this.getAllMenuSistema(this.sistema)
        })
      }
    });
  }

  habilitar(menu) {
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
        menu.estado = true;
        this.menuService.updateMenu(menu)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllMenuSistema(this.sistema);
        })
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
