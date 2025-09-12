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
import { ObservacionAtendidaActRedSaludComponent } from './pages/views/activacion/observacionAtendidaActRedSalud/observacionAtendidaActRedSalud.component';
import { ObservacionAtendidaActDeptoComponent } from './pages/views/activacion/observacionAtendidaActDepto/observacionAtendidaActDepto.component';
import { TableroDepartamentoComponent } from './pages/views/tableroControl/tableroDepartamento/tableroDepartamento.component';
import { SeguimientoObservacionActComponent } from './pages/views/activacion/seguimientoObservacionAct/seguimientoObservacionAct.component';
import { DetalleActivacionBeneficiarioComponent } from './pages/views/activacion/detalleActivacionBeneficiario/detalleActivacionBeneficiario.component';
import { NuevosPaquetesHabilitadosComponent } from './pages/views/suppv/nuevos-paquetes-habilitados/nuevos-paquetes-habilitados.component';
import { SeguimientoPaquetesHabilitadosComponent } from './pages/views/suppv/seguimiento-paquetes-habilitados/seguimiento-paquetes-habilitados.component';
import { ObservacionAtendidaActResumenComponent } from './pages/views/activacion/observacionAtendidaActResumen/observacionAtendidaActResumen.component';
import { MontoInversionPaquetesHabilitadosEntregadosComponent } from './pages/views/suppv/montoInversionPaquetesHabilitadosEntregados/montoInversionPaquetesHabilitadosEntregados.component';
import { PaquetesEntregadosComponent } from './pages/views/suppv/paquetesEntregados/paquetesEntregados.component';
import { PaquetesHabilitadosComponent } from './pages/views/suppv/paquetesHabilitados/paquetesHabilitados.component';
import { MujeresGestantesHabilitadasComponent } from './pages/views/suppv/mujeresGestantesHabilitadas/mujeresGestantesHabilitadas.component';
import { SeguimientoPaquetesHabilitadosEntregadosComponent } from './pages/views/suppv/seguimiento-paquetes-habilitados-entregados/seguimiento-paquetes-habilitados-entregados.component';
import { BeneficiaryComponent } from './pages/views/observations/beneficiary/beneficiary.component';
import { ActividadesComponent } from './pages/views/actividades/actividades.component';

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
  { path: 'observacionAtendidaActResumen', component: ObservacionAtendidaActResumenComponent, canActivate:[AuthGuard], data: { title: 'Observaciones Atendidas Resumen General' } },
  { path: 'observacionAtendidaActDepto', component: ObservacionAtendidaActDeptoComponent, canActivate:[AuthGuard], data: { title: 'Observaciones Atendidas Activacion Depto' } },
  { path: 'observacionAtendidaActRedSalud', component: ObservacionAtendidaActRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Observaciones Atendidas Activacion Red Salud' } },
  { path: 'deudaEstablecimientoDepto', component: DeudaEstablecimientoDeptoComponent, canActivate:[AuthGuard], data: { title: 'Deuda Establecimiento Depto' } },
  { path: 'deudaEstablecimientoRedSalud', component: DeudaEstablecimientoRedSaludComponent, canActivate:[AuthGuard], data: { title: 'Deuda Establecimiento Red Salud' } }, 
  { path: 'tableroControlDepartamento', component: TableroDepartamentoComponent, canActivate:[AuthGuard], data: { title: 'Deuda Establecimiento Red Salud' } },
  { path: 'seguimientoObservacionAct', component: SeguimientoObservacionActComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Observacion Activacion' } },
  { path: 'detalleActivacionBeneficiario', component: DetalleActivacionBeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Detalle Activacion Beneficiario' } },

  { path: 'nuevosPaquetesHabilitados', component: NuevosPaquetesHabilitadosComponent, canActivate:[AuthGuard], data: { title: 'Nuevos Paquetes Habilitados Suppv' } },
  { path: 'seguimientoPaquetesHabilitados', component: SeguimientoPaquetesHabilitadosComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Paquetes Habilitados Suppv' } },
  { path: 'mujeresGestantesHabilitadas', component: MujeresGestantesHabilitadasComponent, canActivate:[AuthGuard], data: { title: 'Mujeres Gestantes Habilitadas SUPPV' } },
  { path: 'paquetesHabilitados', component: PaquetesHabilitadosComponent, canActivate:[AuthGuard], data: { title: 'Paquetes Habilitados SUPPV' } },
  { path: 'paquetesEntregados', component: PaquetesEntregadosComponent, canActivate:[AuthGuard], data: { title: 'Paquetes Entregados SUPPV' } },
  { path: 'montoInversionPaquetesHabilitadosEntregados', component: MontoInversionPaquetesHabilitadosEntregadosComponent, canActivate:[AuthGuard], data: { title: 'Monto Inversion Paquetes Habilitados - Entregados SUPPV' } },
  { path: 'seguimientoPaquetesHabilitadosEntregados', component: SeguimientoPaquetesHabilitadosEntregadosComponent, canActivate:[AuthGuard], data: { title: 'Cobertura Paquetes Entregados - Habilitados SUPPV' } },

  ///module observations
  { path: 'observacionBeneficiarios', component: BeneficiaryComponent, canActivate: [AuthGuard], data: { title: 'Observacion Beneficiarios'} },

  //Reportes Operaciones
  { path: 'actividades', component: ActividadesComponent, canActivate: [AuthGuard], data: { title: 'Actividades'} },
  
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
