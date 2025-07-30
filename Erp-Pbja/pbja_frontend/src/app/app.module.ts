// Core Module
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MAT_DATE_LOCALE, MatInputModule, MatNativeDateModule, MatSortModule, MatTableModule } from '@angular/material';
import { BrowserModule, Title } from '@angular/platform-browser';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ActivatedRoute, NavigationEnd, Router } from '@angular/router';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { AppRoutingModule } from './app-routing.module';

import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { MatDatepickerModule } from '@angular/material/datepicker';

// Main Component
import { AppComponent } from './app.component';
import { FloatSubMenuComponent } from './components/float-sub-menu/float-sub-menu.component';
import { FooterComponent } from './components/footer/footer.component';
import { HeaderComponent } from './components/header/header.component';
import { PanelComponent } from './components/panel/panel.component';
import { SidebarRightComponent } from './components/sidebar-right/sidebar-right.component';
import { SidebarComponent } from './components/sidebar/sidebar.component';
import { TopMenuComponent } from './components/top-menu/top-menu.component';

// Component Module
import { HashLocationStrategy, LocationStrategy } from '@angular/common';
import { LoadingBarRouterModule } from '@ngx-loading-bar/router';
import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { PERFECT_SCROLLBAR_CONFIG, PerfectScrollbarConfigInterface, PerfectScrollbarModule } from 'ngx-perfect-scrollbar';
const DEFAULT_PERFECT_SCROLLBAR_CONFIG: PerfectScrollbarConfigInterface = {
  suppressScrollX: true
};

// http
import { HTTP_INTERCEPTORS, HttpClientModule } from '@angular/common/http';

//pipes
import { PipesModule } from 'w-ng5';

//Chars nvd3
import 'd3';
import { NvD3Module } from 'ng2-nvd3';
import 'nvd3';

//nzSelect
import { NZ_I18N, es_ES } from 'ng-zorro-antd/i18n';
import { NzSelectModule } from 'ng-zorro-antd/select';

