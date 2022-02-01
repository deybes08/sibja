import { Component, OnInit } from '@angular/core';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { SistemaService } from '../sistema/sistema.service';
import { Rol } from '../../../entities/rol';
import { Sistema } from '../../../entities/sistema';
import { PermisoService } from '../permiso/permiso.service';
import { Permiso } from '../../../entities/permiso';
import { RolService } from './rol.service';
import { MenuService } from '../menu/menu.service';
import { Menu } from '../../../entities/menu';
import { SubMenu } from '../../../entities/submenu';
import { SubmenuService } from '../submenu/submenu.service';
import { compareAsc } from 'date-fns';

@Component({
  selector: 'app-rol',
  templateUrl: './rol.component.html'
})
export class RolComponent implements OnInit {
  drol: Rol = new Rol();
  roles: Rol[];
  dsistemas: Sistema[];
  dsistema: Sistema = new Sistema();

  total: number;
  modalOptions: NgbModalOptions;
  modalOptionsRolSubmenu: NgbModalOptions;
  titulo: string;
  nuevo: Boolean;
  tituloPanel: String = "ROLES";
  nombreRol: string;

  dmenus: Menu[];
  dmenu: Menu;
  dsubmenusAsignado: SubMenu[];
  dsubmenusNoAsignado: SubMenu[];
  subMenu: SubMenu;
  dsubmenu = new SubMenu();

  constructor(private ngModal: NgbModal,private sistemaService: SistemaService, private rolService: RolService,
    private menuService: MenuService, private submenuService: SubmenuService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

    this.modalOptionsRolSubmenu = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
   }

  ngOnInit() {
    this.getAllSistema();
  }

  getAllMenuSistema(sistema) {
    this.menuService.getListaMenuBySistema(sistema)
    .subscribe((response) => {
      this.dmenus = response;
      this.total = this.dmenus.length;
    });
  }

  getAllSistema() {
    this.sistemaService.getAllSistema()
    .subscribe((response) => {
      this.dsistemas = response;
    });
  }

  getListaMenu() {
    this.menuService.getAll()
    .subscribe((response) => {
      this.dmenus = response;
    });
  }

  delete(rol) {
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
        rol.estado = false;
        this.rolService.updateRol(rol)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success')
        })
      }
    });
  }

  habilitar(rol) {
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
        rol.estado = true;
        this.rolService.updateRol(rol)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
        })
      }
    });
  }

  amRol(rol, am) {
    this.ngModal.open(am, this.modalOptions);
    let saludoArray=[];
    let ultima;
    if (rol !== undefined) {
      this.titulo = 'Edición De Registro';
      this.drol = rol;
      this.nuevo = false;
      saludoArray = rol.rol.split('_'),
      ultima      = saludoArray[saludoArray.length - 1]
      this.nombreRol =  ultima;
    } else {
      this.titulo = 'Nuevo Registro';
      this.drol = new Rol();
      this.nuevo = true;
      this.nombreRol = null;
    }
  }

  create(): void {
    this.drol.estado = true;
    this.dsistema.rols.push(this.drol);
    this.sistemaService.updateSistema(this.dsistema)
    .subscribe((response) => {
      this.dsistemas = [];
      this.dsistema.rols = [];
      this.getAllSistema();
      this.ngModal.dismissAll();
      
      swal.fire('Nuevo Registro', `<b>${this.drol.rol}</b> : ${response.mensaje}`, 'success');
    });
  }

  update(): void {
    let indi = this.dsistema.rols.indexOf(this.drol);
    this.dsistema.rols.splice(indi,1);
    this.dsistema.rols.push(this.drol);
      this.sistemaService.updateSistema(this.dsistema)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        swal.fire('Actualizacion', `<b>${this.drol.rol}</b> : ${response.mensaje}`, 'success');
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
///asignacion de rol menu
  amRolSubmenu(rol, rolmenu, sistema) {
    this.ngModal.open(rolmenu, this.modalOptionsRolSubmenu);
    this.titulo = 'Permisos a Rol: (' + rol.rol + ')';
    this.drol = rol;
    this.dmenus=[];
    this.getAllMenuSistema(sistema);
    this.dsubmenusAsignado=[];
    this.dsubmenusNoAsignado=[];
  }

  cargarSubMenus() {
    this.getSubMenuSinAsignar();
    this.getSubMenuAsignados();
  }

  getSubMenuSinAsignar() {
    this.submenuService.getSubMenuNoAsignados(this.drol.idrol, this.dmenu.idmenu)
    .subscribe((response) => {
      this.dsubmenusNoAsignado = response;
    });
  }

  getSubMenuAsignados() {
    this.submenuService.getSubMenuAsignados(this.drol.idrol, this.dmenu.idmenu)
    .subscribe((response) => {
      this.dsubmenusAsignado = response;
      console.log(this.dsubmenusAsignado);
    });
  }

  asignarRolSubMenu(submenu):void{
      this.drol.subMenus.push(submenu);
      this.rolService.updateRol(this.drol)
      .subscribe((response)=>{
        swal.fire('Sub Menu Asignado Correctamente:', `${response.mensaje}`, 'success');
        this.cargarSubMenus();
      })
  }

  deepIndexOf(arr, obj) {
    return arr.findIndex(function (cur) {
      return Object.keys(obj).every(function (key) {
        return obj[key] === cur[key];
      });
    });
  }

  eliminarRolSubMenu(submenu):void{
    let index = 0;
    let indice = -1;

    this.drol.subMenus.forEach(function (value) {
      if(value.url == submenu.url){
        indice = index;
      }
      index++;
    });

    this.drol.subMenus.splice(indice,1);
    
    this.rolService.updateRol(this.drol)
    .subscribe((response)=>{
      swal.fire('Sub Menu Eliminado Correctamente:', `${response.mensaje}`, 'success');
      this.cargarSubMenus();
    })
  }

  contruirRol(nombreRol) {
    this.drol.rol = 'ROL_' + (this.dsistema.sigla + '_' + nombreRol).toUpperCase();
  }

  compararSistema(o1: Sistema, o2: Sistema): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined ? false : o1.idsistema === o2.idsistema;
  }
}
