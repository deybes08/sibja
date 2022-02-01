// Core Module
import { Router, NavigationEnd, ActivatedRoute } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { BrowserModule, Title } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import * as global from './config/globals';
import { MatMomentDateModule} from '@angular/material-moment-adapter';
import { MatDatepickerModule, MatInputModule, MatNativeDateModule, MatSortModule, MatTableModule, MAT_DATE_LOCALE } from '@angular/material';
import {MatAutocompleteModule} from '@angular/material/autocomplete'; 

// Main Component
import { AppComponent } from './app.component';
import { HeaderComponent } from './components/header/header.component';
import { SidebarComponent } from './components/sidebar/sidebar.component';
import { SidebarRightComponent } from './components/sidebar-right/sidebar-right.component';
import { TopMenuComponent } from './components/top-menu/top-menu.component';
import { FooterComponent } from './components/footer/footer.component';
import { PanelComponent } from './components/panel/panel.component';
import { FloatSubMenuComponent } from './components/float-sub-menu/float-sub-menu.component';

// Component Module
import { LoadingBarRouterModule } from '@ngx-loading-bar/router';

import { NgxDatatableModule } from '@swimlane/ngx-datatable';
import { TrendModule } from 'ngx-trend';


import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { Ng2TableModule } from 'ngx-datatable/ng2-table';

import { PerfectScrollbarModule } from 'ngx-perfect-scrollbar';
import { PERFECT_SCROLLBAR_CONFIG } from 'ngx-perfect-scrollbar';
import { PerfectScrollbarConfigInterface } from 'ngx-perfect-scrollbar';
import { HashLocationStrategy, LocationStrategy } from '@angular/common';
const DEFAULT_PERFECT_SCROLLBAR_CONFIG: PerfectScrollbarConfigInterface = {
  suppressScrollX: true
};

// http
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
//camara
import { WebcamModule } from 'ngx-webcam';
//ngwizard
import { NgWizardModule, NgWizardConfig, THEME } from 'ng-wizard';
const ngWizardConfig: NgWizardConfig = {
  theme: THEME.default
};

// Pages
import { HomeComponent }  from './pages/views/home/home.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { DireccionesAdministrativasComponent } from './pages/views/direcciones_administrativas/direcciones-administrativas.component';
import { UnidadorganizacionalComponent } from './pages/views/unidad_organizacional/unidadorganizacional.component';
import { CargoComponent } from './pages/views/cargo/cargo.component';
import { PuestoComponent } from './pages/views/puesto/puesto.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { OrganigramaComponent } from './pages/views/organigrama/organigrama.component';
import { NivelOrganizacionalComponent } from './pages/views/nivel_organizacional/nivel-organizacional.component';
import { PaginadorComponent } from './components/paginador/paginador.component';
import { OrganigramaDetalleComponent } from './pages/views/organigrama_detalle/organigrama-detalle.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { EscalasalarialComponent } from './pages/views/escalasalarial/escalasalarial.component';
import { FuentefinanciamientoComponent } from './pages/views/fuentefinanciamiento/fuentefinanciamiento.component';
import { CategoriaComponent } from './pages/views/categoria/categoria.component';
import { OrganofinanciadorComponent } from './pages/views/organofinanciador/organofinanciador.component';
import { DetalleescalasalarialComponent } from './pages/views/detalleescalasalarial/detalleescalasalarial.component';

@NgModule({
  declarations: [
    AppComponent,
    HeaderComponent,
    SidebarComponent,
    SidebarRightComponent,
    TopMenuComponent,
    FooterComponent,
    PanelComponent,
    FloatSubMenuComponent,
    

    HomeComponent,   
  /*  MenuComponent,
    SubmenuComponent,
    RolComponent,  
    PersonaComponent,
    SistemaComponent,
    PermisoComponent,*/
    EntidadComponent, 
    DireccionesAdministrativasComponent, 
    UnidadorganizacionalComponent, 
    CargoComponent, 
    PuestoComponent,
    PerfilusuarioComponent,
    OrganigramaComponent,    
    NivelOrganizacionalComponent,
    PaginadorComponent,
    OrganigramaDetalleComponent,
    UsuarioComponent,
    EscalasalarialComponent,
    FuentefinanciamientoComponent,
    CategoriaComponent,
    OrganofinanciadorComponent,
    DetalleescalasalarialComponent
  ],
  imports: [
    AppRoutingModule,
    BrowserAnimationsModule,
    BrowserModule,
    FormsModule,
    LoadingBarRouterModule,
    MatSortModule,
    MatTableModule,
    NgbModule,
    NgxDatatableModule,
    Ng2TableModule,
    PerfectScrollbarModule,
    ReactiveFormsModule,
    SweetAlert2Module.forRoot(),
    TrendModule,    
    HttpClientModule,    
    WebcamModule,    
    NgWizardModule.forRoot(ngWizardConfig),
    MatDatepickerModule,
    MatNativeDateModule, 
    MatMomentDateModule,
    MatInputModule,
    MatAutocompleteModule
  ],
  providers: [
    Title, 
    {provide: MAT_DATE_LOCALE, useValue: 'es-BO'},
    {provide: PERFECT_SCROLLBAR_CONFIG,
    useValue: DEFAULT_PERFECT_SCROLLBAR_CONFIG},
    {provide: LocationStrategy, useClass: HashLocationStrategy},
    
    {provide: HTTP_INTERCEPTORS,useClass:TokenInterceptor,multi:true},
    {provide: HTTP_INTERCEPTORS,useClass:AuthInterceptor,multi:true},
    {provide: MAT_DATE_LOCALE, useValue:'es-BO'},
  ],
  bootstrap: [AppComponent]
})

export class AppModule {
  constructor(private router: Router, private titleService: Title, private route: ActivatedRoute) {
    router.events.subscribe((e) => {
      if (e instanceof NavigationEnd) {
        var title = 'MIN-PRESIDENCIA | ' + this.route.snapshot.firstChild.data['title'];
        this.titleService.setTitle(title);
      }
    });
  }
}
