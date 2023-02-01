import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { LoginComponent } from './pages/views/login/login.component';
import { BeneficiarioExtComponent } from './pages/views/beneficiarioExt/beneficiarioExt.component';

const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent, data: { title: 'LOGIN' }},
  //libre
  { path: 'consultarBeneficios', component: BeneficiarioExtComponent, data: { title: 'Beneficaria BJA' },  pathMatch: 'full' }
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
