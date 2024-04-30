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

// Pages
import { HomeComponent } from './pages/views/home/home.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { BeneficiarioComponent } from './pages/views/beneficiario/beneficiario.component';
import { RegistrobeneficiarioComponent } from './pages/views/beneficiario/registrobeneficiario/registrobeneficiario.component';
import { VerificacionbeneficiarioComponent } from './pages/views/beneficiario/verificacionbeneficiario/verificacionbeneficiario.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { KardexbeneficiarioComponent } from './pages/views/beneficiario/kardexbeneficiario/kardexbeneficiario.component';
import { DesbancarizacionComponent } from './pages/views/desbancarizacion/desbancarizacion.component';
import { MotivoDesbancarizacionComponent } from './pages/views/motivo-desbancarizacion/motivo-desbancarizacion.component';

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
    BeneficiarioComponent,
    RegistrobeneficiarioComponent,
    VerificacionbeneficiarioComponent,
    KardexbeneficiarioComponent,
    DesbancarizacionComponent,
    MotivoDesbancarizacionComponent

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
    PipesModule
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
