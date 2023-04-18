import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { CargoComponent } from './pages/views/cargo/cargo.component';
import { DireccionesAdministrativasComponent } from './pages/views/direcciones_administrativas/direcciones-administrativas.component';
import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { FuentefinanciamientoComponent } from './pages/views/fuentefinanciamiento/fuentefinanciamiento.component';
import { HomeComponent } from './pages/views/home/home.component';
import { OrganigramaComponent } from './pages/views/organigrama/organigrama.component';
import { OrganigramaDetalleComponent } from './pages/views/organigrama_detalle/organigrama-detalle.component';
import { PuestoComponent } from './pages/views/puesto/puesto.component';
import { UnidadorganizacionalComponent } from './pages/views/unidad_organizacional/unidadorganizacional.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { EscalasalarialComponent } from './pages/views/escalasalarial/escalasalarial.component';
import { CategoriaComponent } from './pages/views/categoria/categoria.component';
import { OrganofinanciadorComponent } from './pages/views/organofinanciador/organofinanciador.component';
import { DetalleescalasalarialComponent } from './pages/views/detalleescalasalarial/detalleescalasalarial.component';
// Home



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'entidad', component: EntidadComponent, canActivate:[AuthGuard], data: {title: 'Entidad' } },
  { path: 'cargo', component: CargoComponent, canActivate:[AuthGuard], data: {title: 'Cargos' } },
  { path: 'puesto', component: PuestoComponent, canActivate:[AuthGuard], data: {title: 'Puestos' } },
  { path: 'perfil', component: PerfilusuarioComponent , canActivate:[AuthGuard], data: {title: 'Perfil' } },
  { path: 'direcciones_administrativas', component: DireccionesAdministrativasComponent , canActivate:[AuthGuard], data: {title: 'Direcciones Administrativas' } },
  { path: 'unidad_organizacional', component: UnidadorganizacionalComponent , canActivate:[AuthGuard], data: {title: 'Unidad Organizacional' } },
  { path: 'organigrama', component: OrganigramaComponent , canActivate:[AuthGuard], data: {title: 'Organigrama' } },
  { path: 'organigrama_detalle', component: OrganigramaDetalleComponent, canActivate:[AuthGuard], data: { title: 'Organigrama Detalle' } },
  { path: 'puestos/page/:page/:descripcion', component: PuestoComponent, data: { title: 'Puestos' } },
  { path: 'cargos/page/:page/:descripcion', component: CargoComponent, data: { title: 'Cargos' } },
  { path: 'direcciones_administrativas/page/:page/:descripcion', component: DireccionesAdministrativasComponent, data: { title: 'Direcciones Administrativas' } },
  { path: 'unidad_organizacional/page/:idda/:page/:descripcion', component: UnidadorganizacionalComponent, data: { title: 'Unidad Organizacional' } },
  { path: 'fuentefinanciamiento', component: FuentefinanciamientoComponent , canActivate:[AuthGuard], data: {title: 'Fuente Financiamiento' } },
  { path: 'escalasalarial', component: EscalasalarialComponent , canActivate:[AuthGuard], data: {title: 'Escala Salarial' } },
  { path: 'categoria', component: CategoriaComponent , canActivate:[AuthGuard], data: {title: 'Categorias' } },
  { path: 'organofinanciador', component: OrganofinanciadorComponent , canActivate:[AuthGuard], data: {title: 'Organo Financiador' } },
  { path: 'detalleescalasalarial', component: DetalleescalasalarialComponent , canActivate:[AuthGuard], data: {title: 'Detalle Escala Salarial' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
