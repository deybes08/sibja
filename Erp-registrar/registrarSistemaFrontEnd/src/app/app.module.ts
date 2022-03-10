// Core Module
import { Router, NavigationEnd, ActivatedRoute } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { BrowserModule, Title } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatInputModule, MatNativeDateModule, MatSortModule, MatTableModule, MAT_DATE_LOCALE } from '@angular/material';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';

import * as global from './config/globals';

// Main Component
import { AppComponent } from './app.component';
import { HeaderComponent } from './components/header/header.component';
import { SidebarComponent } from './components/sidebar/sidebar.component';
import { SidebarRightComponent } from './components/sidebar-right/sidebar-right.component';
import { TopMenuComponent } from './components/top-menu/top-menu.component';
import { FooterComponent } from './components/footer/footer.component';
import { PanelComponent } from './components/panel/panel.component';
import { FloatSubMenuComponent } from './components/float-sub-menu/float-sub-menu.component';
import { SafePipe } from './safe.pipe';
import { PaginadorComponent } from './components/paginador/paginador.component';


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
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { MenuComponent } from './pages/views/menu/menu.component';
import { SubmenuComponent } from './pages/views/submenu/submenu.component';
import { RolComponent } from './pages/views/rol/rol.component';
import { ChatComponent } from './pages/views/chat/chat.component';
import { PersonaComponent } from './pages/views/persona/persona.component';
import { SistemaComponent } from './pages/views/sistema/sistema.component';
import { PermisoComponent } from './pages/views/permiso/permiso.component';
import { DatospruebaComponent } from './pages/views/datosPostulante/datosprueba.component';
import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { PaginatorComponent } from './pages/views/paginator/paginator.component';
import { GestionComponent } from './pages/views/gestion/gestion.component';
import { DepartamentoComponent } from './pages/views/departamento/departamento.component';
import { ProvinciaComponent } from './pages/views/provincia/provincia.component';
import { MunicipioComponent } from './pages/views/municipio/municipio.component';
import { CentroSaludComponent } from './pages/views/centro-salud/centro-salud.component';
import { RedSaludComponent } from './pages/views/red-salud/red-salud.component';
import { AsignacionRedsaludCentrosaludComponent } from './pages/views/asignacion-redsalud-centrosalud/asignacion-redsalud-centrosalud.component';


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
    PaginadorComponent,
    HomeComponent,   
    UsuarioComponent,
    PerfilusuarioComponent,
    MenuComponent,
    SubmenuComponent,
    RolComponent,
    ChatComponent,   
    PersonaComponent,
    SistemaComponent,
    PermisoComponent,
    DatospruebaComponent,
    EntidadComponent,
    PaginatorComponent,
    SafePipe,
    GestionComponent,
    DepartamentoComponent,
    ProvinciaComponent,
    MunicipioComponent,
    CentroSaludComponent,
    RedSaludComponent,
    AsignacionRedsaludCentrosaludComponent,
    
  ],
  imports: [
    AppRoutingModule,
    BrowserAnimationsModule,
    BrowserModule,
    FormsModule,
    LoadingBarRouterModule,
    MatSortModule,
    MatTableModule,
    MatDatepickerModule,
    MatNativeDateModule, 
    MatMomentDateModule,
    MatInputModule,
    NgbModule,
    NgxDatatableModule,
    Ng2TableModule,
    PerfectScrollbarModule,
    ReactiveFormsModule,
    SweetAlert2Module.forRoot(),
    TrendModule,
    //http
    HttpClientModule,
    //camara
    WebcamModule,
    //ngwizard
    NgWizardModule.forRoot(ngWizardConfig)
  ],
  providers: [
    Title, 
    {provide: MAT_DATE_LOCALE, useValue: 'es-BO'},
    {provide: PERFECT_SCROLLBAR_CONFIG,
    useValue: DEFAULT_PERFECT_SCROLLBAR_CONFIG},
    {provide: LocationStrategy, useClass: HashLocationStrategy},
    
    {provide: HTTP_INTERCEPTORS,useClass:TokenInterceptor,multi:true},
    {provide: HTTP_INTERCEPTORS,useClass:AuthInterceptor,multi:true},
    
  ],
  bootstrap: [AppComponent]
})

export class AppModule {
  constructor(private router: Router, private titleService: Title, private route: ActivatedRoute) {
    router.events.subscribe((e) => {
      if (e instanceof NavigationEnd) {
        var title = 'Ministerio de presidencia | ' + this.route.snapshot.firstChild.data['title'];
        this.titleService.setTitle(title);
      }
    });
  }
}
