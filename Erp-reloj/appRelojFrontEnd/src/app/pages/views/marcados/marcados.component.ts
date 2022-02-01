import { Component, OnInit } from '@angular/core';
import { FormControl } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { moment } from 'ngx-bootstrap/chronos/test/chain';
import { tap } from 'rxjs/operators';
import { MarcadorBiometrico } from '../../../entities/marcadorbiometrico';
import { Marcados } from '../../../entities/marcados';
import { MarcadorService } from '../marcador/marcador.service';
import { MarcadosService } from './marcados.service';
import swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';

@Component({
  selector: 'app-marcados',
  templateUrl: './marcados.component.html',
  styleUrls:['../../../components/paginador/paginador.component.css']
})
export class MarcadosComponent implements OnInit {

  marcados: Marcados[];
  marcador: MarcadorBiometrico;
  total: number;
  marcadorBiometricos: MarcadorBiometrico[];
  tituloPanel: string = "MARCADOS";
  loading: boolean = false;
  codigo: number;
  fechaInicio: Date;
  fechaFin: Date;
  horaInicio: Date;
  horaFin: Date;

  /*******Para paginador*******/
  buscar:any;
  paginas: number[];
  botonActivoPaginador:number = 0;
  parametrosBusqueda:object = {};
  paginaABuscar:number = 0;
  /****************************/

  constructor(private marcadosService: MarcadosService, private marcadorService: MarcadorService, 
    private activateRoute: ActivatedRoute, private paginadorService: PaginadorService) { }

  ngOnInit() {
    this.getAllMarcador();
  }

  getAllMarcador() {
    this.marcadorService.getAllMarcador()
    .subscribe((response) => {
      this.marcadorBiometricos = response;
    });
  }

  auxiliarBuscarMarcados(clave, valor, disparador, pagina, ejecutarBusqueda){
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

    this.parametrosBusqueda[clave] = valor;
    this.paginaABuscar = pagina;
  }

  buscarMarcados(marcadorBiometrico, fechaInicio, fechaFin, horaInicio, horaFin, codigo, pagina) {
    this.paginaABuscar = pagina;

    if(marcadorBiometrico!=undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo==null || codigo==='')){
      console.log("estas en marcador");
      this.getMarcadosByMarcador(marcadorBiometrico);
      this.loading=true;
    }

