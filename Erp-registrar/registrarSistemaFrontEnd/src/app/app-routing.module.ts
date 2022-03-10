import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { AsignacionRedsaludCentrosaludComponent } from './pages/views/asignacion-redsalud-centrosalud/asignacion-redsalud-centrosalud.component';
import { CentroSaludComponent } from './pages/views/centro-salud/centro-salud.component';
import { ChatComponent } from './pages/views/chat/chat.component';
import { DatospruebaComponent } from './pages/views/datosPostulante/datosprueba.component';
import { DepartamentoComponent } from './pages/views/departamento/departamento.component';
import { EntidadComponent } from './pages/views/entidad/entidad.component';
import { GestionComponent } from './pages/views/gestion/gestion.component';
import { HomeComponent } from './pages/views/home/home.component';
import { MenuComponent } from './pages/views/menu/menu.component';
import { MunicipioComponent } from './pages/views/municipio/municipio.component';
import { PermisoComponent } from './pages/views/permiso/permiso.component';
import { PersonaComponent } from './pages/views/persona/persona.component';
import { ProvinciaComponent } from './pages/views/provincia/provincia.component';
import { RedSaludComponent } from './pages/views/red-salud/red-salud.component';
import { RolComponent } from './pages/views/rol/rol.component';
import { SistemaComponent } from './pages/views/sistema/sistema.component';
import { SubmenuComponent } from './pages/views/submenu/submenu.component';
// Home
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';



const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  
  { path: 'menu', component: MenuComponent, canActivate: [AuthGuard], data: { title: 'Menu' } },
  { path: 'submenu', component: SubmenuComponent, canActivate: [AuthGuard], data: { title: 'Sub Menu' } },
  { path: 'rol', component: RolComponent, canActivate: [AuthGuard], data: { title: 'Rol' } },

  { path: 'chat', component: ChatComponent, canActivate:[AuthGuard], data: { title: 'Chat ' } },
  { path: 'persona', component: PersonaComponent, canActivate: [AuthGuard], data: { title: 'Personas' } },
  { path: 'permiso', component: PermisoComponent, canActivate: [AuthGuard], data: { title: 'Permisos' } },
  { path: 'sistema', component: SistemaComponent, canActivate: [AuthGuard], data: { title: 'Sistemas' } },
  { path: 'datosprueba', component: DatospruebaComponent, canActivate: [AuthGuard], data: { title: 'Datos Prueba' } },
  { path: 'entidad', component: EntidadComponent, canActivate: [AuthGuard], data: { title: 'Entidad' } },
  { path: 'persona/page/:page/:nombre', component: PersonaComponent, data: { title: 'Personas mias' } },
  { path: 'gestion', component: GestionComponent, canActivate: [AuthGuard], data: { title: 'Gestion' } },
  { path: 'departamento', component: DepartamentoComponent, canActivate: [AuthGuard], data: { title: 'Departamento' } },
  { path: 'provincia', component: ProvinciaComponent, canActivate: [AuthGuard], data: { title: 'Provincia' } },
  { path: 'municipio', component: MunicipioComponent, canActivate: [AuthGuard], data: { title: 'Municipio' } },
  { path: 'centro_salud', component: CentroSaludComponent, canActivate: [AuthGuard], data: { title: 'Centro Salud' } },
  { path: 'red_salud', component: RedSaludComponent, canActivate: [AuthGuard], data: { title: 'Red de Salud' } },
  { path: 'asignacion_redsalud_centrosalud', component: AsignacionRedsaludCentrosaludComponent, canActivate: [AuthGuard], data: { title: 'Asignacion C.S. a rede de salud' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
