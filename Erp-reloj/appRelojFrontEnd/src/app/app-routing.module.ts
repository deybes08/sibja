import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
//import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { HomeComponent } from './pages/views/home/home.component';
import { MarcadorComponent } from './pages/views/marcador/marcador.component';
import { FacialComponent } from './pages/views/faciales/faciales.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { MarcadosComponent } from './pages/views/marcados/marcados.component';
// Home

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'marcadores', component: MarcadorComponent, canActivate: [AuthGuard], data: { title: 'Marcadores' } },
  { path: 'faciales', component: FacialComponent, canActivate: [AuthGuard], data: { title: 'Faciales' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate: [AuthGuard], data: { title: 'Faciales' } },
  { path: 'marcados', component: MarcadosComponent, canActivate: [AuthGuard], data: { title: 'Marcados' } },
  { path: 'marcados/page/:page/:idmarcador', component: MarcadosComponent, data: { title: 'Empleado' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