    if(marcadorBiometrico!=undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo!=null && codigo!=='')){
      console.log("estas en marcador codigo");
      this.getMarcadosByMarcadorCodigo(codigo, marcadorBiometrico);
      this.loading=true;
    }

    if(marcadorBiometrico!=undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo==null || codigo==='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la Fecha Fin</b>`, 'info');
      }else{
        this.getMarcadosByMarcadorFecha(marcadorBiometrico, fechaInicio, fechaFin);
        this.loading=true;
      }
    }

    if(marcadorBiometrico!=undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo!=null && codigo!=='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la Fecha Fin</b>`, 'info');
      }else{
        this.getMarcadosByMarcadorFechaCodigo(marcadorBiometrico, fechaInicio, fechaFin, codigo);
        this.loading=true;
      }
    }

    if(marcadorBiometrico!=undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo==null || codigo==='')){

      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{
        this.getMarcadosByMarcadorHora(marcadorBiometrico, horaInicio, horaFin);
        this.loading=true;
      }
    }

    if(marcadorBiometrico!=undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo!=null && codigo!=='')){

      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{
        this.getMarcadosByMarcadorHoraCodigo(marcadorBiometrico, horaInicio, horaFin, codigo);
        this.loading=true;
      }
    }

    if(marcadorBiometrico!=undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo!=null && codigo!=='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
          swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
        }else{
          this.getMarcadosByMarcadorFechaHoraCodigo(marcadorBiometrico, fechaInicio, fechaFin, horaInicio, horaFin, codigo);
          this.loading=true;
        }
      }
    }

    if(marcadorBiometrico!=undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo==null || codigo==='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
          swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
        }else{
          this.getMarcadosByMarcadorFechaHora(marcadorBiometrico, fechaInicio, fechaFin, horaInicio, horaFin);
          this.loading=true;
        }
      }
    }

    if(marcadorBiometrico==undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo!=null && codigo!=='')){
      this.getMarcadosByCodigo(codigo);
      this.loading=true;
    }

    if(marcadorBiometrico==undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null || fechaFin!=='')) && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo==null || codigo==='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        this.getMarcadosByFecha(fechaInicio, fechaFin);
        this.loading=true;
      }
    }

    if(marcadorBiometrico==undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && (horaInicio==null || horaInicio==='') && (horaFin==null || horaFin==='') && (codigo!=null && codigo!=='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        this.getMarcadosByFechaCodigo(fechaInicio, fechaFin, codigo);
        this.loading=true;
      }
    }

    if(marcadorBiometrico==undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!='')) && (codigo==null || codigo==='')){

      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{
        this.getMarcadosByHora(horaInicio, horaFin);
        this.loading=true;
      }
    }

    if(marcadorBiometrico==undefined && (fechaInicio==null || fechaInicio==='') && (fechaFin==null || fechaFin==='') && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo!=null && codigo!=='')){

      if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
        swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
      }else{
        this.getMarcadosByHoraCodigo(horaInicio, horaFin, codigo);
        this.loading=true;
      }
    }

    if(marcadorBiometrico==undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo!=null && codigo!=='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
          swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
        }else{
          this.getMarcadosByFechaHoraCodigo(fechaInicio, fechaFin, horaInicio, horaFin, codigo);
          this.loading=true;
        }
      }
    }

    if(marcadorBiometrico==undefined && ((fechaInicio!=null && fechaInicio!=='') || (fechaFin!=null && fechaFin!=='')) && ((horaInicio!=null && horaInicio!=='') || (horaFin!=null && horaFin!=='')) && (codigo==null || codigo==='')){

      if(fechaInicio==null || fechaInicio.length<10 || fechaFin==null || fechaFin.length<10){
        swal.fire('Ingrese', `<b>Fecha Inicio y la fecha Fin</b>`, 'info');
      }else{
        if(horaInicio==null || horaInicio.length<5 || horaFin==null || horaFin.length<5){
          swal.fire('Ingrese', `<b>Hora Inicio y la Hora Fin</b>`, 'info');
        }else{
          this.getMarcadosByFechaHora(fechaInicio, fechaFin, horaInicio, horaFin);
          this.loading=true;
        }
      }
    }
  }

  vaciarCampos(){
    this.marcador = undefined;
    this.codigo = undefined;
    this.fechaInicio = new Date;
    this.fechaFin = new Date;
    this.horaInicio = new Date;
    this.horaFin = new Date;
  }

  getMarcadosByMarcador(marcadorBiometrico) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcador(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading = false;
        this.reversePaginador(response);
       
      });
    });
  }
  reversePaginador(response){
    this.botonActivoPaginador = this.paginaABuscar + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta        
    this.paginas = this.paginadorService.ordenarPaginador(this.paginaABuscar, response.totalPages);
    this.paginas.reverse();
  };
  getMarcadosByMarcadorCodigo(codigo,marcadorBiometrico) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;
        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByMarcadorFecha(marcadorBiometrico, fechaInicio, fechaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorFecha(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;
        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByMarcadorFechaCodigo(marcadorBiometrico, fechaInicio, fechaFin, codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorFechaCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByMarcadorHora(marcadorBiometrico, horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorHora(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByMarcadorHoraCodigo(marcadorBiometrico, horaInicio, horaFin, codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorHoraCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByMarcadorFechaHoraCodigo(marcadorBiometrico, fechaInicio, fechaFin, horaInicio, horaFin, codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorFechaHoraCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByMarcadorFechaHora(marcadorBiometrico, fechaInicio, fechaFin, horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByMarcadorFechaHora(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByCodigo(codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByFecha(fechaInicio, fechaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByFecha(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByFechaCodigo(fechaInicio, fechaFin, codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByFechaCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByHora(horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByHora(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByHoraCodigo(horaInicio, horaFin, codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByHoraCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByFechaHoraCodigo(fechaInicio, fechaFin, horaInicio, horaFin, codigo) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByFechaHoraCodigo(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }

  getMarcadosByFechaHora(fechaInicio, fechaFin, horaInicio, horaFin) {
    this.activateRoute.paramMap.subscribe ( params => {
      let page = 0;

      this.marcadosService.getMarcadosByFechaHora(this.paginaABuscar, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as Marcados[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.marcados = response.content as Marcados[];
        this.total = this.marcados.length;
        this.loading=false;

        this.reversePaginador(response);
      });
    });
  }
}
