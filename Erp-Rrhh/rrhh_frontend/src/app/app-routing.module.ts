import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { AutorizarPermisosComponent } from './pages/views/autorizar-permisos/autorizar-permisos.component';
import { CasComponent } from './pages/views/cas/cas.component';
import { ComisionestudioComponent } from './pages/views/comisionestudio/comisionestudio.component';
import { CondicionlaboralComponent } from './pages/views/condicionlaboral/condicionlaboral.component';
import {
  GestorArchivosCondicionLaboralComponent
} from './pages/views/condicionlaboral/gestor-archivos-condicion-laboral/gestor-archivos-condicion-laboral.component';
import { CursoComponent } from './pages/views/curso/curso.component';
import { DetalleRequisitoComponent } from './pages/views/detalle-requisito/detalle-requisito.component';
import { DocumentoAsignacionComponent } from './pages/views/documento-asignacion/documento-asignacion.component';
import { DocumentoComponent } from './pages/views/documento/documento.component';
import { EmpleadoComponent } from './pages/views/empleado/empleado.component';
import { ExperienciaLaboralComponent } from './pages/views/experiencia-laboral/experiencia-laboral.component';
import { GestorArchivosComponent } from './pages/views/experiencia-laboral/gestor-archivos/gestor-archivos.component';
import { FilepersonalComponent } from './pages/views/filepersonal/filepersonal.component';
import { FuentefinanciamientoComponent } from './pages/views/fuentefinanciamiento/fuentefinanciamiento.component';
import { GeneroComponent } from './pages/views/genero/genero.component';
import { HomeComponent } from './pages/views/home/home.component';
import { InfraestructuraComponent } from './pages/views/infraestructura/infraestructura.component';
import { InstitucionComponent } from './pages/views/institucion/institucion.component';
import { KardexfuncionarioComponent } from './pages/views/kardexfuncionario/kardexfuncionario.component';
import { KardexlicenciasComponent } from './pages/views/kardexlicencias/kardexlicencias.component';
import { KardexpersonalComponent } from './pages/views/kardexpersonal/kardexpersonal.component';
import { KpermisosComponent } from './pages/views/kpermisos/kpermisos.component';
import { MemorandumOtrosComponent } from './pages/views/memorandum-otros/memorandum-otros.component';
import { GestorArchivosMemorandumComponent } from './pages/views/memorandum/gestor-archivos-memorandum/gestor-archivos-memorandum.component';
import { MemorandumComponent } from './pages/views/memorandum/memorandum.component';
import { ModalidadComponent } from './pages/views/modalidad/modalidad.component';
import { OficinaComponent } from './pages/views/oficina/oficina.component';
import { AutorizarPermisosEspecialesComponent } from './pages/views/permisosespeciales/autorizar-permisos/autorizar-permisos-especiales.component';
import { ListarPermisosComponent } from './pages/views/permisosespeciales/listar-permisos.component';
import { PisoComponent } from './pages/views/piso/piso.component';
import { ReporteAcefaliasComponent } from './pages/views/reportes-personal/reporteAcefalias/reporte-acefalias.component';
import { ReporteAcefaliasMunicipiosComponent } from './pages/views/reportes-personal/reporteAcefaliasMunicipios/reporte-acefalias-municipios.component';
import { ReporteGeneralComponent } from './pages/views/reportes-personal/reporteGeneral/reporte-general.component';
import { ReportePersonalAdministrativoComponent } from './pages/views/reportes-personal/reportePersonalAdministrativo/reporte-personal-administrativo.component';
import { ReportePersonalMedicoComponent } from './pages/views/reportes-personal/reportePersonalMedico/reporte-personal-medico.component';
import { RequisitoComponent } from './pages/views/requisito/requisito.component';
import { TipoPermisoComponent } from './pages/views/tipo-permiso/tipo-permiso.component';
import { TipocontratoComponent } from './pages/views/tipocontrato/tipocontrato.component';
import { TipodocumentoComponent } from './pages/views/tipodocumento/tipodocumento.component';
import { TipomemorandumComponent } from './pages/views/tipomemorandum/tipomemorandum.component';
import { TituloComponent } from './pages/views/titulo/titulo.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { VacacionComponent } from './pages/views/vacacion/vacacion.component';
import { TipoAdendaComponent } from './pages/views/tipo-adenda/tipo-adenda.component';
import { ReporteComisionComponent } from './pages/views/reportes-personal/reportePersonalAdministrativoComisiones/reporte-comision.component';

// Home


