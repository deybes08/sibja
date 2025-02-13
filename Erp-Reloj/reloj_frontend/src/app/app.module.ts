// Core Module
import { Router, NavigationEnd, ActivatedRoute } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { BrowserModule, Title } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatSortModule, MatTableModule, MatInputModule, MatNativeDateModule, MAT_DATE_LOCALE, ErrorStateMatcher, ShowOnDirtyErrorStateMatcher, MatSelectModule, MatButtonModule} from '@angular/material';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import {MatFormFieldModule} from '@angular/material/form-field';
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
import { PaginadorComponent } from './components/paginador/paginador.component';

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

// Pages
import { HomeComponent }  from './pages/views/home/home.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
//import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { MarcadorComponent } from './pages/views/marcador/marcador.component';
import { FacialComponent } from './pages/views/faciales/faciales.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { MarcadosComponent } from './pages/views/marcados/marcados.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { MarcadosSpComponent } from './pages/views/marcados-sp/marcados-sp.component';
import { MarcadosScpComponent } from './pages/views/marcados-scp/marcados-scp.component';
import { MarcadosCbComponent } from './pages/views/marcados-cb/marcados-cb.component';
import { MarcadosToComponent } from './pages/views/marcados-to/marcados-to.component';
import { HoraIngresoComponent } from './pages/views/hora-ingreso/hora-ingreso.component';
import { DetalleHoraComponent } from './pages/views/detalle-hora/detalle-hora.component';
import { AsignacionHorasComponent } from './pages/views/asignacion-horas/asignacion-horas.component';
import { JustificativoComponent } from './pages/views/justificativo/justificativo.component';
import { TipoBoletasComponent } from './pages/views/tipo-boletas/tipo-boletas.component';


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
    //EntidadComponent, 
    MarcadorComponent,
    FacialComponent,
    PerfilusuarioComponent,
    MarcadosComponent,
    PaginadorComponent,
    UsuarioComponent,
    MarcadosSpComponent,
    MarcadosScpComponent,
    MarcadosCbComponent,
    MarcadosToComponent,
    HoraIngresoComponent,
    DetalleHoraComponent,
    AsignacionHorasComponent,
    JustificativoComponent,
    TipoBoletasComponent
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
    //material componentes
    MatDatepickerModule,
    MatNativeDateModule, 
    MatMomentDateModule,
    MatInputModule,
    MatInputModule,
    MatButtonModule,
    MatFormFieldModule,
    MatSelectModule,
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
        var title = 'PBJA  | ' + this.route.snapshot.firstChild.data['title'];
        this.titleService.setTitle(title);
      }
    });
  }
}
