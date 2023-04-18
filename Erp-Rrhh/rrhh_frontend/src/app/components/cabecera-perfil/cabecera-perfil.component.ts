import { Component, OnInit, Input } from '@angular/core';
import {Empleado} from '../../entities/empleado';
import {environment} from '../../../environments/environment';
import {Opciones} from './Opciones';

@Component({
  selector: 'app-cabecera-perfil',
  templateUrl: './cabecera-perfil.component.html',
  styleUrls: ['./cabecera-perfil.component.css']
})
export class CabeceraPerfilComponent implements OnInit {

  @Input() tipo: string;
  @Input() empleado: Empleado;
  @Input() opciones: Opciones[];
  nzDrawer: boolean;
  rutaImagen: string;
  rutaImagenDefault: string;
  constructor() { }

  ngOnInit() {
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
    this.rutaImagenDefault = `${environment.host}/image/user.png`;
    this.nzDrawer = false;
  }

}
