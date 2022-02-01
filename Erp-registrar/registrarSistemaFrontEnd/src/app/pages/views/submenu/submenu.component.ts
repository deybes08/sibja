import { Component, OnInit } from '@angular/core';
import { SubMenu } from '../../../entities/submenu';
import { Menu } from '../../../entities/menu';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { MenuService } from '../menu/menu.service';
import { SistemaService } from '../sistema/sistema.service';
import { Sistema } from '../../../entities/sistema';
import { ThrowStmt } from '@angular/compiler';

@Component({
  selector: 'app-submenu',
  templateUrl: './submenu.component.html'
})
export class SubmenuComponent implements OnInit {

  dsubmenu: SubMenu = new SubMenu();
  dmenus: Menu[];
  dmenu: Menu = new Menu();
  sistemas: Sistema[];
  sistema: Sistema;

  total: number;
  modalOptions: NgbModalOptions;
  titulo: string;
  nuevo: Boolean;
  tituloPanel: String = "SUB-MENUS";

  iconos = [{id: 'fas fa-newspaper', label: 'Periodico'}, {id: 'fas fa-neuter', label: 'neuter'},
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

  constructor(private ngModal: NgbModal,private menuService: MenuService, private sistemaService: SistemaService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
   }

  ngOnInit() {
    this.getAllSistema();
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

  getAllMenuSistema(sistema) {
    this.dmenus = null;
    this.menuService.getAllMenuActivosBySistema(sistema)
    .subscribe((response) => {
      this.dmenus = response;
      this.total = this.dmenus.length;
    });
  }

  delete(submenu) {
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

      }
    });
  }

  deshabilitar(submenu) {
    this.dsubmenu = submenu;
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
        this.dsubmenu.estado = false;
        let indi = this.dmenu.submenu.indexOf(this.dsubmenu);
        this.dmenu.submenu.splice(indi,1);
        this.dmenu.submenu.push(this.dsubmenu);
        this.menuService.updateMenu(this.dmenu)
        .subscribe((response) => {
          this.ngModal.dismissAll();
          swal.fire('Actualizacion', `<b>${this.dsubmenu.title}</b> : ${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(submenu) {
    this.dsubmenu = submenu;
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
        this.dsubmenu.estado = true;
        let indi = this.dmenu.submenu.indexOf(this.dsubmenu);
        this.dmenu.submenu.splice(indi,1);
        this.dmenu.submenu.push(this.dsubmenu);
        this.menuService.updateMenu(this.dmenu)
        .subscribe((response) => {
          this.ngModal.dismissAll();
          swal.fire('Actualizacion', `<b>${this.dsubmenu.title}</b> : ${response.mensaje}`, 'success');
        });
      }
    });
  }

  amSubmenu(submenu, am) {
    this.ngModal.open(am, this.modalOptions);
    if (submenu !== undefined) {
      this.titulo = 'Edición De Registro';
      this.dsubmenu = submenu;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.dsubmenu = new SubMenu();
      this.nuevo = true;
    }
  }

  create(): void {
    this.dsubmenu.estado = true;
    this.dmenu.submenu.push(this.dsubmenu);
    this.menuService.updateMenu(this.dmenu)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      
      swal.fire('Nuevo Registro', `<b>${this.dsubmenu.title}</b> : ${response.mensaje}`, 'success');
    });
  }

  update(): void {
    let indi = this.dmenu.submenu.indexOf(this.dsubmenu);
    this.dmenu.submenu.splice(indi,1);
    this.dmenu.submenu.push(this.dsubmenu);
    this.menuService.updateMenu(this.dmenu)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Actualizacion', `<b>${this.dsubmenu.title}</b> : ${response.mensaje}`, 'success');
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
