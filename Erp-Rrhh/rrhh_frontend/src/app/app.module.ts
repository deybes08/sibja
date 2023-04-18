// Core Module
import { Router, NavigationEnd, ActivatedRoute } from '@angular/router';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { BrowserModule, Title } from '@angular/platform-browser';
import { AppRoutingModule } from './app-routing.module';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatSortModule, MatTableModule, MatInputModule, MatNativeDateModule, MAT_DATE_LOCALE} from '@angular/material';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatMomentDateModule } from '@angular/material-moment-adapter';

import { MatButtonModule } from '@angular/material/button';
import {MatFormFieldModule} from '@angular/material/form-field';
import { MatSelectModule } from '@angular/material/select';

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
import { LeafletModule } from '@asymmetrik/ngx-leaflet';

// http
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';

// Pages
import { HomeComponent }  from './pages/views/home/home.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { KpermisosComponent } from './pages/views/kpermisos/kpermisos.component';
import { EmpleadoComponent } from './pages/views/empleado/empleado.component';
import { TipodocumentoComponent } from './pages/views/tipodocumento/tipodocumento.component';
import { GeneroComponent } from './pages/views/genero/genero.component';
import { FilepersonalComponent } from './pages/views/filepersonal/filepersonal.component';
import { VacacionComponent } from './pages/views/vacacion/vacacion.component';
import { KardexfuncionarioComponent } from './pages/views/kardexfuncionario/kardexfuncionario.component';
import { ComisionestudioComponent } from './pages/views/comisionestudio/comisionestudio.component';
import { KardexpersonalComponent } from './pages/views/kardexpersonal/kardexpersonal.component';
import { InfraestructuraComponent } from './pages/views/infraestructura/infraestructura.component';
import { PisoComponent } from './pages/views/piso/piso.component';
import { KardexlicenciasComponent } from './pages/views/kardexlicencias/kardexlicencias.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { CondicionlaboralComponent } from './pages/views/condicionlaboral/condicionlaboral.component';
import { FuentefinanciamientoComponent } from './pages/views/fuentefinanciamiento/fuentefinanciamiento.component';
import { TipocontratoComponent } from './pages/views/tipocontrato/tipocontrato.component';
import { TipomemorandumComponent } from './pages/views/tipomemorandum/tipomemorandum.component';
import { MemorandumComponent } from './pages/views/memorandum/memorandum.component';
import { InstitucionComponent } from './pages/views/institucion/institucion.component';
import { TituloComponent } from './pages/views/titulo/titulo.component';
import { CursoComponent } from './pages/views/curso/curso.component';
import { CasComponent } from './pages/views/cas/cas.component';
import { DocumentoComponent } from './pages/views/documento/documento.component';
import { RequisitoComponent } from './pages/views/requisito/requisito.component';
import { OficinaComponent } from './pages/views/oficina/oficina.component';
import { PaginadorComponent } from './components/paginador/paginador.component';
import { DetalleRequisitoComponent } from './pages/views/detalle-requisito/detalle-requisito.component';
import { DocumentoAsignacionComponent } from './pages/views/documento-asignacion/documento-asignacion.component';
import { TipoPermisoComponent } from './pages/views/tipo-permiso/tipo-permiso.component';
import { ReporteAcefaliasComponent } from './pages/views/reportes-personal/reporteAcefalias/reporte-acefalias.component';
import { ReportePersonalMedicoComponent } from './pages/views/reportes-personal/reportePersonalMedico/reporte-personal-medico.component';
import { ReportePersonalAdministrativoComponent } from './pages/views/reportes-personal/reportePersonalAdministrativo/reporte-personal-administrativo.component';
import { AutorizarPermisosComponent } from './pages/views/autorizar-permisos/autorizar-permisos.component';
import { ListarPermisosComponent } from './pages/views/permisosespeciales/listar-permisos.component';
import { ReporteGeneralComponent } from './pages/views/reportes-personal/reporteGeneral/reporte-general.component';
import {AutorizarPermisosEspecialesComponent} from './pages/views/permisosespeciales/autorizar-permisos/autorizar-permisos-especiales.component';
import { ModalidadComponent } from './pages/views/modalidad/modalidad.component';
import { ExperienciaLaboralComponent } from './pages/views/experiencia-laboral/experiencia-laboral.component';
import { ReferenciaPersonalComponent } from './pages/views/experiencia-laboral/referencia-personal/referencia-personal.component';
import { GestorArchivosComponent } from './pages/views/experiencia-laboral/gestor-archivos/gestor-archivos.component';
import { NzSelectModule } from 'ng-zorro-antd/select';
import { GestorArchivosMemorandumComponent } from './pages/views/memorandum/gestor-archivos-memorandum/gestor-archivos-memorandum.component';
import { FiltrarMemosPipe } from './pages/views/memorandum/filtrar-memos.pipe';
import { GestorArchivosCondicionLaboralComponent } from './pages/views/condicionlaboral/gestor-archivos-condicion-laboral/gestor-archivos-condicion-laboral.component';
import { ReporteAcefaliasMunicipiosComponent } from './pages/views/reportes-personal/reporteAcefaliasMunicipios/reporte-acefalias-municipios.component';
import { NZ_I18N, es_ES } from 'ng-zorro-antd/i18n';
import { NzDrawerModule } from 'ng-zorro-antd/drawer';
import { CabeceraPerfilComponent } from './components/cabecera-perfil/cabecera-perfil.component';
import { MemorandumOtrosComponent } from './pages/views/memorandum-otros/memorandum-otros.component';
import { TipoAdendaComponent } from './pages/views/tipo-adenda/tipo-adenda.component';
import { ReporteComisionComponent } from './pages/views/reportes-personal/reportePersonalAdministrativoComisiones/reporte-comision.component';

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
    PerfilusuarioComponent,
    KpermisosComponent,
    HomeComponent,
    EmpleadoComponent,
    TipodocumentoComponent,
    GeneroComponent,
    VacacionComponent,
    FilepersonalComponent,
    PaginadorComponent,
    KardexfuncionarioComponent,
    ComisionestudioComponent,
    KardexpersonalComponent,
    InfraestructuraComponent,
    PisoComponent,
    KardexlicenciasComponent,
    UsuarioComponent,
    CondicionlaboralComponent,
    FuentefinanciamientoComponent,
    TipocontratoComponent,
    TipomemorandumComponent,
    MemorandumComponent,
    InstitucionComponent,
    TituloComponent,
    CursoComponent,
    CasComponent,
    DocumentoComponent,
    RequisitoComponent,
    OficinaComponent,
    DetalleRequisitoComponent,
    DocumentoAsignacionComponent,
    TipoPermisoComponent,
    ListarPermisosComponent,
    ReportePersonalMedicoComponent,
    ReportePersonalAdministrativoComponent,
    ReporteAcefaliasComponent,
    AutorizarPermisosComponent,
    ReporteGeneralComponent,
    AutorizarPermisosEspecialesComponent,
    ModalidadComponent,
    ExperienciaLaboralComponent,
    ReferenciaPersonalComponent,
    GestorArchivosComponent,
    GestorArchivosMemorandumComponent,
    FiltrarMemosPipe,
    GestorArchivosCondicionLaboralComponent,
    ReporteAcefaliasMunicipiosComponent,
    CabeceraPerfilComponent,
    MemorandumOtrosComponent,
    TipoAdendaComponent,
    ReporteComisionComponent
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
    MatButtonModule,
    MatFormFieldModule,
    MatSelectModule,
    LeafletModule,
    MatFormFieldModule,
    MatNativeDateModule,
    MatInputModule,
    NzSelectModule,
    NzDrawerModule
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
