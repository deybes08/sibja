import { TableroDepartamentoComponent } from './pages/views/tableroControl/tableroDepartamento/tableroDepartamento.component';
import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
import { PlanificacionComponent } from './pages/views/planificacion/planificacion.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { MonitoreoPagoNacionalComponent } from './pages/views/monitoreoPago/monitoreoPagoNacional/monitoreoPagoNacional.component'; 
import { MonitoreoPagoDepartamentoComponent } from './pages/views/monitoreoPago/monitoreoPagoDepartamento/monitoreoPagoDepartamento.component';
import { MonitoreoPagoProvinciaComponent } from './pages/views/monitoreoPago/monitoreoPagoProvincia/monitoreoPagoProvincia.component';
import { MonitoreoPagoMunicipioComponent } from './pages/views/monitoreoPago/monitoreoPagoMunicipio/monitoreoPagoMunicipio.component';
import { MonitoreoPagoRedSaludComponent } from './pages/views/monitoreoPago/monitoreoPagoRedSalud/monitoreoPagoRedSalud.component';
import { MonitoreoPagoEstablecimientoComponent } from './pages/views/monitoreoPago/monitoreoPagoEstablecimiento/monitoreoPagoEstablecimiento.component';
import { MonitoreoPagoMedicoComponent } from './pages/views/monitoreoPago/monitoreoPagoMedico/monitoreoPagoMedico.component';
import { SeguimientoActPagGeneralComponent } from './pages/views/seguimientoActPag/seguimientoActPagGeneral/seguimientoActPagGeneral.component';
import { SeguimientoActPagDepartamentoComponent } from './pages/views/seguimientoActPag/seguimientoActPagDepartamento/seguimientoActPagDepartamento.component';
import { SeguimientoActPagProvinciaComponent } from './pages/views/seguimientoActPag/seguimientoActPagProvincia/seguimientoActPagProvincia.component';
import { SeguimientoActPagMunicipioComponent } from './pages/views/seguimientoActPag/seguimientoActPagMunicipio/seguimientoActPagMunicipio.component';
import { SeguimientoActPagRedSaludComponent } from './pages/views/seguimientoActPag/seguimientoActPagRedSalud/seguimientoActPagRedSalud.component';
import { SeguimientoActPagEstablecimientoComponent } from './pages/views/seguimientoActPag/seguimientoActPagEstablecimiento/seguimientoActPagEstablecimiento.component';

import { KardexbeneficiarioComponent } from './pages/views/kardexbeneficiario/kardexbeneficiario.component';
import { ObservacionActComponent } from './pages/views/activacion/observacionAct/observacionAct.component';

import { TableroControlComponent } from './pages/views/tableroControl/tableroNacional/tableroControl.component';
import { DeudaEstablecimientoRedSaludComponent } from './pages/views/activacion/deudaEstablecimientoRedSalud/deudaEstablecimientoRedSalud.component';
import { DeudaEstablecimientoDeptoComponent } from './pages/views/activacion/deudaEstablecimientoDepto/deudaEstablecimientoDepto.component';
import { SeguimientoObsActRedSaludComponent } from './pages/views/activacion/seguimientoObsActRedSalud/seguimientoObsActRedSalud.component';
import { SeguimientoObsActDeptoComponent } from './pages/views/activacion/seguimientoObsActDepto/seguimientoObsActDepto.component';
import { PersonaBJAComponent } from './pages/views/kardexbeneficiario/beneficiarioBJA/beneficiarioBJA.component';


const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },  

  { path: 'tableroControl', component : TableroControlComponent, canActivate:[AuthGuard], data: { title: 'Tablero Control' } },

  { path: 'monitoreoPagoNacional', component: MonitoreoPagoNacionalComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago Nacional' } },
  { path: 'monitoreoPagoDepartamento', component: MonitoreoPagoDepartamentoComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago por Departamentos' } },
  { path: 'monitoreoPagoProvincia', component: MonitoreoPagoProvinciaComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago por Provincia' } },
  { path: 'monitoreoPagoMunicipio', component: MonitoreoPagoMunicipioComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago por Municipio' } },
  { path: 'monitoreoPagoRedSalud', component: MonitoreoPagoRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago por Red Salud' } },
  { path: 'monitoreoPagoEstablecimiento', component: MonitoreoPagoEstablecimientoComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago por Establecimiento' } },
  { path: 'monitoreoPagoMedico', component: MonitoreoPagoMedicoComponent, canActivate:[AuthGuard], data: { title: 'Monitoreo Pago por Medico' } },

  { path: 'seguimientoActPagGeneral', component: SeguimientoActPagGeneralComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago General' } },
  { path: 'seguimientoActPagDepartamento', component: SeguimientoActPagDepartamentoComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Departamento' } },
  { path: 'seguimientoActPagProvincia', component: SeguimientoActPagProvinciaComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Provincia' } },
  { path: 'seguimientoActPagMunicipio', component: SeguimientoActPagMunicipioComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Municipio' } },
  { path: 'seguimientoActPagRedSalud', component: SeguimientoActPagRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Activacion Pago Red Salud' } },
  { path: 'seguimientoActPagEstablecimiento', component: SeguimientoActPagEstablecimientoComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Ativacion Pago Establecimiento' } },

  { path: 'planificacionDepartamento', component: PlanificacionComponent, canActivate:[AuthGuard], data: { title: 'Planificacion por Departamento ' } },

  { path: 'kardexbeneficiario', component: KardexbeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Kardex Beneficiario ' } },
  
  { path: 'observacionActivacion', component: ObservacionActComponent, canActivate:[AuthGuard], data: { title: 'Observacion Activacion ' } },
  { path: 'seguimientoObsActDepto', component: SeguimientoObsActDeptoComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento OBS Activacion Depto' } },
  { path: 'seguimientoObsActRedSalud', component: SeguimientoObsActRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento OBS Activacion Red Salud' } },
  { path: 'deudaEstablecimientoDepto', component: DeudaEstablecimientoDeptoComponent, canActivate:[AuthGuard], data: { title: 'Deuda Establecimiento Depto' } },
  { path: 'deudaEstablecimientoRedSalud', component: DeudaEstablecimientoRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Deuda Establecimiento Red Salud' } }, 
  { path: 'tableroControlDepartamento', component: TableroDepartamentoComponent, canActivate:[AuthGuard], data: { title: 'Deuda Establecimiento Red Salud' } },
  { path: 'PersonaBJA', component: PersonaBJAComponent, canActivate:[AuthGuard], data: { title: 'Persona BJA' } }

];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
