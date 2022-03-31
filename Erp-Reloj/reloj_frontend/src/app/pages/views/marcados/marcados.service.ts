import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { map, tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { Marcados } from '../../../entities/marcados';

@Injectable({
  providedIn: 'root'
})
export class MarcadosService {

  private host_appReloj=`${environment.host_appReloj}/api/marcados/biometrico`;
  
  constructor(private http: HttpClient) { }

  getMarcadosByMarcador(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/${page}/`;
    }else{
      ruta = `${this.host_appReloj}/${page}/${idmarcador}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let codigo = parametrosBusqueda["codigo"];
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todo/${page}/${codigo}`;
    }else{
      ruta = `${this.host_appReloj}/${page}/${codigo}/${idmarcador}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorFecha(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    
    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todo/${page}/${fechaInicio}/${fechaFin}`;
    }else{
      ruta = `${this.host_appReloj}/${page}/${idmarcador}/${fechaInicio}/${fechaFin}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorFechaCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    let codigo = parametrosBusqueda["codigo"];

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todo/${page}/${fechaInicio}/${fechaFin}/${codigo}`;
    }else{
      ruta = `${this.host_appReloj}/${page}/${idmarcador}/${fechaInicio}/${fechaFin}/${codigo}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorHora(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todohora/${page}/${horaInicio}/${horaFin}`;
    }else{
      ruta = `${this.host_appReloj}/hora/${page}/${idmarcador}/${horaInicio}/${horaFin}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorHoraCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    let codigo = parametrosBusqueda["codigo"];

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todohora/${page}/${horaInicio}/${horaFin}/${codigo}`;
    }else{
      ruta = `${this.host_appReloj}/hora/${page}/${idmarcador}/${horaInicio}/${horaFin}/${codigo}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorFechaHoraCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    let codigo = parametrosBusqueda["codigo"];

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todohora/${page}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}/${codigo}`;
    }else{
      ruta = `${this.host_appReloj}/horafecha/${page}/${idmarcador}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}/${codigo}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByMarcadorFechaHora(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let idmarcador = parametrosBusqueda["marcador"].idmarcador;
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    let codigo = parametrosBusqueda["codigo"];

    let ruta = "";
    if(idmarcador == undefined || idmarcador == null || idmarcador == 0){
      ruta = `${this.host_appReloj}/todohora/${page}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}`;
    }else{
      ruta = `${this.host_appReloj}/horafecha/${page}/${idmarcador}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}`;
    }
    /*************************************************************/
    return this.http.get(ruta).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let codigo = parametrosBusqueda["codigo"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todo/${page}/${codigo}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByFecha(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todo/${page}/${fechaInicio}/${fechaFin}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByFechaCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    let codigo = parametrosBusqueda["codigo"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todo/${page}/${fechaInicio}/${fechaFin}/${codigo}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByHora(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todohora/${page}/${horaInicio}/${horaFin}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByHoraCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    let codigo = parametrosBusqueda["codigo"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todohora/${page}/${horaInicio}/${horaFin}/${codigo}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByFechaHoraCodigo(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    let codigo = parametrosBusqueda["codigo"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todohora/${page}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}/${codigo}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }

  getMarcadosByFechaHora(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let fechaInicio = parametrosBusqueda["fechaInicio"];
    let fechaFin = parametrosBusqueda["fechaFin"];
    let horaInicio = parametrosBusqueda["horaInicio"];
    let horaFin = parametrosBusqueda["horaFin"];
    /*************************************************************/
    return this.http.get(`${this.host_appReloj}/todo/${page}/${fechaInicio}/${fechaFin}/${horaInicio}/${horaFin}`).pipe(
      tap((response: any) => {
        (response.content as Marcados[]).forEach(empleado => {});
      }),
      map((response: any) => {
        (response.content as Marcados[]).map(empleado => {
          return empleado;
        });
        return response;
      }),
      tap(response => {
        (response.content as Marcados[]).forEach(empleado => {});
      })
    );
  }
}
