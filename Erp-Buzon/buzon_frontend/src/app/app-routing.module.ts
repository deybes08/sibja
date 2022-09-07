import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
import { BeneficiarioComponent } from './pages/views/beneficiario/beneficiario.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { WaraComponent } from './pages/views/wara/wara.component';
import { RegistrobeneficiarioComponent } from './pages/views/beneficiario/registrobeneficiario/registrobeneficiario.component';
import { VerificacionbeneficiarioComponent } from './pages/views/beneficiario/verificacionbeneficiario/verificacionbeneficiario.component';
import { SeguimientobeneficiarioComponent } from './pages/views/beneficiario/seguimientobeneficiario/seguimientobeneficiario.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'wara/:token', component: WaraComponent, data: {title: 'Wara' } },  
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },  
  { path: 'beneficiario', component: BeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Listar Beneficiarios ' } },
  { path: 'registrobeneficiario', component: RegistrobeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Registro Beneficiario ' } },
  { path: 'verificacionbeneficiario', component: VerificacionbeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Verificacion Beneficiario ' } },
  { path: 'seguimientobeneficiario', component: SeguimientobeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Seguimiento Beneficiario ' } }
  
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
