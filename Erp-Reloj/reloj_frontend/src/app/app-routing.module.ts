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
import { MarcadosSpComponent } from './pages/views/marcados-sp/marcados-sp.component';
import { MarcadosScpComponent } from './pages/views/marcados-scp/marcados-scp.component';
import { MarcadosCbComponent } from './pages/views/marcados-cb/marcados-cb.component';
import { MarcadosToComponent } from './pages/views/marcados-to/marcados-to.component';
import { HoraIngresoComponent } from './pages/views/hora-ingreso/hora-ingreso.component';
import { DetalleHoraComponent } from './pages/views/detalle-hora/detalle-hora.component';
import { AsignacionHorasComponent } from './pages/views/asignacion-horas/asignacion-horas.component';
import { JustificativoComponent } from './pages/views/justificativo/justificativo.component';
import { TipoBoletasComponent } from './pages/views/tipo-boletas/tipo-boletas.component';
// Home

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'marcadores', component: MarcadorComponent, canActivate: [AuthGuard], data: { title: 'Marcadores' } },
  { path: 'faciales', component: FacialComponent, canActivate: [AuthGuard], data: { title: 'Faciales' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate: [AuthGuard], data: { title: 'Faciales' } },
  { path: 'marcados/page/:page/:idmarcador', component: MarcadosComponent, data: { title: 'Empleado' } },
  
  // TODO Marcados
  { path: 'marcados', component: MarcadosComponent, canActivate: [AuthGuard], data: { title: 'Nacional y Departamental La Paz' } },
  { path: 'marcadosSP', component: MarcadosSpComponent, data: { title: 'Marcados Sucre y Potosí' } },
  { path: 'marcadosScP', component: MarcadosScpComponent, data: { title: 'Marcados Santa Cruz y Pando' } },
  { path: 'marcadosCB', component: MarcadosCbComponent, data: { title: 'Marcados Cochabamba y Beni' } },
  { path: 'marcadosTO', component: MarcadosToComponent, data: { title: 'Marcados Tarija y Oruro' } },
  { path: 'horaIngreso', component: HoraIngresoComponent, data: { title: 'Hora Ingreso' } },
  { path: 'detalleHora', component: DetalleHoraComponent, data: { title: 'Detalle Hora' } },
  { path: 'asignacionHora', component: AsignacionHorasComponent, data: { title: 'Asignación de hora' } },

  // TODO Justificativo
  { path: 'justificativo', component: JustificativoComponent, data: { title: 'Justificativo' } },
  { path: 'tipoBoleta', component: TipoBoletasComponent, data: { title: 'Tipo Boletas' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
