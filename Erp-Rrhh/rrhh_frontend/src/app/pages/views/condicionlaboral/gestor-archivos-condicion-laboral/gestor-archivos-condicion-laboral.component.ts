import { Component, OnInit } from '@angular/core';
import {ActivatedRoute, Params} from '@angular/router';
import {Location} from '@angular/common';
import {FilePersonalService} from '../../filepersonal/file-personal.service';
import {CondicionlaboralService} from '../condicionlaboral.service';
import {Contrato} from '../../../../entities/contrato';
import {Planta} from '../../../../entities/planta';
import {environment} from '../../../../../environments/environment';
import {FilePersonal} from '../../../../entities/filepersonal';

@Component({
  selector: 'app-gestor-archivos-condicion-laboral',
  templateUrl: './gestor-archivos-condicion-laboral.component.html',
  styleUrls: ['./gestor-archivos-condicion-laboral.component.css']
})
export class GestorArchivosCondicionLaboralComponent implements OnInit {

  grupos = {
    todos: true,
    contrato: false,
    planta: false
  };
  tipo: string;
  idEmpleado: number;
  filePersonal: FilePersonal;
  contratos: Contrato[];
  plantas: Planta[];
  rutaArchivos: string;

  constructor(
    private _activateRoute: ActivatedRoute,
    private _location: Location,
    private _filePersonalService: FilePersonalService,
    private _condicionLaboralService: CondicionlaboralService
  ) { }

  ngOnInit() {
    this.rutaArchivos = `${environment.host}/api/condicionlaboral/uploads/`;
    this._activateRoute.params.subscribe((params: Params) => {
      this.idEmpleado = params.idempleado;
    });

    this.obtenerFilePersonal();

  }

  obtenerFilePersonal() {
    this._filePersonalService.getFilePersonalByIdPersona(this.idEmpleado).subscribe((data) => {
      this.filePersonal = data;
      this.getAllContratos(this.filePersonal);
      this.getAllPlanta(this.filePersonal);
    });
  }

  getAllContratos(filePersonal: FilePersonal) {
    this._condicionLaboralService.getContratosWithRutaRespaldo(filePersonal).subscribe((data) => {
      this.contratos = data;
    });
  }

  getAllPlanta(filePersonal: FilePersonal) {
    this._condicionLaboralService.getPlantaWithRutaRespaldo(filePersonal).subscribe((data: Planta[]) => {
      this.plantas = data;
    });
  }

  mostrar(nombreGrupo) {
    this.grupos.todos = (nombreGrupo === 'todos') ? true : false;
    this.grupos.contrato = (nombreGrupo === 'contrato') ? true : false;
    this.grupos.planta = (nombreGrupo === 'planta') ? true : false;

    switch (nombreGrupo) {
      case 'contrato': this.tipo = 'contrato';
        break;
      case 'planta': this.tipo = 'planta';
        break;
    }

  }

  volverAtras () {
    this._location.back();
  }

}
