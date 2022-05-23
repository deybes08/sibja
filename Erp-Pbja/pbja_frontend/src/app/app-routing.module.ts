import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
import { TipoFamiliaComponent } from './pages/views/tipo-familia/tipo-familia.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
<<<<<<< HEAD
<<<<<<< HEAD
import { WaraComponent } from './pages/views/wara/wara.component';
=======
>>>>>>> 0c39b99023c75cebee1f65edd8614bd136707d43
//
import { CausaComponent } from './pages/views/causa/causa.component';
import { ProductoComponent } from './pages/views/producto/producto.component';
import { TipoPaqueteComponent } from './pages/views/tipo-paquete/tipo-paquete.component';
import { ConvenioSedemComponent } from './pages/views/convenio-sedem/convenio-sedem.component';

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
<<<<<<< HEAD
  { path: 'wara/:token', component: WaraComponent, data: {title: 'Wara' } },
=======



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
>>>>>>> e0af6607b66b6b1e80659c69ebff28e21bcde48f
=======
>>>>>>> 0c39b99023c75cebee1f65edd8614bd136707d43
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'tipoFamilia', component: TipoFamiliaComponent, canActivate:[AuthGuard], data: { title: 'Tipo Familia' } },
  { path: 'causa', component: CausaComponent, canActivate: [AuthGuard], data: { title: 'Causa' } },
  { path: 'producto', component: ProductoComponent, canActivate: [AuthGuard], data: { title: 'Producto' } },
  { path: 'tipoPaquete', component: TipoPaqueteComponent, canActivate: [AuthGuard], data: { title: 'Tipo Paquete' } },
  { path: 'convenioSedem', component: ConvenioSedemComponent, canActivate: [AuthGuard], data: { title: 'Convenio Sedem' } }
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
