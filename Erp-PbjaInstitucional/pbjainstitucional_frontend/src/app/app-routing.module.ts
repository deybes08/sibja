import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

// Home
import { BeneficiarioExtComponent } from './pages/views/beneficiarioExt/beneficiarioExt.component';

const routes: Routes = [
  { path: '', redirectTo: 'consultarBeneficios', pathMatch: 'full' }, 
  //beneficiarioExt
  { path: 'consultarBeneficios', component: BeneficiarioExtComponent, data: { title: 'Beneficaria BJA' },  pathMatch: 'full' }

];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