// Pages
import { FullCalendarModule } from '@fullcalendar/angular';
import { CalendarModule, DateAdapter } from 'angular-calendar';
import { adapterFactory } from 'angular-calendar/date-adapters/date-fns';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { ActividadesBeneficiariosComponent } from './pages/views/brigadas/actividades-beneficiarios/actividades-beneficiarios.component';
import { ActividadesComponent } from './pages/views/brigadas/actividades/actividades.component';
import { CalendarioComponent } from './pages/views/brigadas/calendario/calendario.component';
import { EntregaBrigadasComponent } from './pages/views/brigadas/entrega-brigadas/entrega-brigadas.component';
import { TestSedemBrigadasComponent } from './pages/views/brigadas/testSedemBrigadas/test-sedem-brigadas.component';
import { CalculadoraGestacionalComponent } from './pages/views/calculadora/calculadoraGestacional/calculadora-gestacional.component';
import { ListadoCalculosComponent } from './pages/views/calculadora/listadoCalculos/listado-calculos.component';
import { HomeComponent } from './pages/views/home/home.component';
import { ActivacionSubsidioComponent } from './pages/views/suupv/activacion-subsidio/activacion-subsidio.component';
import { ActivacionValidacionComponent } from './pages/views/suupv/activacion-validacion/activacion-validacion.component';
import { ValidacionFormularioComponent } from './pages/views/suupv/activacion-validacion/validacion-formulario/validacion-formulario.component';
import { AdministradorSuppvComponent } from './pages/views/suupv/administradorSuppv/administrador-suppv.component';
import { AmpliacionComponent } from './pages/views/suupv/ampliacion/ampliacion.component';
import { BeneficiarioComponent } from './pages/views/suupv/beneficiario/beneficiario.component';
import { CambiarTitularComponent } from './pages/views/suupv/cambiar-titular/cambiar-titular.component';
import { CausaAutorizacionSubsidioComponent } from './pages/views/suupv/causa-autorizacion-subsidio/causa-autorizacion-subsidio.component';
import { CausaComponent } from './pages/views/suupv/causa/causa.component';
import { ActaComponent } from './pages/views/suupv/conciliaciones/acta/acta.component';
import { ConvenioSedemComponent } from './pages/views/suupv/convenio-sedem/convenio-sedem.component';
import { DetalleSubsidioComponent } from './pages/views/suupv/detalle-subsidio/detalle-subsidio.component';
import { EdadGestacionalComponent } from './pages/views/suupv/edad-gestacional/edad-gestacional.component';
import { FinalizadoComponent } from './pages/views/suupv/inscripcionEmbarazo/finalizado.component';
import { InscripcionEmbarazoComponent } from './pages/views/suupv/inscripcionEmbarazo/inscripcion-embarazo.component';
import { PersonaAutorizadaComponent } from './pages/views/suupv/inscripcionEmbarazo/persona-autorizada.component';
import { RegistroControlPaqueteComponent } from './pages/views/suupv/inscripcionEmbarazo/registro-control-paquete.component';
import { NuesvasInscritasSubsidioComponent } from './pages/views/suupv/nuesvas-inscritas-subsidio/nuesvas-inscritas-subsidio.component';
import { NuevasHabilitadasSubsidioNacionalComponent } from './pages/views/suupv/nuevas-habilitadas-subsidio-nacional/nuevas-habilitadas-subsidio-nacional.component';
import { PaqueteDepartamentoComponent } from './pages/views/suupv/paquete-departamento/paquete-departamento.component';
import { PaqueteComponent } from './pages/views/suupv/paquete/paquete.component';
import { ParentescoComponent } from './pages/views/suupv/parentesco/parentesco.component';
import { ProductoComponent } from './pages/views/suupv/producto/producto.component';
import { PuntoDistribucionComponent } from './pages/views/suupv/punto-distribucion/punto-distribucion.component';
import { ReporteNacionalGraficoComponent } from './pages/views/suupv/reporte-nacional-grafico/reporte-nacional-grafico.component';
import { ReportePaquetesSedemComponent } from './pages/views/suupv/reporte-suppv-sedem/reporte-paquetes-sedem.component';
import { ReportePaquetesComponent } from './pages/views/suupv/reporte-suppv/reporte-paquetes.component';
import { ServicioSedemComponent } from './pages/views/suupv/servicio-sedem/servicio-sedem.component';
import { SubsidioDetalleGeneralComponent } from './pages/views/suupv/subsidio-detalle-general/subsidio-detalle-general.component';
import { TipoAreaComponent } from './pages/views/suupv/tipo-area/tipo-area.component';
import { TipoBeneficiarioComponent } from './pages/views/suupv/tipo-beneficiario/tipo-beneficiario.component';
import { TipoEdadGestacionalComponent } from './pages/views/suupv/tipo-edad-gestacional/tipo-edad-gestacional.component';
import { TipoEmbarazoComponent } from './pages/views/suupv/tipo-embarazo/tipo-embarazo.component';
import { TipoFamiliaComponent } from './pages/views/suupv/tipo-familia/tipo-familia.component';
import { TipoPaqueteComponent } from './pages/views/suupv/tipo-paquete/tipo-paquete.component';
import { TipoPuntoDistribucionComponent } from './pages/views/suupv/tipo-punto-distribucion/tipo-punto-distribucion.component';
import { ValidacionFormularioSubsidioComponent } from './pages/views/suupv/validacion-subsidio/validacion-formulario-subsidio/validacion-formulario-subsidio.component';
import { ValidacionSubsidioComponent } from './pages/views/suupv/validacion-subsidio/validacion-subsidio.component';
import { CorrecionFormularioComponent } from './pages/views/suupv/validacion/correcionFormulario/correcionFormulario.component';
import { ValidacionComponent } from './pages/views/suupv/validacion/validacion.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { PaqueteBeneficiariaComponent } from './pages/views/suupv/paqueteBeneficiaria/paqueteBeneficiaria.component';
import { ActualizarDatosComponent } from './pages/views/suupv/actualizar-datos/actualizar-datos.component';
import { PaquetesEntregadosBeneficiariaComponent } from './pages/views/suupv/reportes/paquetesEntregadosBeneficiaria/paquetesEntregadosBeneficiaria.component';
import { PaquetesHabilitadosBeneficiariaComponent } from './pages/views/suupv/reportes/paquetesHabilitadosBeneficiaria/paquetesHabilitadosBeneficiaria.component';
import { SintesisComponent } from './pages/views/sintesis/titulares/sintesis.component';
import { TitularesInformaticosComponent } from './pages/views/sintesis/titulares-informaticos/titulares-informaticos.component';
import { FormsManagementComponent } from './pages/views/suupv/formsManagement/formsManagement.component';
import { InscriptionPregnancyComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/inscriptionPregnancy.component';
import { RegistrationControlPackageComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/registrationControlPackage.component';
import { AuthorizedPersonComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/authorizedPerson.component';
import { CompletedComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/completed.component';
import { SubsidyDetailComponent } from './pages/views/suupv/formsManagement/subsidyDetail/subsidyDetail.component';
import { NgMultiSelectDropDownModule } from 'ng-multiselect-dropdown';
import { BeneficiosComponent } from './pages/views/beneficios/beneficios.component';
import { HistoricoSuppvComponent } from './pages/views/historico-suppv/historico-suppv.component';
import { EditarHistoricoComponent } from './pages/views/editar-historico/editar-historico.component';
import { UppercaseDirective } from './Directive/uppercase.directive';
import { NgxSkeletonLoaderModule } from 'ngx-skeleton-loader';
import { DetallePaqueteHistoricoComponent } from './pages/views/detalle-paquete-historico/detalle-paquete-historico.component';
import { AmpliacionBrigadaComponent } from './pages/views/ampliacion-brigada/ampliacion-brigada.component';
import { ReporteAvanceConsultorComponent } from './pages/views/reporte-avance-consultor/reporte-avance-consultor.component';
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
    PaqueteBeneficiariaComponent,
    ActualizarDatosComponent,
    SintesisComponent,
    PaquetesEntregadosBeneficiariaComponent,
    PaquetesHabilitadosBeneficiariaComponent,
    TitularesInformaticosComponent,
    FormsManagementComponent,
    InscriptionPregnancyComponent,
    RegistrationControlPackageComponent,
    AuthorizedPersonComponent,
    CompletedComponent,
    SubsidyDetailComponent,
    BeneficiosComponent,
    HistoricoSuppvComponent,
    EditarHistoricoComponent,
    UppercaseDirective,
    DetallePaqueteHistoricoComponent,
    AmpliacionBrigadaComponent,
    ReporteAvanceConsultorComponent,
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
    FullCalendarModule,
    NgMultiSelectDropDownModule.forRoot(),
    //efecto de carga
    NgxSkeletonLoaderModule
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
