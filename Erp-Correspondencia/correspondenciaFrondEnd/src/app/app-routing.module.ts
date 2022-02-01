import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { DocumentoComponent } from './pages/views/documento/documento.component';
import { HomeComponent } from './pages/views/home/home.component';
import { ProcesoComponent } from './pages/views/proceso/proceso.component';
import { TipodocumentoComponent } from './pages/views/tipodocumento/tipodocumento.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';

// Home


const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'proceso', component: ProcesoComponent, canActivate:[AuthGuard], data: { title: 'Proceso' } },
  { path: 'tipodocumento', component: TipodocumentoComponent, canActivate:[AuthGuard], data: { title: 'Tipo Documento' } },
  { path: 'documento', component: DocumentoComponent, canActivate:[AuthGuard], data: { title: 'Documento' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }

