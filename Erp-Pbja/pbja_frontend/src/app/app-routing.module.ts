import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { HomeComponent } from './pages/views/home/home.component';
import { TipoFamiliaComponent } from './pages/views/tipo-familia/tipo-familia.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';
import { WaraComponent } from './pages/views/wara/wara.component';
//
import { CausaComponent } from './pages/views/causa/causa.component';
import { ProductoComponent } from './pages/views/producto/producto.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'wara/:token', component: WaraComponent, data: {title: 'Wara' } },
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'tipoFamilia', component: TipoFamiliaComponent, canActivate:[AuthGuard], data: { title: 'Tipo Familia' } },
  { path: 'causa', component: CausaComponent, canActivate: [AuthGuard], data: { title: 'Causa' } },
  { path: 'producto', component: ProductoComponent, canActivate: [AuthGuard], data: { title: 'Producto' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
