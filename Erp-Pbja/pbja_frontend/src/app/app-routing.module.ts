import { CommonModule } from '@angular/common';
import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { AuthGuard } from './guards/auth.guard';
import { ActividadesBeneficiariosComponent } from './pages/views/brigadas/actividades-beneficiarios/actividades-beneficiarios.component';
import { ActividadesComponent } from './pages/views/brigadas/actividades/actividades.component';
import { EntregaBrigadasComponent } from './pages/views/brigadas/entrega-brigadas/entrega-brigadas.component';
import { TestSedemBrigadasComponent } from './pages/views/brigadas/testSedemBrigadas/test-sedem-brigadas.component';
import { CalculadoraGestacionalComponent } from './pages/views/calculadora/calculadoraGestacional/calculadora-gestacional.component';
import { ListadoCalculosComponent } from './pages/views/calculadora/listadoCalculos/listado-calculos.component';
import { HomeComponent } from './pages/views/home/home.component';
import { ActivacionSubsidioComponent } from './pages/views/suupv/activacion-subsidio/activacion-subsidio.component';
import { AdministradorSuppvComponent } from './pages/views/suupv/administradorSuppv/administrador-suppv.component';
import { AmpliacionComponent } from './pages/views/suupv/ampliacion/ampliacion.component';
import { BeneficiarioComponent } from './pages/views/suupv/beneficiario/beneficiario.component';
import { CambiarTitularComponent } from './pages/views/suupv/cambiar-titular/cambiar-titular.component';
import { CausaAutorizacionSubsidioComponent } from './pages/views/suupv/causa-autorizacion-subsidio/causa-autorizacion-subsidio.component';
import { CausaComponent } from './pages/views/suupv/causa/causa.component';
import { ActaComponent } from './pages/views/suupv/conciliaciones/acta/acta.component';
import { ConvenioSedemComponent } from './pages/views/suupv/convenio-sedem/convenio-sedem.component';
import { DetalleSubsidioComponent } from './pages/views/suupv/detalle-subsidio/detalle-subsidio.component';
import { EdadGestacionalComponent } from './pages/views/suupv/edad-gestacional/edad-gestacional.component';
import { FinalizadoComponent } from './pages/views/suupv/inscripcionEmbarazo/finalizado.component';
import { InscripcionEmbarazoComponent } from './pages/views/suupv/inscripcionEmbarazo/inscripcion-embarazo.component';
import { PersonaAutorizadaComponent } from './pages/views/suupv/inscripcionEmbarazo/persona-autorizada.component';
import { RegistroControlPaqueteComponent } from './pages/views/suupv/inscripcionEmbarazo/registro-control-paquete.component';
import { NuesvasInscritasSubsidioComponent } from './pages/views/suupv/nuesvas-inscritas-subsidio/nuesvas-inscritas-subsidio.component';
import { NuevasHabilitadasSubsidioNacionalComponent } from './pages/views/suupv/nuevas-habilitadas-subsidio-nacional/nuevas-habilitadas-subsidio-nacional.component';
import { PaqueteDepartamentoComponent } from './pages/views/suupv/paquete-departamento/paquete-departamento.component';
import { PaqueteComponent } from './pages/views/suupv/paquete/paquete.component';
import { ParentescoComponent } from './pages/views/suupv/parentesco/parentesco.component';
import { ProductoComponent } from './pages/views/suupv/producto/producto.component';
import { PuntoDistribucionComponent } from './pages/views/suupv/punto-distribucion/punto-distribucion.component';
import { ReporteNacionalGraficoComponent } from './pages/views/suupv/reporte-nacional-grafico/reporte-nacional-grafico.component';
import { ReportePaquetesSedemComponent } from './pages/views/suupv/reporte-suppv-sedem/reporte-paquetes-sedem.component';
import { ReportePaquetesComponent } from './pages/views/suupv/reporte-suppv/reporte-paquetes.component';
import { ServicioSedemComponent } from './pages/views/suupv/servicio-sedem/servicio-sedem.component';
import { SubsidioDetalleGeneralComponent } from './pages/views/suupv/subsidio-detalle-general/subsidio-detalle-general.component';
import { TipoAreaComponent } from './pages/views/suupv/tipo-area/tipo-area.component';
import { TipoBeneficiarioComponent } from './pages/views/suupv/tipo-beneficiario/tipo-beneficiario.component';
import { TipoEdadGestacionalComponent } from './pages/views/suupv/tipo-edad-gestacional/tipo-edad-gestacional.component';
import { TipoEmbarazoComponent } from './pages/views/suupv/tipo-embarazo/tipo-embarazo.component';
import { TipoFamiliaComponent } from './pages/views/suupv/tipo-familia/tipo-familia.component';
import { TipoPaqueteComponent } from './pages/views/suupv/tipo-paquete/tipo-paquete.component';
import { TipoPuntoDistribucionComponent } from './pages/views/suupv/tipo-punto-distribucion/tipo-punto-distribucion.component';
import { ValidacionFormularioSubsidioComponent } from './pages/views/suupv/validacion-subsidio/validacion-formulario-subsidio/validacion-formulario-subsidio.component';
import { ValidacionSubsidioComponent } from './pages/views/suupv/validacion-subsidio/validacion-subsidio.component';
import { PerfilusuarioComponent } from './pages/views/usuario/perfilusuario.component';
import { UsuarioComponent } from './pages/views/usuario/usuario.component';

