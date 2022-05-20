import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
import { PlanificacionComponent } from './pages/views/planificacion/planificacion.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { RankingPagoNacionalComponent } from './pages/views/rankingPago/rankingPagoNacional/rankingPagoNacional.component'; 
import { RankingPagoDepartamentoComponent } from './pages/views/rankingPago/rankingPagoDepartamento/rankingPagoDepartamento.component';
import { RankingPagoProvinciaComponent } from './pages/views/rankingPago/rankingPagoProvincia/rankingPagoProvincia.component';
import { RankingPagoMunicipioComponent } from './pages/views/rankingPago/rankingPagoMunicipio/rankingPagoMunicipio.component';
import { RankingPagoRedSaludComponent } from './pages/views/rankingPago/rankingPagoRedSalud/rankingPagoRedSalud.component';
import { RankingPagoEstablecimientoComponent } from './pages/views/rankingPago/rankingPagoEstablecimiento/rankingPagoEstablecimiento.component';
import { RankingPagoMedicoComponent } from './pages/views/rankingPago/rankingPagoMedico/rankingPagoMedico.component';
import { SeguimientoActPagGeneralComponent } from './pages/views/seguimientoActPag/seguimientoActPagGeneral/seguimientoActPagGeneral.component';
import { SeguimientoActPagDepartamentoComponent } from './pages/views/seguimientoActPag/seguimientoActPagDepartamento/seguimientoActPagDepartamento.component';
import { SeguimientoActPagProvinciaComponent } from './pages/views/seguimientoActPag/seguimientoActPagProvincia/seguimientoActPagProvincia.component';
import { SeguimientoActPagMunicipioComponent } from './pages/views/seguimientoActPag/seguimientoActPagMunicipio/seguimientoActPagMunicipio.component';
import { SeguimientoActPagRedSaludComponent } from './pages/views/seguimientoActPag/seguimientoActPagRedSalud/seguimientoActPagRedSalud.component';
import { SeguimientoActPagEstablecimientoComponent } from './pages/views/seguimientoActPag/seguimientoActPagEstablecimiento/seguimientoActPagEstablecimiento.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },  
  { path: 'planificacionDepartamento', component: PlanificacionComponent, canActivate:[AuthGuard], data: { title: 'Planificacion por Departamento ' } },
  //rankign de pagos disgragado//
  { path: 'rankingPagoNacional', component: RankingPagoNacionalComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago Nacional' } },
  { path: 'rankingPagoDepartamento', component: RankingPagoDepartamentoComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago por Departamentos' } },
  { path: 'rankingPagoProvincia', component: RankingPagoProvinciaComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago por Provincia' } },
  { path: 'rankingPagoMunicipio', component: RankingPagoMunicipioComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago por Municipio' } },
  { path: 'rankingPagoRedSalud', component: RankingPagoRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago por Red Salud' } },
  { path: 'rankingPagoEstablecimiento', component: RankingPagoEstablecimientoComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago por Establecimiento' } },
  { path: 'rankingPagoMedico', component: RankingPagoMedicoComponent, canActivate:[AuthGuard], data: { title: 'Ranking Pago por Medico' } },
  //seguimiento activacion pagos
  { path: 'seguimientoActPagGeneral', component: SeguimientoActPagGeneralComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago General' } },
  { path: 'seguimientoActPagDepartamento', component: SeguimientoActPagDepartamentoComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Departamento' } },
  { path: 'seguimientoActPagProvincia', component: SeguimientoActPagProvinciaComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Provincia' } },
  { path: 'seguimientoActPagMunicipio', component: SeguimientoActPagMunicipioComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Municipio' } },
  { path: 'seguimientoActPagRedSalud', component: SeguimientoActPagRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Red Salud' } },
  { path: 'seguimientoActPagEstablecimiento', component: SeguimientoActPagEstablecimientoComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Ativacion Pago Establecimiento' } }

];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
