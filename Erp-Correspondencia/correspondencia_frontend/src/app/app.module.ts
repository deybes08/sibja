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

import { LeafletModule } from '@asymmetrik/ngx-leaflet';

// Pages
import { HomeComponent }  from './pages/views/home/home.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { TokenInterceptor } from './interceptors/token.interceptor';
import { AuthInterceptor } from './interceptors/auth.interceptor';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { ProcesoComponent } from './pages/views/proceso/proceso.component';
import { TipodocumentoComponent } from './pages/views/tipodocumento/tipodocumento.component';
import { DocumentoComponent } from './pages/views/documento/documento.component';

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
    HomeComponent,  
    PaginadorComponent,
    UsuarioComponent,
    ProcesoComponent,
    TipodocumentoComponent,
    DocumentoComponent,
   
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
    //http
    HttpClientModule,
    //camara
    WebcamModule,
    //ngwizard
    NgWizardModule.forRoot(ngWizardConfig),
    MatDatepickerModule,
    MatNativeDateModule, 
    MatMomentDateModule,
    MatInputModule,

    MatInputModule,
    MatButtonModule,
    MatFormFieldModule,
    MatSelectModule,
    LeafletModule
  ],
  providers: [
    Title, 
    {provide: PERFECT_SCROLLBAR_CONFIG,
    useValue: DEFAULT_PERFECT_SCROLLBAR_CONFIG},
    {provide: LocationStrategy, useClass: HashLocationStrategy},
    
    {provide: HTTP_INTERCEPTORS,useClass:TokenInterceptor,multi:true},
    {provide: HTTP_INTERCEPTORS,useClass:AuthInterceptor,multi:true},
    {provide: MAT_DATE_LOCALE, useValue: 'es-BO'},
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