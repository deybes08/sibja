import { Component, OnInit } from '@angular/core';
import {Location} from '@angular/common';
import {TipomemorandumService} from '../../tipomemorandum/tipomemorandum.service';
import {ActivatedRoute, Params} from '@angular/router';
import {MemorandumService} from '../memorandum.service';
import {FilePersonalService} from '../../filepersonal/file-personal.service';
import {Memorandum} from '../../../../entities/memorandum';
import {environment} from '../../../../../environments/environment';
import { FiltrarMemosPipe } from '../filtrar-memos.pipe';

@Component({
  selector: 'app-gestor-archivos-memorandum',
  templateUrl: './gestor-archivos-memorandum.component.html',
  styleUrls: ['../../../../app.component.css']
})
export class GestorArchivosMemorandumComponent implements OnInit {

  grupos = [];
  tipoEmpleado: string;
  idEmpleado: number;
  idFilePersonal: number;
  memorandums: Memorandum[];
  rutaArchivos: string;
  idTipo: number;

  constructor(
    private _activateRoute: ActivatedRoute,
    private _location: Location,
    private _tipoMemorandum: TipomemorandumService,
    private _memorandumService: MemorandumService,
    private _filePersonalService: FilePersonalService,
  ) { }

  ngOnInit() {
    this.rutaArchivos = `${environment.host}/api/memorandum/uploads/`;
    this.idTipo = 0;
    this._activateRoute.params.subscribe((params: Params) => {
      this.tipoEmpleado = params.tipo;
      this.idEmpleado = params.idempleado;
    });
    this.obtenerFilePersonal();
    this.tipoEmpleado === 'medico' ? this.getAllTipoMemorandumsMed() : this.getAllTipoMemorandumsAdm();
  }

  obtenerFilePersonal() {
    this._filePersonalService.getFilePersonalByIdPersona(this.idEmpleado).subscribe((data) => {
      this.idFilePersonal = data.idFilePersonal;
      console.log('idFile', this.idFilePersonal);
      this.getAllMemorandums(this.idFilePersonal);
    });
  }

  getAllTipoMemorandumsAdm() {
    this._tipoMemorandum.getAllTipoMemorandumAdministrativo().subscribe((data) => {
      this.cargarGrupos(data);
    });
  }

  getAllTipoMemorandumsMed() {
    this._tipoMemorandum.getAllTipoMemorandum().subscribe((data) => {
      this.cargarGrupos(data);
    });
  }

  getAllMemorandums(idFile: number) {
    this._memorandumService.listarMemorandumsByIdFilePersonal(idFile).subscribe((data) => {
      this.memorandums = data;
      console.log('memos', data);
    });
  }

  cargarGrupos (data: Array<any>) {
    this.grupos.push({id: 0, descripcion: 'TODOS', value: true});
    data.forEach(valor => {
      const { idTipoMemorandum, descripcion } = valor;
      this.grupos.push({id: idTipoMemorandum, descripcion, value: false });
    });
    console.log('grupos', this.grupos);
  }

  mostrar(grupo) {

    this.grupos.forEach(dato => {
      if (dato.descripcion === grupo.descripcion) {
        dato.value = true;
        this.idTipo = dato.id;
      } else {
        dato.value = false;
      }
      // dato.descripcion === grupo.descripcion ? dato.value = true :
    });
  }

  volverAtras () {
    this._location.back();
  }

  filterMemorandums(memorandum: Memorandum, idMemo: number): Memorandum {
    return memorandum.idMemorandum === idMemo && memorandum;
  }
}
