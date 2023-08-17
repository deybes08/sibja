import { animate, state, style, transition, trigger } from '@angular/animations';
import { AfterViewChecked, Component, ElementRef, EventEmitter, HostListener, Input, Output, ViewChild } from '@angular/core';
import pageSettings from '../../config/page-settings';

import { Menu } from '../../entities/menu';
import { Usuario } from '../../entities/usuario';
import { CondicionlaboralService } from '../../pages/views/services/condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../../pages/views/services/empleado/empleado.service';
import { LoginService } from '../../pages/views/login/login.service';

import { SistemaService } from '../../pages/views/services/sistema/sistema.service';
import { MenuService } from '../../pages/views/services/menu/menu.service';

@Component({
  selector: 'sidebar',
  templateUrl: './sidebar.component.html',
  animations: [
    trigger('expandCollapse', [
      state('expand', style({ height: '*', overflow: 'hidden', display: 'block' })),
      state('collapse', style({ height: '0px', overflow: 'hidden', display: 'none' })),
      state('active', style({ height: '*', overflow: 'hidden', display: 'block' })),
      transition('expand <=> collapse', animate(100)),
      transition('active => collapse', animate(100))
    ])
  ],
  styleUrls: ['./sidebar.component.css']
})

export class SidebarComponent implements AfterViewChecked {
  navProfileState = 'collapse';
  @ViewChild('sidebarScrollbar', { static: false }) private sidebarScrollbar: ElementRef;
  @Output() toggleSidebarMinified = new EventEmitter<boolean>();
  @Output() hideMobileSidebar = new EventEmitter<boolean>();
  @Output() setPageFloatSubMenu = new EventEmitter();
  @Input() pageSidebarTransparent;
  @Input() pageSidebarMinified;

  //menus = pageMenus;
  menus: Menu[];
  pageSettings = pageSettings;
  pageFloatSubMenu;
  pageFloatSubMenuHide;
  pageFloatSubMenuHideTime = 250;
  pageFloatSubMenuTop;
  pageFloatSubMenuLeft = '60px';
  pageFloatSubMenuRight;
  pageFloatSubMenuBottom;
  pageFloatSubMenuArrowTop;
  pageFloatSubMenuArrowBottom;
  pageFloatSubMenuLineTop;
  pageFloatSubMenuLineBottom;
  pageFloatSubMenuOffset;

  mobileMode;
  desktopMode;
  scrollTop;
  /*datos usuario*/
  doficina: String;
  dinfraestructura: String;
  dusuario: Usuario = new Usuario();
  dsistemas = [];
  dtipoPersonal:String;

  toggleNavProfile() {
    if (this.navProfileState == 'collapse') {
      this.navProfileState = 'expand';
    } else {
      this.navProfileState = 'collapse';
    }
  }

  toggleMinified() {
    this.toggleSidebarMinified.emit(true);
    this.navProfileState = 'collapse';
    this.scrollTop = 40;
  }

  calculateFloatSubMenuPosition() {
    var targetTop = this.pageFloatSubMenuOffset.top;
    var direction = document.body.style.direction;
    var windowHeight = window.innerHeight;

    setTimeout(() => {
      let targetElm = <HTMLElement>document.querySelector('.float-sub-menu-container');
      let targetSidebar = <HTMLElement>document.getElementById('sidebar');
      var targetHeight = targetElm.offsetHeight;
      this.pageFloatSubMenuRight = 'auto';
      this.pageFloatSubMenuLeft = (this.pageFloatSubMenuOffset.width + targetSidebar.offsetLeft) + 'px';

      if ((windowHeight - targetTop) > targetHeight) {
        this.pageFloatSubMenuTop = this.pageFloatSubMenuOffset.top + 'px';
        this.pageFloatSubMenuBottom = 'auto';
        this.pageFloatSubMenuArrowTop = '20px';
        this.pageFloatSubMenuArrowBottom = 'auto';
        this.pageFloatSubMenuLineTop = '20px';
        this.pageFloatSubMenuLineBottom = 'auto';
      } else {
        this.pageFloatSubMenuTop = 'auto';
        this.pageFloatSubMenuBottom = '0';

        var arrowBottom = (windowHeight - targetTop) - 21;
        this.pageFloatSubMenuArrowTop = 'auto';
        this.pageFloatSubMenuArrowBottom = arrowBottom + 'px';
        this.pageFloatSubMenuLineTop = '20px';
        this.pageFloatSubMenuLineBottom = arrowBottom + 'px';
      }
    }, 0);
  }

