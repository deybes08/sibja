import { Component, EventEmitter, Input, OnDestroy, Output, Renderer2 } from '@angular/core';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import pageSettings from '../../config/page-settings';
import { LoginService } from '../../pages/views/login/login.service';
import { siglaSistema } from '../../config/constantes';
@Component({
	selector: 'header',
	templateUrl: './header.component.html'
})
export class HeaderComponent implements OnDestroy {
	@Input() pageSidebarTwo;
	@Output() toggleSidebarRightCollapsed = new EventEmitter<boolean>();
	@Output() toggleMobileSidebar = new EventEmitter<boolean>();
	@Output() toggleMobileRightSidebar = new EventEmitter<boolean>();
	pageSettings = pageSettings;
	cliente:string;
	
	mobileSidebarToggle() {
		this.toggleMobileSidebar.emit(true);
	}
	mobileRightSidebarToggle() {
		this.toggleMobileRightSidebar.emit(true);
	}
	toggleSidebarRight() {
		this.toggleSidebarRightCollapsed.emit(true);
	}

	mobileTopMenuToggle() {
		this.pageSettings.pageMobileTopMenuToggled = !this.pageSettings.pageMobileTopMenuToggled;
	}

	mobileMegaMenuToggle() {
		this.pageSettings.pageMobileMegaMenuToggled = !this.pageSettings.pageMobileMegaMenuToggled;
	}

	ngOnDestroy() {
		this.pageSettings.pageMobileTopMenuToggled = false;
		this.pageSettings.pageMobileMegaMenuToggled = false;
	}

	host_rrhh = `${environment.host_rrhh}/api/uploads/img/${this.loginService.usuario.persona.foto}`;
	entorno = environment.entorno;
	recurso = environment.recurso;
		
	constructor(private renderer: Renderer2, public loginService: LoginService, private router: Router) {

	}

	ngOnInit() {
		let ncliente = siglaSistema;
		this.cliente = ncliente.substring(4,ncliente.length);
	}

	logout(): void {
		this.loginService.logout();
	}
}