import { SintesisComponent } from './pages/views/sintesis/titulares/sintesis.component';
import { ActualizarDatosComponent } from './pages/views/suupv/actualizar-datos/actualizar-datos.component';
import { PaqueteBeneficiariaComponent } from './pages/views/suupv/paqueteBeneficiaria/paqueteBeneficiaria.component';
import { PaquetesEntregadosBeneficiariaComponent } from './pages/views/suupv/reportes/paquetesEntregadosBeneficiaria/paquetesEntregadosBeneficiaria.component';
import { PaquetesHabilitadosBeneficiariaComponent } from './pages/views/suupv/reportes/paquetesHabilitadosBeneficiaria/paquetesHabilitadosBeneficiaria.component';
import { TitularesInformaticosComponent } from './pages/views/sintesis/titulares-informaticos/titulares-informaticos.component';
import { BeneficiosComponent } from './pages/views/beneficios/beneficios.component';

import { FormsManagementComponent } from './pages/views/suupv/formsManagement/formsManagement.component';
import { InscriptionPregnancyComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/inscriptionPregnancy.component';
import { RegistrationControlPackageComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/registrationControlPackage.component';
import { AuthorizedPersonComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/authorizedPerson.component';
import { CompletedComponent } from './pages/views/suupv/formsManagement/inscriptionPregnancy/completed.component';
import { SubsidyDetailComponent } from './pages/views/suupv/formsManagement/subsidyDetail/subsidyDetail.component';
import { HistoricoSuppvComponent } from './pages/views/historico-suppv/historico-suppv.component';
import { EditarHistoricoComponent } from './pages/views/editar-historico/editar-historico.component';
import { DetallePaqueteHistoricoComponent } from './pages/views/detalle-paquete-historico/detalle-paquete-historico.component';
import { AmpliacionBrigadaComponent } from './pages/views/ampliacion-brigada/ampliacion-brigada.component';
import { ReporteAvanceConsultorComponent } from './pages/views/reporte-avance-consultor/reporte-avance-consultor.component';

const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },
  { path: 'usuario', component: UsuarioComponent, canActivate:[AuthGuard], data: { title: 'Usuario' } },
  { path: 'perfil', component: PerfilusuarioComponent, canActivate:[AuthGuard], data: { title: 'Perfil Usuario' } },
  { path: 'home', component: HomeComponent, canActivate:[AuthGuard], data: {title: 'Home' } },
  //suppv
  { path: 'causa', component: CausaComponent, canActivate: [AuthGuard], data: { title: 'Causa' } },
  { path: 'tipoFamilia', component: TipoFamiliaComponent, canActivate:[AuthGuard], data: { title: 'Tipo Familia' } },
  { path: 'parentesco', component: ParentescoComponent, canActivate: [AuthGuard], data: { title: 'Parentesco' } },
  { path: 'tipoPaquete', component: TipoPaqueteComponent, canActivate: [AuthGuard], data: { title: 'Tipo Paquete' } },
  { path: 'tipoPuntoDistribucion', component: TipoPuntoDistribucionComponent, canActivate: [AuthGuard], data: { title: 'Tipo Punto Distribucion' } },
  { path: 'tipoBeneficiario', component: TipoBeneficiarioComponent, canActivate: [AuthGuard], data: { title: 'Tipo Beneficiario' } },
  { path: 'tipoEmbarazo', component: TipoEmbarazoComponent, canActivate: [AuthGuard], data: { title: 'Tipo Embarazo' } },
  { path: 'paquete', component: PaqueteComponent, canActivate: [AuthGuard], data: { title: 'Paquete' } },
  { path: 'producto', component: ProductoComponent, canActivate: [AuthGuard], data: { title: 'Producto' } },
  { path: 'convenioSedem', component: ConvenioSedemComponent, canActivate: [AuthGuard], data: { title: 'Convenio Sedem' } },
  { path: 'paqueteDepartamento', component: PaqueteDepartamentoComponent, canActivate: [AuthGuard], data: { title: 'Paquete Departamento' } },
  { path: 'puntoDistribucion', component: PuntoDistribucionComponent, canActivate: [AuthGuard], data: { title: 'Punto Distribucion' } },
  { path: 'tipoArea', component: TipoAreaComponent, canActivate: [AuthGuard], data: { title: 'Tipo de Área' } },
  { path: 'causaAutorizacionSubsidio', component: CausaAutorizacionSubsidioComponent, canActivate: [AuthGuard], data: { title: 'Causa Autorizacion Subsidio' } },
  { path: 'detalleSubsidio/:idpersona/:idSubsidio', component: DetalleSubsidioComponent, canActivate: [AuthGuard], data: { title: 'Detalle Subsidio' } },
  { path: 'administradorSuppv/:idpersona/:formManagement', component: AdministradorSuppvComponent, canActivate: [AuthGuard], data: { title: 'Administrador SUPPV' } },
  { path: 'inscripcionEmbarazo/:idpersona', component: InscripcionEmbarazoComponent, canActivate: [AuthGuard], data: { title: 'Inscripción Embarazo' } },
  { path: 'registroControlPaquete/:idpersona/:idSubsidio/:idControlSubsidio', component: RegistroControlPaqueteComponent, canActivate: [AuthGuard], data: { title: 'Registro de Control y Paquete' } },
  { path: 'personaAutorizada/:idpersona/:idSubsidio', component: PersonaAutorizadaComponent, canActivate: [AuthGuard], data: { title: 'Persona Autorizada' } },
  { path: 'finalizado/:idpersona/:idSubsidio', component: FinalizadoComponent, canActivate: [AuthGuard], data: { title: 'Finalizado' } },
  { path: 'edadGestacional', component: EdadGestacionalComponent, canActivate: [AuthGuard], data: { title: 'Edad Gestacional' } },    
  { path: 'cambiarTitular/:idpersona/:idSubsidio', component: CambiarTitularComponent, canActivate: [AuthGuard], data: { title: 'Cambiar Titular' } },
  { path: 'tipoEdadGestacional', component: TipoEdadGestacionalComponent, canActivate: [AuthGuard], data: { title: 'Tipo edad gestacional' } },
  { path: 'nuevasInscritasSubsidio', component: NuesvasInscritasSubsidioComponent, canActivate: [AuthGuard], data: { title: 'Nuevas Inscritas al Subsidio' } },
  { path: 'subsidioDetalleGeneral', component: SubsidioDetalleGeneralComponent, canActivate: [AuthGuard], data: { title: 'Subsidio detalle general' } },
  { path: 'reporteNacionalGrafico', component: ReporteNacionalGraficoComponent, canActivate: [AuthGuard], data: { title: 'Reporte habilitadas nivel nacional' } },
  { path: 'nuevasHabilitadasSubsidioNacional', component: NuevasHabilitadasSubsidioNacionalComponent, canActivate: [AuthGuard], data: { title: 'Reporte nuevas habilitadas nacional' } },
  { path: 'activacionSubsidio', component: ActivacionSubsidioComponent, canActivate: [AuthGuard], data: { title: 'Activación subsidio' } },
  { path: 'ampliaciones', component: AmpliacionComponent, canActivate: [AuthGuard], data: { title: 'Ampliación Paquetes' } },
  //suppv reportes
  { path: 'reportePaquetes', component: ReportePaquetesComponent, canActivate: [AuthGuard], data: { title: 'Reporte Paquetes' } },
  { path: 'reportePaquetesSedem', component: ReportePaquetesSedemComponent, canActivate: [AuthGuard], data: { title: 'Reporte Paquetes Sedem' } },
  //suppv conciliaciones
  { path: 'acta', component: ActaComponent, canActivate: [AuthGuard], data: { title: 'Conciliaciones' } },
  //test
  { path: 'testSedem', component: ServicioSedemComponent, canActivate: [AuthGuard], data: { title: 'Test SEDEM' } },
  //
//rev
  { path: 'beneficiario', component: BeneficiarioComponent, canActivate: [AuthGuard], data: { title: 'Beneficiario' } },

//validacion
 // { path: 'validacion', component: ValidacionComponent, canActivate: [AuthGuard], data: { title: 'Validacion' } },
 // { path: 'correcionFormulario', component: CorrecionFormularioComponent, canActivate: [AuthGuard], data: { title: 'Correccion de Formulario' } },
  
  // TODO Generar archivos sintesis
  { path: 'sintesis', component: SintesisComponent, canActivate: [AuthGuard], data: { title: 'Sintesis' } },
  { path: 'sintesis-informaticos', component: TitularesInformaticosComponent, canActivate: [AuthGuard], data: { title: 'Sintesis informaticos' } },
  { path: 'beneficios', component: BeneficiosComponent, canActivate: [AuthGuard], data: { title: 'Beneficios' } },
  
  // TODO brigadas
  { path: 'actividades', component: ActividadesComponent, canActivate: [AuthGuard], data: { title: 'Actividades' } },
  { path: 'actividadesBeneficiarios/:idActividad', component: ActividadesBeneficiariosComponent, canActivate: [AuthGuard], data: { title: 'Actividades Beneficiarios' } },
  { path: 'ampliacionBrigada', component: AmpliacionBrigadaComponent, canActivate: [AuthGuard], data: { title: 'Ampliación brigada' } },
  { path: 'testSedemBrigadas', component: TestSedemBrigadasComponent, canActivate: [AuthGuard], data: { title: 'Test SEDEM Brigadas' } },
  { path: 'entregaBrigadas', component: EntregaBrigadasComponent, canActivate: [AuthGuard], data: { title: 'Entrega brigadas' } },

  // TODO calculadora gestacional
  { path: 'listadoCalculos', component: ListadoCalculosComponent, canActivate: [AuthGuard], data: { title: 'Listado Cálculos' } },
  { path: 'calculadora', component: CalculadoraGestacionalComponent, canActivate: [AuthGuard], data: { title: 'Calculadora Gestacional' } },

  //validarSubsidios
  { path: 'validacionSubsidio', component: ValidacionSubsidioComponent, canActivate: [AuthGuard], data: { title: 'Activacion Validacion' } },
  { path: 'validacionFormularioSubsidio', component: ValidacionFormularioSubsidioComponent, canActivate: [AuthGuard], data: { title: 'Validacion Formulario' } },
  
  //elimarPaquete
  { path: 'paqueteBeneficiaria', component: PaqueteBeneficiariaComponent, canActivate: [AuthGuard], data: { title: 'Test SEDEM' } },

  // Servicios sedem
  { path: 'actualizarDatos', component: ActualizarDatosComponent, canActivate: [AuthGuard], data: { title: 'Actualizar datos' } },

  //reporteDetallado beneficiaria
  { path: 'paquetesEntregadosBeneficiaria', component: PaquetesEntregadosBeneficiariaComponent, canActivate: [AuthGuard], data: { title: 'Paquetes Entregados' } },
  { path: 'paquetesHabilitadosBeneficiaria', component: PaquetesHabilitadosBeneficiariaComponent, canActivate: [AuthGuard], data: { title: 'Paquetes Habilitados' } },

  { path: 'gestionFormularioSubsidio', component: FormsManagementComponent, canActivate: [AuthGuard], data: { title: 'Gestion Formulario'} },
  { path: 'gestionFormularioSubsidio/inscripcionEmbarazo/:idpersona', component: InscriptionPregnancyComponent, canActivate: [AuthGuard], data: { title: 'Inscripción Embarazo' } },
  { path: 'gestionFormularioSubsidio/registroControlPaquete/:idpersona/:idSubsidio/:idControlSubsidio', component: RegistrationControlPackageComponent, canActivate: [AuthGuard], data: { title: 'Registro de Control y Paquete' } },
  { path: 'gestionFormularioSubsidio/personaAutorizada/:idpersona/:idSubsidio', component: AuthorizedPersonComponent, canActivate: [AuthGuard], data: { title: 'Persona Autorizada' } },
  { path: 'gestionFormularioSubsidio/finalizado/:idpersona/:idSubsidio', component: CompletedComponent, canActivate: [AuthGuard], data: { title: 'Finalizado' } },
  { path: 'gestionFormularioSubsidio/detalleSubsidio/:idpersona/:idSubsidio', component: SubsidyDetailComponent, canActivate: [AuthGuard], data: { title: 'Detalle Subsidio' } },
  
  // Registro hsitorico de subsidio
  { path: 'historico', component: HistoricoSuppvComponent, canActivate: [AuthGuard], data: { title: 'Registrar historico' } },
  { path: 'editarHistorico', component: EditarHistoricoComponent, canActivate: [AuthGuard], data: { title: 'Editar Historico' } },
  { path: 'detalleRegistroPaquete', component: DetallePaqueteHistoricoComponent, canActivate: [AuthGuard], data: { title: 'Detalle Registro Paquete' } },
  { path: 'reporteAvanceConsultor', component: ReporteAvanceConsultorComponent, canActivate: [AuthGuard], data: { title: 'Avance Consultor' } },
];

@NgModule({
  imports: [CommonModule, RouterModule.forRoot(routes)],
  exports: [RouterModule],
  declarations: []
})


export class AppRoutingModule { }