const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  { path: 'kpermisos', component: KpermisosComponent, canActivate:[AuthGuard], data: {title: 'Kardex Permisos' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'empleado', component: EmpleadoComponent, canActivate: [AuthGuard], data: { title: 'Entidad' } },
  { path: 'tipodocumento', component: TipodocumentoComponent, canActivate: [AuthGuard], data: { title: 'Tipo Documento' } },
  { path: 'genero', component: GeneroComponent, canActivate: [AuthGuard], data: { title: 'Genero' } },
  { path: 'filepersonal', component: FilepersonalComponent, canActivate: [AuthGuard], data: { title: 'File Personal' } },
  { path: 'vacacion', component: VacacionComponent, canActivate: [AuthGuard], data: { title: 'Vacacion' } },
  { path: 'empleado/page/:page/:nombre', component: EmpleadoComponent, data: { title: 'Funcionarios' } },
  { path: 'filepersonal/page/:page/:nombre', component: FilepersonalComponent, data: { title: 'Files personales' } },
  { path: 'kardexfuncionario', component: KardexfuncionarioComponent, canActivate: [AuthGuard], data: { title: 'Kardex Funcionario' } },
  { path: 'comisionestudio', component: ComisionestudioComponent, canActivate: [AuthGuard], data: { title: 'Comision Estudio' } },
  { path: 'kardexpersonal', component: KardexpersonalComponent, canActivate: [AuthGuard], data: { title: 'Kardex personal' } },
  { path: 'infraestructura', component: InfraestructuraComponent, canActivate: [AuthGuard], data: { title: 'Infraestructura' } },
  { path: 'piso', component: PisoComponent, canActivate: [AuthGuard], data: { title: 'Piso' } },
  { path: 'kardexlicencias', component: KardexlicenciasComponent, canActivate: [AuthGuard], data: { title: 'Kardex licencias' } },
  { path: 'condicionlaboral/:idempleado/:tipo', component: CondicionlaboralComponent, data: { title: 'Condicion Laboral' } },
  { path: 'fuentefinanciamiento', component: FuentefinanciamientoComponent, canActivate: [AuthGuard], data: { title: 'Fuente Financiamiento' } },
  { path: 'tipocontrato', component: TipocontratoComponent, canActivate: [AuthGuard], data: { title: 'Tipo Contrato' } },
  { path: 'tipomemorandum', component: TipomemorandumComponent, canActivate: [AuthGuard], data: { title: 'Tipo Memorandum' } },
  { path: 'memorandum/:idempleado/:tipo', component: MemorandumComponent, canActivate: [AuthGuard], data: { title: 'Memorandum' } },
  { path: 'institucion', component: InstitucionComponent, canActivate: [AuthGuard], data: { title: 'Institucion' } },
  { path: 'titulo/:idempleado/:tipo', component: TituloComponent, data: { title: 'Titulo' } },
  { path: 'curso/:idempleado/:tipo', component: CursoComponent, data: { title: 'Curso' } },
  { path: 'cas/:idempleado/:tipo', component: CasComponent, data: { title: 'Cas' } },
  { path: 'documento/:idempleado/:tipo', component: DocumentoComponent, data: { title: 'Documento' } },
  { path: 'requisito', component: RequisitoComponent, canActivate: [AuthGuard], data: { title: 'Requisito' } },
  { path: 'oficina', component: OficinaComponent, canActivate: [AuthGuard], data: { title: 'Oficina' } },
  { path: 'detalleRequisitos', component: DetalleRequisitoComponent, canActivate: [AuthGuard], data: { title: 'Detalle Requisitos' } },
  { path: 'documentoAsignacion', component: DocumentoAsignacionComponent, canActivate: [AuthGuard], data: { title: 'Documento Asignación' } },
  { path: 'tipopermisos', component: TipoPermisoComponent, canActivate: [AuthGuard], data: { title: 'Gestionar tipo de permisos' } },
  { path: 'permisoEspecial', component: ListarPermisosComponent, canActivate: [AuthGuard], data: { title: 'Permisos Especiales' } },
  { path: 'reportePersonalAdministrativo', component: ReportePersonalAdministrativoComponent, canActivate: [AuthGuard], data: { title: 'Personal Administrativo' } },
  { path: 'reportePersonalMedico', component: ReportePersonalMedicoComponent, canActivate: [AuthGuard], data: { title: 'Personal Médico' } },
  { path: 'acefalias', component: ReporteAcefaliasComponent, canActivate: [AuthGuard], data: { title: 'Acefalias' } },
  { path: 'autorizarPermisos', component: AutorizarPermisosComponent, canActivate: [AuthGuard], data: { title: 'Autorizar permisos inmediato superior' } },
  { path: 'listadoGeneralAcefalias', component: ReporteGeneralComponent, canActivate: [AuthGuard], data: { title: 'Reporte General Acefalías' } },
  { path: 'autorizarPermisosEspeciales', component: AutorizarPermisosEspecialesComponent, canActivate: [AuthGuard], data: { title: 'Autorizar Permisos Especiales' } },
  { path: 'modalidad', component: ModalidadComponent, canActivate: [AuthGuard], data: { title: 'Modalidad' } },
  { path: 'experiencialaboral/:idempleado/:tipo', component: ExperienciaLaboralComponent, data: { title: 'Experiencia Laboral' } },
  { path: 'gestorarchivos/:idempleado/:tipo', component: GestorArchivosComponent, data: { title: 'Gestor de Archivos' } },
  { path: 'gestorarchivosmemorandum/:idempleado/:tipo', component: GestorArchivosMemorandumComponent, data: { title: 'Gestor de Archivos Memorandum' } },
  { path: 'gestorarchivoscondicion/:idempleado/:tipo', component: GestorArchivosCondicionLaboralComponent, data: { title: 'Gestor de Archivos Condicion Laboral' } },
  { path: 'acefaliasMunicipios', component: ReporteAcefaliasMunicipiosComponent, canActivate: [AuthGuard], data: { title: 'Acefalias Por Municipios' } },
  { path: 'memorandumotros/:idempleado/:tipo', component: MemorandumOtrosComponent, canActivate: [AuthGuard], data: { title: 'Memorandum' } },
  { path: 'tipoAdenda', component: TipoAdendaComponent, canActivate: [AuthGuard], data: { title: 'Tipo Adenda' } },
  { path: 'reportePersonalAdministrativoComisiones', component: ReporteComisionComponent, canActivate: [AuthGuard], data: { title: 'Comisión Administrativo' } }
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }

