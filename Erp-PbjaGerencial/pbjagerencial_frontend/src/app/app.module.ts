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

//pipes
import { PipesModule } from 'w-ng5';

//Chars nvd3
import { NvD3Module } from 'ng2-nvd3';
import 'd3';
import 'nvd3';

//nzSelect
import { NZ_I18N, es_ES } from 'ng-zorro-antd/i18n';
import { NzSelectModule } from 'ng-zorro-antd/select';

//multiselect
import { NgMultiSelectDropDownModule } from 'ng-multiselect-dropdown';

// Pages
import { HomeComponent } from './pages/views/home/home.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { PlanificacionComponent } from './pages/views/planificacion/planificacion.component';
//rankign pagos disgregados
import { MonitoreoPagoNacionalComponent } from './pages/views/monitoreoPago/monitoreoPagoNacional/monitoreoPagoNacional.component';
import { MonitoreoPagoDepartamentoComponent } from './pages/views/monitoreoPago/monitoreoPagoDepartamento/monitoreoPagoDepartamento.component'; 
import { MonitoreoPagoProvinciaComponent } from './pages/views/monitoreoPago/monitoreoPagoProvincia/monitoreoPagoProvincia.component'; 
import { MonitoreoPagoMunicipioComponent } from './pages/views/monitoreoPago/monitoreoPagoMunicipio/monitoreoPagoMunicipio.component'; 
import { MonitoreoPagoRedSaludComponent } from './pages/views/monitoreoPago/monitoreoPagoRedSalud/monitoreoPagoRedSalud.component'; 
import { MonitoreoPagoEstablecimientoComponent } from './pages/views/monitoreoPago/monitoreoPagoEstablecimiento/monitoreoPagoEstablecimiento.component'; 
import { MonitoreoPagoMedicoComponent } from './pages/views/monitoreoPago/monitoreoPagoMedico/monitoreoPagoMedico.component'; 
import { SeguimientoActPagGeneralComponent } from './pages/views/seguimientoActPag/seguimientoActPagGeneral/seguimientoActPagGeneral.component';
import { SeguimientoActPagDepartamentoComponent } from './pages/views/seguimientoActPag/seguimientoActPagDepartamento/seguimientoActPagDepartamento.component';
import { SeguimientoActPagProvinciaComponent } from './pages/views/seguimientoActPag/seguimientoActPagProvincia/seguimientoActPagProvincia.component';
import { SeguimientoActPagMunicipioComponent } from './pages/views/seguimientoActPag/seguimientoActPagMunicipio/seguimientoActPagMunicipio.component';
import { SeguimientoActPagRedSaludComponent } from './pages/views/seguimientoActPag/seguimientoActPagRedSalud/seguimientoActPagRedSalud.component';
import { SeguimientoActPagEstablecimientoComponent } from './pages/views/seguimientoActPag/seguimientoActPagEstablecimiento/seguimientoActPagEstablecimiento.component';

import { KardexbeneficiarioComponent } from './pages/views/kardexbeneficiario/kardexbeneficiario.component';
import { ObservacionActComponent } from './pages/views/activacion/observacionAct/observacionAct.component';
import { TableroControlComponent } from './pages/views/tableroControl/tableroNacional/tableroControl.component';
import { DeudaEstablecimientoRedSaludComponent } from './pages/views/activacion/deudaEstablecimientoRedSalud/deudaEstablecimientoRedSalud.component';
import { DeudaEstablecimientoDeptoComponent } from './pages/views/activacion/deudaEstablecimientoDepto/deudaEstablecimientoDepto.component';
import { TableroDepartamentoComponent } from './pages/views/tableroControl/tableroDepartamento/tableroDepartamento.component';
import { ObservacionAtendidaActRedSaludComponent } from './pages/views/activacion/observacionAtendidaActRedSalud/observacionAtendidaActRedSalud.component';
import { ObservacionAtendidaActDeptoComponent } from './pages/views/activacion/observacionAtendidaActDepto/observacionAtendidaActDepto.component';
import { SeguimientoObservacionActComponent } from './pages/views/activacion/seguimientoObservacionAct/seguimientoObservacionAct.component';
import { DetalleActivacionBeneficiarioComponent } from './pages/views/activacion/detalleActivacionBeneficiario/detalleActivacionBeneficiario.component';
import { NuevosPaquetesHabilitadosComponent } from './pages/views/suppv/nuevos-paquetes-habilitados/nuevos-paquetes-habilitados.component';
import { ObservacionAtendidaActResumenComponent } from './pages/views/activacion/observacionAtendidaActResumen/observacionAtendidaActResumen.component';
import { SeguimientoPaquetesHabilitadosComponent } from './pages/views/suppv/seguimiento-paquetes-habilitados/seguimiento-paquetes-habilitados.component';

import { MontoInversionPaquetesHabilitadosEntregadosComponent } from './pages/views/suppv/montoInversionPaquetesHabilitadosEntregados/montoInversionPaquetesHabilitadosEntregados.component';
import { MujeresGestantesHabilitadasComponent } from './pages/views/suppv/mujeresGestantesHabilitadas/mujeresGestantesHabilitadas.component';
import { PaquetesHabilitadosComponent } from './pages/views/suppv/paquetesHabilitados/paquetesHabilitados.component';
import { PaquetesEntregadosComponent } from './pages/views/suppv/paquetesEntregados/paquetesEntregados.component';
import { SeguimientoPaquetesHabilitadosEntregadosComponent  } from './pages/views/suppv/seguimiento-paquetes-habilitados-entregados/seguimiento-paquetes-habilitados-entregados.component';
import { BeneficiaryComponent } from './pages/views/observations/beneficiary/beneficiary.component';
import { DoublePaymentsComponent } from './pages/views/observations/doublePayments/doublePayments.component';
import { ActividadesComponent } from './pages/views/actividades/actividades.component';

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
    TableroControlComponent,
    UsuarioComponent,
    PerfilusuarioComponent,
    PlanificacionComponent,
    MonitoreoPagoNacionalComponent,
    MonitoreoPagoDepartamentoComponent,
    MonitoreoPagoProvinciaComponent,
    MonitoreoPagoMunicipioComponent,
    MonitoreoPagoRedSaludComponent,
    MonitoreoPagoEstablecimientoComponent,
    MonitoreoPagoMedicoComponent,
    SeguimientoActPagGeneralComponent,
    SeguimientoActPagDepartamentoComponent,
    SeguimientoActPagProvinciaComponent,
    SeguimientoActPagMunicipioComponent,
    SeguimientoActPagRedSaludComponent,
    SeguimientoActPagEstablecimientoComponent,
    KardexbeneficiarioComponent,
    ObservacionActComponent,
    ObservacionAtendidaActDeptoComponent,
    ObservacionAtendidaActRedSaludComponent,
    DeudaEstablecimientoDeptoComponent,
    DeudaEstablecimientoRedSaludComponent,
    TableroDepartamentoComponent,
    SeguimientoObservacionActComponent,
    DetalleActivacionBeneficiarioComponent,
    NuevosPaquetesHabilitadosComponent,
    ObservacionAtendidaActResumenComponent,
    SeguimientoPaquetesHabilitadosComponent,
    PaquetesEntregadosComponent,
    PaquetesHabilitadosComponent,
    MujeresGestantesHabilitadasComponent,
    MontoInversionPaquetesHabilitadosEntregadosComponent,
    SeguimientoPaquetesHabilitadosEntregadosComponent,
    BeneficiaryComponent,
    DoublePaymentsComponent,
    ActividadesComponent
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
    //nzselect
    NzSelectModule,
    //ngMultiselect
    NgMultiSelectDropDownModule.forRoot()
  ],
  providers: [
    Title, 
    {provide: PERFECT_SCROLLBAR_CONFIG,
    useValue: DEFAULT_PERFECT_SCROLLBAR_CONFIG},
    {provide: LocationStrategy, useClass: HashLocationStrategy},
    
    {provide: HTTP_INTERCEPTORS,useClass:TokenInterceptor,multi:true},
    {provide: HTTP_INTERCEPTORS,useClass:AuthInterceptor,multi:true},   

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
