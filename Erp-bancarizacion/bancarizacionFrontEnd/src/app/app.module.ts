// Core Module
import { HashLocationStrategy, LocationStrategy } from '@angular/common';
// http
import { HttpClientModule, HTTP_INTERCEPTORS } from '@angular/common/http';
import { NgModule } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatInputModule, MatNativeDateModule, MatSortModule, MatTableModule, MAT_DATE_LOCALE } from '@angular/material';
import { MatMomentDateModule } from '@angular/material-moment-adapter';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { BrowserModule, Title } from '@angular/platform-browser';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ActivatedRoute, NavigationEnd, Router } from '@angular/router';
import { NgbModule } from '@ng-bootstrap/ng-bootstrap';
// Component Module
import { LoadingBarRouterModule } from '@ngx-loading-bar/router';
import { SweetAlert2Module } from '@sweetalert2/ngx-sweetalert2';
import { NgxDatatableModule } from '@swimlane/ngx-datatable';
//ngwizard
import { NgWizardConfig, NgWizardModule, THEME } from 'ng-wizard';
import { Ng2TableModule } from 'ngx-datatable/ng2-table';
import { PerfectScrollbarConfigInterface, PerfectScrollbarModule, PERFECT_SCROLLBAR_CONFIG } from 'ngx-perfect-scrollbar';
import { TrendModule } from 'ngx-trend';
//camara
import { WebcamModule } from 'ngx-webcam';
import { AppRoutingModule } from './app-routing.module';
//pipes
import { PipesModule } from 'w-ng5';

// Main Component
import { AppComponent } from './app.component';
import { FloatSubMenuComponent } from './components/float-sub-menu/float-sub-menu.component';
import { FooterComponent } from './components/footer/footer.component';
import { HeaderComponent } from './components/header/header.component';
import { PanelComponent } from './components/panel/panel.component';
import { SidebarRightComponent } from './components/sidebar-right/sidebar-right.component';
import { SidebarComponent } from './components/sidebar/sidebar.component';
import { TopMenuComponent } from './components/top-menu/top-menu.component';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { ChatComponent } from './pages/views/chat/chat.component';
// Pages
import { WaraComponent } from './pages/views/wara/wara.component';
import { HomeComponent } from './pages/views/home/home.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { BeneficiarioComponent } from './pages/views/beneficiario/beneficiario.component';
import { RegistrobeneficiarioComponent } from './pages/views/registrobeneficiario/registrobeneficiario.component';
import { VerificacionbeneficiarioComponent } from './pages/views/verificacionbeneficiario/verificacionbeneficiario.component';
import { ObservacionbeneficiarioComponent } from './pages/views/observacionbeneficiario/observacionbeneficiario.component';

const DEFAULT_PERFECT_SCROLLBAR_CONFIG: PerfectScrollbarConfigInterface = {
  suppressScrollX: true
};

const ngWizardConfig: NgWizardConfig = {
  theme: THEME.default
};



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

    WaraComponent, ////envio de datos wara
    HomeComponent,   
    UsuarioComponent,
    PerfilusuarioComponent,
    ChatComponent, 
    BeneficiarioComponent,
    RegistrobeneficiarioComponent,
    VerificacionbeneficiarioComponent,
    ObservacionbeneficiarioComponent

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
    NgWizardModule.forRoot(ngWizardConfig),
    //pipes
    PipesModule
  ],
  providers: [
    Title, 
    {provide: MAT_DATE_LOCALE, useValue: 'es-BO'},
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
        var title = 'Ministerio de Salud y Deportes | ' + this.route.snapshot.firstChild.data['title'];
        this.titleService.setTitle(title);
      }
    });
  }
}
