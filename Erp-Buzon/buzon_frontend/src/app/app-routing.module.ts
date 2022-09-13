import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { WaraComponent } from './pages/views/wara/wara.component';
import {ReclamoComponent} from './pages/views/reclamo/reclamo.component';
import {ListaReclamosComponent} from './pages/views/reclamo/lista-reclamos/lista-reclamos.component';
import {ReporteReclamosComponent} from './pages/views/reclamo/reporte-reclamos/reporte-reclamos.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'wara/:token', component: WaraComponent, data: {title: 'Wara' } },
  { path: 'usuario', component: UsuarioComponent, canActivate: [AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate: [AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate: [AuthGuard], data: {title: 'Home' } },
  { path: 'formularioReclamos', component: ReclamoComponent, canActivate: [AuthGuard], data: {title: 'Formulario de Reclamos' } },
  { path: 'listaReclamos', component: ListaReclamosComponent, canActivate: [AuthGuard], data: {title: 'Listado de Reclamos Realizados' } },
  { path: 'reporteReclamos', component: ReporteReclamosComponent, canActivate: [AuthGuard], data: {title: 'Reporte Reclamos' } }
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
