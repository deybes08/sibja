import {Component, OnInit} from '@angular/core';
import {TituloService} from '../titulo/titulo.service';
import {Titulo} from '../../../entities/titulo';
import {ActivatedRoute, Params} from '@angular/router';
import {CursoService} from '../curso/curso.service';
import {Curso} from '../../../entities/curso';
import {ExperienciaLaboralService} from '../experiencia-laboral/experiencia-laboral.service';
import {ExperienciaLaboral} from '../../../entities/ExperienciaLaboral';
import {environment} from '../../../../environments/environment';
import {Location} from '@angular/common';

@Component({
  selector: 'app-gestor-archivos',
  templateUrl: './gestor-archivos.component.html',
  styleUrls: ['../../../app.component.css']
})
export class GestorArchivosComponent implements OnInit {

  grupos = {
    todos: true,
    titulos: false,
    cursos: false,
    experiencialaboral: false
  };

  idEmpleado: number;
  titulos: Titulo[];
  cursos: Curso[];
  experiencias: ExperienciaLaboral[];
  rutaArchivoTitulos: string;
  rutaArchivoCursos: string;
  rutaArchivoExperienciaLaboral: string;
  rutaRetorno: string;


  constructor(
    private _activateRoute: ActivatedRoute,
    private _titulosService: TituloService,
    private _cursosService: CursoService,
    private _experienciaLaboralService: ExperienciaLaboralService,
    private _location: Location
  ) {
  }

  ngOnInit() {
    this.rutaArchivoTitulos = `${environment.host}/api/titulo/uploads/`;
    this.rutaArchivoCursos = `${environment.host}/api/curso/uploads/`;
    this.rutaArchivoExperienciaLaboral = `${environment.host}/api/experiencia-laboral/uploads/`;
    this._activateRoute.params.subscribe((params: Params) => {
      this.idEmpleado = params.idempleado;
    });
    this._activateRoute.parent.url.subscribe((url) => {
      this.rutaRetorno = url.toString();
    });

    this.getAllTitulos(this.idEmpleado);
    this.getAllCursos(this.idEmpleado);
    this.getAllExperienciaLaboral(this.idEmpleado);
    console.log('rutaRetorno', this.rutaRetorno);
  }

  getAllTitulos(idEmpleado: number) {
    this._titulosService.obtenerTitulosDelFilepersonal(idEmpleado).subscribe((data: Titulo[]) => {
      this.titulos = data;
    });
  }

  getAllCursos(idEmpleado: number) {
    this._cursosService.obtenerCursosDelFilepersonal(idEmpleado).subscribe((data: Curso[]) => {
      this.cursos = data;
    });
  }

  getAllExperienciaLaboral(idEmpleado: number) {
    this._experienciaLaboralService.obtenerExperienciasDelFilepersonal(idEmpleado).subscribe((data: ExperienciaLaboral[]) => {
      this.experiencias = data;
      console.log('expe', data);
    });
  }

  mostrar(nombreGrupo) {
    this.grupos.todos = (nombreGrupo === 'todos') ? true : false;
    this.grupos.titulos = (nombreGrupo === 'titulos') ? true : false;
    this.grupos.cursos = (nombreGrupo === 'cursos') ? true : false;
    this.grupos.experiencialaboral = (nombreGrupo === 'experiencialaboral') ? true : false;

    switch (nombreGrupo) {
      case 'cursos':
        break;
    }

  }

  volverAtras () {
    this._location.back();
  }
}
