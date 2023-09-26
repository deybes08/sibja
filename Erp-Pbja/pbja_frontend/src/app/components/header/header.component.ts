import { Component, EventEmitter, Input, OnDestroy, Output, Renderer2 } from '@angular/core';
import { Router } from '@angular/router';
import { environment } from '../../../environments/environment';
import pageSettings from '../../config/page-settings';
import { LoginService } from '../../pages/views/login/login.service';
import { descripcionSistema } from '../../config/constantes';
import swal from 'sweetalert2';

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
	firmaHabilitada:number;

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
		this.cliente = descripcionSistema;
		this.firmaHabilitada = Number(localStorage.getItem('x-fd-bja'));
	}

	logout(): void {
		this.loginService.logout();
	}

	habilitarFirmaDigital(){
		if(this.firmaHabilitada==0){
			this.firmaHabilitada = 1;
			swal.fire(`<i class="fa fa-pen-nib"></i> <span> Firma Digital Activada</span>`, 
					  `Debe tener un <strong>token vigente</strong> y el software <strong>Jacobitus</strong> instalado en su equipo.`, 'success')
		}else{
			this.firmaHabilitada = 0;
			swal.fire('<i class="fa fa-pen-nib"></i> <span> Firma Digital Desactivada</span>', ``, 'warning')
		}
		localStorage.setItem('x-fd-bja', this.firmaHabilitada.toString());
		//location.reload();
		console.log(this.router.url);
		this.router.navigateByUrl(this.router.url, { skipLocationChange: true }).then(() => {
			this.router.navigate([this.router.url]);
		}); 
		
	}
}
