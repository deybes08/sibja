import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { ChatComponent } from './pages/views/chat/chat.component';
import { HomeComponent } from './pages/views/home/home.component';
import { BeneficiarioComponent } from './pages/views/beneficiario/beneficiario.component';
import { RegistrobeneficiarioComponent } from './pages/views/registrobeneficiario/registrobeneficiario.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { VerificacionbeneficiarioComponent } from './pages/views/verificacionbeneficiario/verificacionbeneficiario.component';
import { WaraComponent } from './pages/views/wara/wara.component';
import { ObservacionbeneficiarioComponent } from './pages/views/observacionbeneficiario/observacionbeneficiario.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'wara/:token', component: WaraComponent, data: {title: 'Wara' } },  
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },  
  { path: 'chat', component: ChatComponent, canActivate:[AuthGuard], data: { title: 'Chat ' } },
  { path: 'beneficiario', component: BeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Listar Beneficiarios ' } },
  { path: 'registrobeneficiario', component: RegistrobeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Registro Beneficiario ' } },
  { path: 'verificacionbeneficiario', component: VerificacionbeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Verificacion Beneficiario ' } },
  { path: 'observacionbeneficiario', component: ObservacionbeneficiarioComponent, canActivate:[AuthGuard], data: { title: 'Observacion Beneficiario ' } }
  
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