  showPageFloatSubMenu(menu, e) {
    if (this.pageSettings.pageSidebarMinified) {
      clearTimeout(this.pageFloatSubMenuHide);

      this.pageFloatSubMenu = menu;
      this.pageFloatSubMenuOffset = e.target.getBoundingClientRect();
      this.calculateFloatSubMenuPosition();
    }
  }

  hidePageFloatSubMenu() {
    this.pageFloatSubMenuHide = setTimeout(() => {
      this.pageFloatSubMenu = '';
    }, this.pageFloatSubMenuHideTime);
  }

  remainPageFloatSubMenu() {
    clearTimeout(this.pageFloatSubMenuHide);
  }

  expandCollapseSubmenu(currentMenu, allMenu, active) {
    for (let menu of allMenu) {
      if (menu != currentMenu) {
        menu.state = 'collapse';
      }
    }
    if (active.isActive) {
      currentMenu.state = (currentMenu.state && currentMenu.state == 'collapse') ? 'expand' : 'collapse';
    } else {
      currentMenu.state = (currentMenu.state && currentMenu.state == 'expand') ? 'collapse' : 'expand';
    }
  }

  @HostListener('document:click', ['$event'])
  clickout(event) {
    if (!this.eRef.nativeElement.contains(event.target)) {
      this.hideMobileSidebar.emit(true);
    }
  }

  @HostListener('scroll', ['$event'])
  onScroll(event) {
    this.scrollTop = (this.pageSettings.pageSidebarMinified) ? event.srcElement.scrollTop + 40 : 0;
    if (typeof (Storage) !== 'undefined') {
      localStorage.setItem('sidebarScroll', event.srcElement.scrollTop);
    }
  }

  @HostListener('window:resize', ['$event'])
  onResize(event) {
    if (window.innerWidth <= 767) {
      this.mobileMode = true;
      this.desktopMode = false;
    } else {
      this.mobileMode = false;
      this.desktopMode = true;
    }
  }

  ngAfterViewChecked() {
    if (typeof (Storage) !== 'undefined' && localStorage.sidebarScroll) {
      if (this.sidebarScrollbar && this.sidebarScrollbar.nativeElement) {
        this.sidebarScrollbar.nativeElement.scrollTop = localStorage.sidebarScroll;
      }
    }
  }

  constructor(private eRef: ElementRef, private menuService: MenuService, private loginService: LoginService, private empleadoService: EmpleadoService, private sistemaService: SistemaService,
    private condicionlaboralService : CondicionlaboralService) {
    if (window.innerWidth <= 767) {
      this.mobileMode = true;
      this.desktopMode = false;
    } else {
      this.mobileMode = false;
      this.desktopMode = true;
    }
  }

  ngOnInit(): void {
    this.getDetalleMenu();
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    console.log("usuario", this.dusuario);

    if(this.dusuario.tipoPersonal == null){
      console.log("no existe los datos ")
      //this.loginService.deleteCookie('usuario');
      this.getEmpleado();
    }

  }

  getDetalleMenu() {
    this.menuService.getDetalleMenu()
      .subscribe((response) => {
        this.menus = response;
      });
  }

  getEmpleado() {
    this.empleadoService.getEmpleado(this.dusuario.persona.idpersona).subscribe((response) => {
      this.getCondicionLaboral(response.filePersonal.idFilePersonal);
    })
  }

  getCondicionLaboral(idFilePersonal) {
    this.condicionlaboralService.getCondicionLaboral(idFilePersonal).subscribe((response) => {
      if(response.organigramaDetalle.cargos == undefined){
        this.dusuario.tipoPersonal = 'Administrativo';
        this.dusuario.oficina = response.oficina.descripcion;
        this.dusuario.infraestructura = response.oficina.piso.infraestructura.descripcion;
      }else{
        this.dusuario.tipoPersonal = 'Medico';
        this.dusuario.oficina = response.organigramaDetalle.cargos.descripcion;
        this.dusuario.infraestructura = response.organigramaDetalle.unidadorganizacional.descripcion;
      }
      this.getSistemasUsuario();
    })
  }

  getSistemasUsuario(){
    this.sistemaService.getAllSistemaByUsuario(this.dusuario.idusuario).subscribe((response) => {

      for (const [i,sist] of response.entries()) {
        this.dusuario.sistemas.push({idsistema:sist.idsistema,
          icono:sist.icono,
          nombre:sist.nombre.substring(7,sist.nombre.length),
          registeredRedirectUri:sist.registeredRedirectUri,
          sigla:sist.sigla})       

          if(i == (response.length - 1) ){
            console.log('termino')
            console.log('usuario completado', this.dusuario)
            document.cookie = 'usuario' + "=" + JSON.stringify(this.dusuario)+';path=/';
          }
      }

    })
  }
}