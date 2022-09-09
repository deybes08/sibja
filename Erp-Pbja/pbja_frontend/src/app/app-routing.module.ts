import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { CausaComponent } from './pages/views/causa/causa.component';
import { ConvenioSedemComponent } from './pages/views/convenio-sedem/convenio-sedem.component';
import { HomeComponent } from './pages/views/home/home.component';
import { ProductoComponent } from './pages/views/producto/producto.component';
import { TipoFamiliaComponent } from './pages/views/tipo-familia/tipo-familia.component';
import { TipoPaqueteComponent } from './pages/views/tipo-paquete/tipo-paquete.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { PaqueteComponent } from './pages/views/paquete/paquete.component';
import { PaqueteDepartamentoComponent } from './pages/views/paquete-departamento/paquete-departamento.component';
import { TipoPuntoDistribucionComponent } from './pages/views/tipo-punto-distribucion/tipo-punto-distribucion.component';
import { ParentescoComponent } from './pages/views/parentesco/parentesco.component';
import { TitularSuppvComponent } from './pages/views/titular-suppv/titular-suppv.component';
import { PuntoDistribucionComponent } from './pages/views/punto-distribucion/punto-distribucion.component';
import { BeneficiarioComponent } from './pages/views/beneficiario/beneficiario.component';
import { TipoBeneficiarioComponent } from './pages/views/tipo-beneficiario/tipo-beneficiario.component';
import { AdministradorSuppvComponent } from './pages/views/administrador-suppv/administrador-suppv.component';
import { TipoEmbarazoComponent } from './pages/views/tipo-embarazo/tipo-embarazo.component';
import { ReclamoComponent } from './pages/views/reclamo/reclamo.component';
import { ListarReclamosComponent } from './pages/views/listar-reclamos/listar-reclamos.component';

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'tipoFamilia', component: TipoFamiliaComponent, canActivate:[AuthGuard], data: { title: 'Tipo Familia' } },
  { path: 'causa', component: CausaComponent, canActivate: [AuthGuard], data: { title: 'Causa' } },
  { path: 'producto', component: ProductoComponent, canActivate: [AuthGuard], data: { title: 'Producto' } },
  { path: 'tipoPaquete', component: TipoPaqueteComponent, canActivate: [AuthGuard], data: { title: 'Tipo Paquete' } },
  { path: 'convenioSedem', component: ConvenioSedemComponent, canActivate: [AuthGuard], data: { title: 'Convenio Sedem' } },
  { path: 'paquete', component: PaqueteComponent, canActivate: [AuthGuard], data: { title: 'Paquete' } },
  { path: 'paqueteDepartamento', component: PaqueteDepartamentoComponent, canActivate: [AuthGuard], data: { title: 'Paquete Departamento' } },
  { path: 'tipoPuntoDistribucion', component: TipoPuntoDistribucionComponent, canActivate: [AuthGuard], data: { title: 'Tipo Punto Distribucion' } },
  { path: 'parentesco', component: ParentescoComponent, canActivate: [AuthGuard], data: { title: 'Parentesco' } },
  //{ path: 'titularSuppv', component: TitularSuppvComponent, canActivate: [AuthGuard], data: { title: 'Titular SUPPV' } },
  { path: 'titularSuppv/:idsubsidio', component: TitularSuppvComponent, canActivate: [AuthGuard], data: { title: 'Titular SUPPV' } },
  { path: 'puntoDistribucion', component: PuntoDistribucionComponent, canActivate: [AuthGuard], data: { title: 'Punto Distribucion' } },
  { path: 'beneficiario', component: BeneficiarioComponent, canActivate: [AuthGuard], data: { title: 'Beneficiario' } },
  { path: 'tipoBeneficiario', component: TipoBeneficiarioComponent, canActivate: [AuthGuard], data: { title: 'Tipo Beneficiario' } },
  //{ path: 'administradorSuppv', component: AdministradorSuppvComponent, canActivate: [AuthGuard], data: { title: 'Administrador Suppv' } },
  { path: 'administradorSuppv/:ipdersona', component: AdministradorSuppvComponent, canActivate: [AuthGuard], data: { title: 'Administrador Suppv' } },
  { path: 'tipoEmbarazo', component: TipoEmbarazoComponent, canActivate: [AuthGuard], data: { title: 'Tipo Embarazo' } },
  { path: 'formularioReclamo', component: ReclamoComponent, canActivate: [AuthGuard], data: { title: 'Formulario de Reclamo' } },
  { path: 'listaReclamos', component: ListarReclamosComponent, canActivate: [AuthGuard], data: { title: 'Listado de Reclamos' } }
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
