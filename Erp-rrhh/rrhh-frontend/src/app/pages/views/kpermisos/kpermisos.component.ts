import { Component, Input, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { KpermisosService } from '../kpermisos/kpermisos.service';
import { Router } from '@angular/router';
import { SistemaService } from '../sistema/sistema.service';
import { Sistema } from '../../../entities/sistema';
import { Kpermiso } from '../../../entities/kpermiso';
import { isThisYear } from 'date-fns';
import { Time } from '@angular/common';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { catchError, map, tap } from 'rxjs/operators';
import { parseDate } from 'ngx-bootstrap';
import { HOUR } from 'ngx-bootstrap/chronos/units/constants';
import { Timestamp } from 'rxjs/internal/operators/timestamp';
import { host_rrhh } from '../../../config/constantes';
import { FilePersonal } from '../../../entities/filepersonal';

@Component({
  selector: 'app-kpermisos',
  templateUrl: './kpermisos.component.html',
  styleUrls: ['./kpermisos.component.css', '../../../components/paginador/paginador.component.css']
})
export class KpermisosComponent implements OnInit {
	private host=`${host_rrhh}/api/kpermiso`;
	tituloPanel: string = "KARDEX PERMISOS";
	modalOptions: NgbModalOptions;

	nroIdUsuario:number;
	valorFechaInicio: Date = new Date();
	valorFechaTermino: Date = new Date();
	valorHoraInicio: string;
	valorHoraTermino: string;
	valorListaEstado: string;
	valorMotivo: string;

	valorFechaInicioModal: Date = new Date();
	valorFechaTerminoModal: Date = new Date();
	valorHoraInicioModal: string;
	valorHoraTerminoModal: string;
	valorListaEstadoModal: string;
	valorMotivoModal: string;
	valorHoraTerminoListaModal: string;

	total:number;
	titulo: string;

	kpermisos :Kpermiso[];	
	kpermiso: Kpermiso;
	plantillaKpermiso: Kpermiso;

	filespersonal :FilePersonal[];	
	filepersonal: FilePersonal;
	plantillaFilePersonal: FilePersonal;

	nuevo: Boolean;
	estadoBoton: boolean;
	permitirActualizar:boolean = false;

	habilitarBotonGuardar:boolean = false;
	desplegarListaMinutos:boolean = false;
	periodosPermiso: number[];
	/*******Para paginador*******/
	buscar:any;
	paginas: number[];
	botonActivoPaginador:number = 0;
	parametrosBusqueda:object = {};
	/****************************/

	constructor(private loginService: LoginService, private kpermisosService: KpermisosService, private router: Router, 
		private ngModal:NgbModal, private paginadorService:PaginadorService) {
		this.modalOptions= {
			backdrop: 'static',
			backdropClass: 'customBackdrop',      
			keyboard: false,
			size: 'lg'
		};
	}

	ngOnInit() {
		if(!this.loginService.isAuthenticated()){      
			this.router.navigate(['login']);      
		}
		this.nroIdUsuario = this.loginService._usuario.idusuario;
		this.valorListaEstado = "Todos";
		
		this.getUsuarioFilePersonal('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
		this.getUsuarioPermisos('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
		this.estadoBoton = true;
	}

	getUsuarioFilePersonal(clave, valor, disparador, pagina, ejecutarBusqueda){
		if(disparador == "paginador"){
			if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
			  	valor = '*';
			}else{
			  	valor = this.buscar;
			}
		}else{
			if (valor == null || valor === '' || valor === undefined) {
			  	valor = '*';
			}
		}
	  
		if(disparador != "disparador"){	
			this.parametrosBusqueda[clave] = valor;
		}
	  
		if(ejecutarBusqueda == true){
			this.kpermisosService.getFilePersonal(pagina, this.parametrosBusqueda)
			.pipe(
				tap(response => {
					(response.content as FilePersonal);
				})
			).subscribe(response => {
				this.filepersonal = response[0];

				if(this.filepersonal == undefined){
					swal.fire('File personal no encontrado', 'Por favor verifique que exista su file personal', 'error');
				}
			});
		}
	}

	/***************************************************************************/
	getUsuarioPermisos(clave, valor, disparador, pagina, ejecutarBusqueda){
		if(disparador == "paginador"){
			if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
			  	valor = '*';
			}else{
			  	valor = this.buscar;
			}
		}else{
			if (valor == null || valor === '' || valor === undefined) {
			  	valor = '*';
			}
		}
	  
		if(disparador != "disparador"){	
			this.parametrosBusqueda[clave] = valor;
		}
	  
		if(ejecutarBusqueda == true){
			this.kpermisosService.getPermisos(pagina, this.parametrosBusqueda)
			.pipe(
				tap(response => {
				(response.content as Kpermiso[]).forEach(kermiso => {});
				})
			).subscribe(response => {
				this.kpermisos = response.content as Kpermiso[];
				this.total = response.numberOfElements;

				this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
				this.paginas = this.paginadorService.ordenarPaginador(pagina, response.totalPages);
				this.paginas.reverse();
			});
		}
	}

	/***************************************************************************/
	getAllByEstado(valorListaEstado:string, idusuario:number){
		this.kpermisosService.getAllPermisosByEstado(valorListaEstado, idusuario).subscribe((response)=>{
			this.kpermisos = response;
		  	this.total = response.length; 
		});
	}

	seleccionarCampos(){
		let fechas = document.getElementById("fechas");
		let horas = document.getElementById("horas");
		let motivo = document.getElementById("motivo");

		switch(this.kpermiso.concepto){
			case "Personal":
				fechas.style.visibility = "visible";
				fechas.style.zIndex = "0";

				horas.style.visibility = "visible";
				horas.style.zIndex = "0";

				motivo.style.visibility = "hidden";
				motivo.style.zIndex = "-1";

				this.getPermisoPersonal(this.nroIdUsuario);

				this.desplegarListaMinutos = true;
			break;
			case "Sin goce de haberes":
				fechas.style.visibility = "visible";
				fechas.style.zIndex = "0";

				horas.style.visibility = "hidden";
				horas.style.zIndex = "-1";
				
				motivo.style.visibility = "visible";
				motivo.style.zIndex = "0";

				this.desplegarListaMinutos = false;
			break;
			case "Declaración en comisión":
				fechas.style.visibility = "visible";
				fechas.style.zIndex = "0";

				horas.style.visibility = "visible";
				horas.style.zIndex = "0";

				motivo.style.visibility = "visible";
				motivo.style.zIndex = "0";

				this.desplegarListaMinutos = false;
			break;
		}

		if(this.nuevo == true){
			this.resetCampos();
		}		
	}

	getAll(idusuario:number){
		this.kpermisosService.getAllPermisoByUsuario(idusuario).subscribe((response) => {
			this.kpermisos = response;
		  	this.total = response.length; 
		});
	}

	filtrar_permisos(input:string){
		switch(input){
			case "fechaInicio":
			break;
			case "fechaTermino":
			break;
			case "horaInicio":
			break;
			case "horaTermino":
			break;
			case "estado":
				this.getAllByEstado(this.valorListaEstado, this.nroIdUsuario);
			break;
		}
	}

	getPermisoPersonal(idusuario:number){
		let hoy = new Date();
		let dia = hoy.getDate();
		let mes = (hoy.getMonth() + 1);
		let anio = hoy.getFullYear();
		let ultimoDiaMes = new Date(anio, mes, 0).getDate();

		/****************************************/
		//Obtener inicio y fin de periodo de permiso personal
		var fechaInicioPeriodo = "";
		var fechaTerminoPeriodo = "";
		
		if(dia >= 21 && dia <= ultimoDiaMes){
			fechaInicioPeriodo = anio.toString() + "-" + mes.toString() + "-" + "21";
			fechaTerminoPeriodo = anio.toString() + "-" + (mes + 1).toString() + "-" + "20";
		}else if(dia >= 1 && dia <= 20){
			fechaInicioPeriodo = anio.toString() + "-" + (mes - 1).toString() + "-" + "21";
			fechaTerminoPeriodo = anio.toString() + "-" + mes.toString() + "-" + "20";
		}
		/****************************************/
		this.kpermisosService.getAutorizacionPermisoPersonal(idusuario, fechaInicioPeriodo, fechaTerminoPeriodo).subscribe((response)=>{
			if(response == null){
				response = 0;
			}
				
			if(response >= 120){
				swal.fire('Permisos personales agotados', 'Los minutos de permisos personales disponibles para el mes se han agotado', 'error');
				this.close();
			}else{
				let tempPeriodosPermiso = [];
				for(let i = 0; i < (120 - response)/30; i++){
					tempPeriodosPermiso.push((i + 1) * 30);
				}

				this.periodosPermiso = tempPeriodosPermiso;
			}
		});
	}

	vaciarCampos(){
		this.parametrosBusqueda["estado"] = "Todos";
		this.parametrosBusqueda["fechaInicio"] = undefined;
		this.parametrosBusqueda["fechaTermino"] = undefined;
		this.parametrosBusqueda["horaInicio"] = undefined;
		this.parametrosBusqueda["horaTermino"] = undefined;
	
		this.valorListaEstado = "Todos";
		this.valorFechaInicio = undefined;
		this.valorFechaTermino = undefined;
		this.valorHoraInicio = undefined;
		this.valorHoraTermino = undefined;

		this.getUsuarioPermisos('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
	}

	resetCampos(){
		this.valorFechaInicioModal = null;
		this.valorFechaTerminoModal = null;
		this.valorHoraInicioModal = null;
		this.valorHoraTerminoModal = null;
		this.valorMotivoModal = "";
	}

	validarTiempoPermiso(disparador){
		let contadorDiasHabiles = 0;

		var fechaHoy = new Date();
		var fecha1 = new Date(this.valorFechaInicioModal);
		var fecha2 = new Date(this.valorFechaTerminoModal);
		var diferenciaDias = fecha2.getDate() - fecha1.getDate(); 

		if(disparador == "fechaInicio"){
			if(fecha1.getDay() <= 4){
				if(fecha1.getTime() < fechaHoy.getTime() - (24 * 60 * 60 * 1000)){
					this.valorFechaInicioModal = undefined;
					swal.fire('Fecha actual o posterior', 'La fecha elegida debe ser igual o mayor a la fecha actual', 'error');
				}else{
					switch(this.kpermiso.concepto){
						case "Personal":
							this.valorFechaTerminoModal = this.valorFechaInicioModal;
						break;
						case "Sin goce de haberes":
							
						break;
						case "Declaración en comisión":
							
						break;
					}
				}
			}else{
				this.valorFechaInicioModal = undefined;
				this.valorFechaTerminoModal = undefined;
				swal.fire('Solo días hábiles', 'La fecha elegida debe ser un dia hábil', 'error');
			}
		}else if(disparador == "fechaTermino"){
			if(fecha2.getDay() > 4){
				switch(this.kpermiso.concepto){
					case "Personal":
						this.valorFechaTerminoModal = this.valorFechaInicioModal;
					break;
					case "Sin goce de haberes":
						this.valorFechaTerminoModal = undefined;
					break;
					case "Declaración en comisión":
						this.valorFechaTerminoModal = undefined;
					break;
				}
				
				swal.fire('Solo días hábiles', 'La fecha elegida debe ser un dia hábil', 'error');
			}else{
				switch(this.kpermiso.concepto){
					case "Personal":
						if(fecha2.getDate() != fecha1.getDate() || fecha2.getMonth() + 1 != fecha1.getMonth() + 1 || fecha2.getFullYear() != fecha1.getFullYear()){
							swal.fire('Fecha inválida', 'La fecha de término elegida debe ser igual a la fecha inicial', 'error');
						}
						this.valorFechaTerminoModal = this.valorFechaInicioModal;
					break;
					case "Sin goce de haberes":
						if(fecha2.getTime() < fecha1.getTime() - (24 * 60 * 60 * 1000)){
							this.valorFechaTerminoModal = undefined;
							swal.fire('Fecha no permitida', 'La fecha de término elegida debe ser igual o posterior a la fecha inicial', 'error');
						}
					break;
					case "Declaración en comisión":
						if(fecha2.getTime() < fecha1.getTime() - (24 * 60 * 60 * 1000)){
							this.valorFechaTerminoModal = undefined;
							swal.fire('Fecha no permitida', 'La fecha de término elegida debe ser igual o posterior a la fecha inicial', 'error');
						}
					break;
				}
			}
		}else if(disparador == "horaInicio"){
			switch(this.kpermiso.concepto){
				case "Personal":
					/*let auxHoraTermino = [];
					auxHoraTermino = this.valorHoraInicioModal.split(":");

					let str = (parseInt(auxHoraTermino[0]) + 2) + ':' + auxHoraTermino[1];
					this.valorHoraTerminoModal = str;*/
				break;
				case "Sin goce de haberes":

				break;
				case "Declaración en comisión":

				break;
			}
		}else if(disparador == "horaTermino"){
			switch(this.kpermiso.concepto){
				case "Personal":
					/*let auxHoraTermino = [];
					auxHoraTermino = this.valorHoraInicioModal.split(":");

					let str = (parseInt(auxHoraTermino[0]) + 2) + ':' + auxHoraTermino[1];
					this.valorHoraTerminoModal = str;*/
				break;
				case "Sin goce de haberes":

				break;
				case "Declaración en comisión":

				break;
			}
		}else if(disparador == "horaTerminoLista"){
			let auxHoraTermino = [];
			auxHoraTermino = this.valorHoraInicioModal.split(":");

			let duracionPermiso = parseInt(this.valorHoraTerminoListaModal) / 60;
			let cadenaHoraTermino = "";
			let decimalMediasHoras = duracionPermiso % 1;
			let enteroHorasCompletas = Math.floor(duracionPermiso);

			if(decimalMediasHoras != 0){
				cadenaHoraTermino = ((parseInt(auxHoraTermino[0])) + enteroHorasCompletas) + ':' + ((parseInt(auxHoraTermino[1]) + (decimalMediasHoras * 60)).toString());
			}else{
				cadenaHoraTermino = (parseInt(auxHoraTermino[0]) + duracionPermiso) + ':' + auxHoraTermino[1];
			}

			this.valorHoraTerminoModal = cadenaHoraTermino;
		}

		this.habilitarDeshabilitarGuardar();
	}

	habilitarDeshabilitarGuardar(){
		switch(this.kpermiso.concepto){
			case "Personal":
				if(this.valorFechaInicioModal && this.valorFechaTerminoModal && this.valorHoraInicioModal && this.valorHoraTerminoModal){
					this.habilitarBotonGuardar = true;
				}else{
					this.habilitarBotonGuardar = false;
				}
			break;
			case "Sin goce de haberes":
				if(this.valorFechaInicioModal && this.valorFechaTerminoModal && this.valorMotivoModal != ""){
					this.habilitarBotonGuardar = true;
				}else{
					this.habilitarBotonGuardar = false;
				}
			break;
			case "Declaración en comisión":
				if(this.valorFechaInicioModal && this.valorFechaTerminoModal && this.valorHoraInicioModal && this.valorHoraTerminoModal && this.valorMotivoModal != ""){
					this.habilitarBotonGuardar = true;
				}else{
					this.habilitarBotonGuardar = false;
				}
			break;
		}
	}

	create(): void {
		if ( this.estadoBoton == true){
			this.estadoBoton = false; 

			var hoy = new Date();
			var dd = hoy.getDate();
			var mm = hoy.getMonth() + 1;
			var aaaa = hoy.getFullYear();

			this.kpermiso.horaInicio = this.valorHoraInicioModal;
			this.kpermiso.horaTermino = this.valorHoraTerminoModal;
			this.kpermiso["fechaInicio"] = this.valorFechaInicioModal;
			this.kpermiso["fechaTermino"] = this.valorFechaTerminoModal;
			this.kpermiso["fechaSolicitud"] = aaaa + "-" + mm + "-" + dd;
			this.kpermiso["estadoJustificacion"] = "Solicitado";
			this.kpermiso["filePersonal"] = this.filepersonal;
			this.kpermiso.motivo = this.valorMotivoModal;

			this.kpermisosService.createKpermiso(this.kpermiso)
			.subscribe((response) => {
				this.close();
				swal.fire({
					title: 'Nuevo Registro',
					html:
					`<b>Permiso</b>: ${response.mensaje}`,
					icon: 'success',
					confirmButtonColor: '#3085d6',
					confirmButtonText: 'Si'
				})
				.then((result) => {
					if (result.value) {
					  	this.estadoBoton = true;
					}
				});
				this.getUsuarioPermisos('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
			});
		}
	}
	
	update(): void {
		this.kpermiso.horaInicio = this.valorHoraInicioModal;
		this.kpermiso.horaTermino = this.valorHoraTerminoModal;
		this.kpermiso["fechaInicio"] = this.valorFechaInicioModal;
		this.kpermiso["fechaTermino"] = this.valorFechaTerminoModal;
		//this.kpermiso["fechaSolicitud"] = aaaa + "-" + mm + "-" + dd;
		this.kpermiso["estadoJustificacion"] = "Solicitado";
		this.kpermiso["filePersonal"] = this.filepersonal;
		this.kpermiso.motivo = this.valorMotivoModal;

		this.kpermisosService.updateKpermiso(this.kpermiso)
		.subscribe((response) => {
			this.close();
			swal.fire('Actualizacion', `<b>Permiso</b> : ${response.mensaje}`, 'success');
			this.getUsuarioPermisos('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
		});
	}
	
	delete(kpermiso) {
		swal.fire({
			title: 'Estás seguro?',
			text: '¡No podrás revertir esto!',
			icon: 'warning',
			showCancelButton: true,
			confirmButtonColor: '#00acac',
			cancelButtonColor: '#d33',
			confirmButtonText: 'Si, elimínalo!'
		})
		.then((result) => {
			if (result.value) {
			this.kpermisosService.deleteKpermiso(kpermiso.idJustificacion, kpermiso)
			.subscribe((response) => {
				swal.fire('Eliminado!', `${response.mensaje}`, 'success');
				this.getUsuarioPermisos('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
			});
			}
		});
	}

	amKpermiso(kpermiso, am){
		this.ngModal.open(am, this.modalOptions);    
		if (kpermiso !== undefined) {      
		  this.titulo = 'Edicion de Permiso';
		  this.kpermiso = kpermiso;

		  this.valorFechaInicioModal = this.kpermiso["fechaInicio"];
		  this.valorFechaTerminoModal = this.kpermiso["fechaTermino"];
		  this.valorHoraInicioModal = this.kpermiso["horaInicio"];
		  this.valorHoraTerminoModal = this.kpermiso["horaTermino"];
		  this.valorMotivoModal = this.kpermiso["motivo"];

		  this.nuevo = false;
		  this.seleccionarCampos();
		} else {
		  this.titulo = 'Nuevo Permiso';
		  this.kpermiso = new Kpermiso();
		  this.nuevo = true;
		  this.resetCampos();
		}
	}

	close(): void {
		this.ngModal.dismissAll();
	}
}