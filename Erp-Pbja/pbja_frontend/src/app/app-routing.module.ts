import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
import { PlanificacionComponent } from './pages/views/reporte/planificacion/planificacion.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { WaraComponent } from './pages/views/wara/wara.component';
import { TipoFamiliaComponent } from './pages/views/tipo-familia/tipo-familia.component';
import { RankingComponent } from './pages/views/reporte/ranking/ranking.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'wara/:token', component: WaraComponent, data: {title: 'Wara' } },  
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },  
  { path: 'planificacion', component: PlanificacionComponent, canActivate:[AuthGuard], data: { title: 'Reportes Planificacion ' } },
  { path: 'tipoFamilia', component: TipoFamiliaComponent, canActivate:[AuthGuard], data: { title: 'Tipo Familia' } },
  { path: 'ranking', component: RankingComponent, canActivate:[AuthGuard], data: { title: 'Reportes Rankings ' } }
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
