// Core Module
import { Router, NavigationEnd, ActivatedRoute } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { BrowserModule, Title } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatSortModule, MatTableModule } from '@angular/material';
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

// Component Module
import { LoadingBarRouterModule } from '@ngx-loading-bar/router';
import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { PerfectScrollbarModule } from 'ngx-perfect-scrollbar';
import { PERFECT_SCROLLBAR_CONFIG } from 'ngx-perfect-scrollbar';
import { PerfectScrollbarConfigInterface } from 'ngx-perfect-scrollbar';
import { HashLocationStrategy, LocationStrategy } from '@angular/common';
const DEFAULT_PERFECT_SCROLLBAR_CONFIG: PerfectScrollbarConfigInterface = {
  suppressScrollX: true
};

// http
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';

//componente de mapa
import { LeafletModule } from '@asymmetrik/ngx-leaflet';

// Pages
import { HomeComponent }  from './pages/views/home/home.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { MenuComponent } from './pages/views/menu/menu.component';
import { SubmenuComponent } from './pages/views/submenu/submenu.component';
import { RolComponent } from './pages/views/rol/rol.component';
import { PersonaComponent } from './pages/views/persona/persona.component';
import { SistemaComponent } from './pages/views/sistema/sistema.component';
import { PermisoComponent } from './pages/views/permiso/permiso.component';
import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { PaginatorComponent } from './pages/views/paginator/paginator.component';
import { GestionComponent } from './pages/views/gestion/gestion.component';
import { DepartamentoComponent } from './pages/views/departamento/departamento.component';
import { ProvinciaComponent } from './pages/views/provincia/provincia.component';
import { MunicipioComponent } from './pages/views/municipio/municipio.component';
import { CentroSaludComponent } from './pages/views/centro-salud/centro-salud.component';
import { RedSaludComponent } from './pages/views/red-salud/red-salud.component';
import { PaginadorComponent } from './components/paginador/paginador.component';
import { SafePipe } from './safe.pipe';
import { LocalidadComponent } from './pages/views/localidad/localidad.component';
import { PaisComponent } from './pages/views/pais/pais.component';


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
    PersonaComponent,
    SistemaComponent,
    PermisoComponent,
    EntidadComponent,
    PaginatorComponent,
    SafePipe,
    GestionComponent,
    DepartamentoComponent,
    ProvinciaComponent,
    MunicipioComponent,
    CentroSaludComponent,
    RedSaludComponent,
    LocalidadComponent,
    PaisComponent,
    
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
    PerfectScrollbarModule,
    ReactiveFormsModule,
    SweetAlert2Module.forRoot(),
    //http
    HttpClientModule,
    LeafletModule,
  ],
  providers: [
    Title, 
    {provide: PERFECT_SCROLLBAR_CONFIG,
    useValue: DEFAULT_PERFECT_SCROLLBAR_CONFIG},
    {provide: LocationStrategy, useClass: HashLocationStrategy},
    
    {provide: HTTP_INTERCEPTORS,useClass:TokenInterceptor,multi:true},
    {provide: HTTP_INTERCEPTORS,useClass:AuthInterceptor,multi:true}   
  ],
  bootstrap: [AppComponent]
})

export class AppModule {
  constructor(private router: Router, private titleService: Title, private route: ActivatedRoute) {
    router.events.subscribe((e) => {
      if (e instanceof NavigationEnd) {
        var title = 'PBJA  |' + this.route.snapshot.firstChild.data['title'];
        this.titleService.setTitle(title);
      }
    });
  }
}
