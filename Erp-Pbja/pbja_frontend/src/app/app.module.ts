// Core Module
import { Router, NavigationEnd, ActivatedRoute } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { BrowserModule, Title } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { CUSTOM_ELEMENTS_SCHEMA, NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatSortModule, MatTableModule, MatNativeDateModule, MatInputModule, MAT_DATE_LOCALE } from '@angular/material';
import * as global from './config/globals';

import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';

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

//pipes
import { PipesModule } from 'w-ng5';

//Chars nvd3
import { NvD3Module } from 'ng2-nvd3';
import 'd3';
import 'nvd3';

//nzSelect
import { NZ_I18N, es_ES } from 'ng-zorro-antd/i18n';
import { NzSelectModule } from 'ng-zorro-antd/select';

// Pages
import { HomeComponent } from './pages/views/home/home.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { TipoFamiliaComponent } from './pages/views/suupv/tipo-familia/tipo-familia.component';
import { CausaComponent } from './pages/views/suupv/causa/causa.component';
import { ProductoComponent } from './pages/views/suupv/producto/producto.component';
import { TipoPaqueteComponent } from './pages/views/suupv/tipo-paquete/tipo-paquete.component';
import { ConvenioSedemComponent } from './pages/views/suupv/convenio-sedem/convenio-sedem.component';
import { PaqueteComponent } from './pages/views/suupv/paquete/paquete.component';
import { PaqueteDepartamentoComponent } from './pages/views/suupv/paquete-departamento/paquete-departamento.component';
import { TipoPuntoDistribucionComponent } from './pages/views/suupv/tipo-punto-distribucion/tipo-punto-distribucion.component';
import { ParentescoComponent } from './pages/views/suupv/parentesco/parentesco.component';
import { PuntoDistribucionComponent } from './pages/views/suupv/punto-distribucion/punto-distribucion.component';
import { BeneficiarioComponent } from './pages/views/suupv/beneficiario/beneficiario.component';
import { TipoBeneficiarioComponent } from './pages/views/suupv/tipo-beneficiario/tipo-beneficiario.component';
import { TipoEmbarazoComponent } from './pages/views/suupv/tipo-embarazo/tipo-embarazo.component';
import { TipoAreaComponent } from './pages/views/suupv/tipo-area/tipo-area.component';
import { CausaAutorizacionSubsidioComponent } from './pages/views/suupv/causa-autorizacion-subsidio/causa-autorizacion-subsidio.component';
import { DetalleSubsidioComponent } from './pages/views/suupv/detalle-subsidio/detalle-subsidio.component';
import { AdministradorSuppvComponent } from './pages/views/suupv/administradorSuppv/administrador-suppv.component';
import { InscripcionEmbarazoComponent } from './pages/views/suupv/inscripcionEmbarazo/inscripcion-embarazo.component';
import { RegistroControlPaqueteComponent } from './pages/views/suupv/inscripcionEmbarazo/registro-control-paquete.component';
import { PersonaAutorizadaComponent } from './pages/views/suupv/inscripcionEmbarazo/persona-autorizada.component';
import { FinalizadoComponent } from './pages/views/suupv/inscripcionEmbarazo/finalizado.component';
import { EdadGestacionalComponent } from './pages/views/suupv/edad-gestacional/edad-gestacional.component';
import { ValidacionComponent } from './pages/views/suupv/validacion/validacion.component';
import { CorrecionFormularioComponent } from './pages/views/suupv/validacion/correcionFormulario/correcionFormulario.component';
import { CambiarTitularComponent } from './pages/views/suupv/cambiar-titular/cambiar-titular.component';
import { ServicioSedemComponent } from './pages/views/suupv/servicio-sedem/servicio-sedem.component';
import { TipoEdadGestacionalComponent } from './pages/views/suupv/tipo-edad-gestacional/tipo-edad-gestacional.component';
import { CalendarioComponent } from './pages/views/brigadas/calendario/calendario.component';
import { CalendarModule, DateAdapter } from 'angular-calendar';
import { adapterFactory } from 'angular-calendar/date-adapters/date-fns';
import { FullCalendarModule } from '@fullcalendar/angular';
import { NuesvasInscritasSubsidioComponent } from './pages/views/suupv/nuesvas-inscritas-subsidio/nuesvas-inscritas-subsidio.component';
import { SubsidioDetalleGeneralComponent } from './pages/views/suupv/subsidio-detalle-general/subsidio-detalle-general.component';
import { ReporteNacionalGraficoComponent } from './pages/views/suupv/reporte-nacional-grafico/reporte-nacional-grafico.component';
import { ActividadesComponent } from './pages/views/brigadas/actividades/actividades.component';
import { ActividadesBeneficiariosComponent } from './pages/views/brigadas/actividades-beneficiarios/actividades-beneficiarios.component';
import { TestSedemBrigadasComponent } from './pages/views/brigadas/testSedemBrigadas/test-sedem-brigadas.component';
import { ListadoCalculosComponent } from './pages/views/calculadora/listadoCalculos/listado-calculos.component';
import { CalculadoraGestacionalComponent } from './pages/views/calculadora/calculadoraGestacional/calculadora-gestacional.component';
import { NuevasHabilitadasSubsidioNacionalComponent } from './pages/views/suupv/nuevas-habilitadas-subsidio-nacional/nuevas-habilitadas-subsidio-nacional.component';
import { ActivacionSubsidioComponent } from './pages/views/suupv/activacion-subsidio/activacion-subsidio.component';
import { ActivacionValidacionComponent } from './pages/views/suupv/activacion-validacion/activacion-validacion.component';
import { ValidacionFormularioComponent } from './pages/views/suupv/activacion-validacion/validacion-formulario/validacion-formulario.component';
import { AmpliacionComponent } from './pages/views/suupv/ampliacion/ampliacion.component';
import { ReportePaquetesComponent } from './pages/views/suupv/reporte-suppv/reporte-paquetes.component';
import { ReportePaquetesSedemComponent } from './pages/views/suupv/reporte-suppv-sedem/reporte-paquetes-sedem.component';
import { ActaComponent } from './pages/views/suupv/conciliaciones/acta/acta.component';
import { EntregaBrigadasComponent } from './pages/views/brigadas/entrega-brigadas/entrega-brigadas.component';
import { ValidacionSubsidioComponent } from './pages/views/suupv/validacion-subsidio/validacion-subsidio.component';
import { ValidacionFormularioSubsidioComponent } from './pages/views/suupv/validacion-subsidio/validacion-formulario-subsidio/validacion-formulario-subsidio.component';
import { ActualizarDatosComponent } from './pages/views/suupv/actualizar-datos/actualizar-datos.component';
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
    UsuarioComponent,
    PerfilusuarioComponent,
    TipoFamiliaComponent,
    CausaComponent,
    ProductoComponent,
    TipoPaqueteComponent,
    ConvenioSedemComponent,
    PaqueteComponent,
    PaqueteDepartamentoComponent,
    TipoPuntoDistribucionComponent,
    ParentescoComponent,
    PuntoDistribucionComponent,
    BeneficiarioComponent,
    TipoBeneficiarioComponent,
    TipoEmbarazoComponent,
    TipoAreaComponent,
    CausaAutorizacionSubsidioComponent,
    DetalleSubsidioComponent,
    AdministradorSuppvComponent,
    InscripcionEmbarazoComponent,
    RegistroControlPaqueteComponent,
    PersonaAutorizadaComponent,
    FinalizadoComponent,
    EdadGestacionalComponent,
    ValidacionComponent,
    CorrecionFormularioComponent,
    CambiarTitularComponent,
    ServicioSedemComponent,
    TipoEdadGestacionalComponent,
    CalendarioComponent,
    NuesvasInscritasSubsidioComponent,
    SubsidioDetalleGeneralComponent,
    ReporteNacionalGraficoComponent,
    ActividadesComponent,
    ActividadesBeneficiariosComponent,
    TestSedemBrigadasComponent,
    ListadoCalculosComponent,
    CalculadoraGestacionalComponent,
    NuevasHabilitadasSubsidioNacionalComponent,
    ActivacionSubsidioComponent,
    ActivacionValidacionComponent,
    ValidacionFormularioComponent,
    AmpliacionComponent,
    ReportePaquetesComponent,
    ReportePaquetesSedemComponent,
    ActaComponent,
    EntregaBrigadasComponent,
    ValidacionSubsidioComponent,
    ValidacionFormularioSubsidioComponent,
    ActualizarDatosComponent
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
    //pipes
    PipesModule,
    //chars
    NvD3Module,
    //material componentes
    MatDatepickerModule,
    MatNativeDateModule,
    MatMomentDateModule,
    MatInputModule,
    //nzselect
    NzSelectModule,
    CalendarModule.forRoot({
      provide: DateAdapter,
      useFactory: adapterFactory
    }),
    FullCalendarModule
  ],
  providers: [
    Title,
    {provide: MAT_DATE_LOCALE, useValue: 'es-BO'},
    {provide: PERFECT_SCROLLBAR_CONFIG,
    useValue: DEFAULT_PERFECT_SCROLLBAR_CONFIG},
    {provide: LocationStrategy, useClass: HashLocationStrategy},
    {provide: HTTP_INTERCEPTORS,useClass:TokenInterceptor,multi:true},
    {provide: HTTP_INTERCEPTORS,useClass:AuthInterceptor,multi:true},
    MatDatepickerModule,
    MatNativeDateModule,
    { provide: NZ_I18N, useValue: es_ES }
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
