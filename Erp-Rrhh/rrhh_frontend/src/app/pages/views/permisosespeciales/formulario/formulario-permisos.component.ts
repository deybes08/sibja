import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { PermisoEspecial } from '../../../../entities/PermisoEspecial';
import {PermisoEspecialService} from '../permisoEspecial.service';

@Component({
  selector: 'app-formulario-permisos',
  templateUrl: './formulario-permisos.component.html'
})

export class FormularioPermisosComponent implements OnInit {	

	tituloPanel: string = "FORMULARIO PERMISOS DE 8 HRS";
	fechaInicio: Date = new Date(Date.now());
	permitido: Boolean = true;
	
	mesActual: string = 'SEPTIEMBRE';
	valorHora: Number = 1;
	valorFechaInicio: Date = new Date(Date.now());

	horasPermiso: Array<PermisoEspecial> = [];

	constructor(
		private router: Router,
	) {
		
	}

	ngOnInit() {
		
	}

	agregarHora(){

	}

	quitarHora(){
		
	}


}
