import {HttpClient} from '@angular/common/http';
import {Injectable} from '@angular/core';
import {Observable, throwError} from 'rxjs';
import {catchError} from 'rxjs/operators';
import {environment} from '../../../../environments/environment';
import {Permiso} from '../../../entities/Permiso';
import {ParametrosReporte} from '../../../parametros/ParametrosReporte';
import {httpOptionsPDF} from '../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class PermisoService {

  private host = `${environment.host}/api/permiso`;

  constructor(private http: HttpClient) { }

  getAllPermiso(): Observable<Permiso[]> {
    return this.http.get<Permiso[]>(`${this.host}`);
  }

  getPermiso(idpermiso: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idpermiso}`);
  }

  createPermiso(permiso: Permiso): Observable<Permiso> {
    return this.http.post<Permiso>(`${this.host}`, permiso);
  }

  updatePermiso(permiso: Permiso): Observable<Permiso> {
    return this.http.put<Permiso>(`${this.host}/${permiso.idJustificacion}`, permiso);
  }

  /*updatePermiso(permiso:Permiso):Observable<any>{
    return this.http.put<any>(`${this.host}/${permiso.idLimitePermitido}`, permiso).pipe(
      catchError(e=>{
        if(e.status == 400){
          return throwError(e);
        }
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }*/

  deletePermiso(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.error(e.error.mensaje);
        return throwError(e);
      })
    );
  }

  listarPermisosUsuario(
    pagina: number,
    estado: string,
    inicio: string,
    fin: string,
    idusuario: number): Observable<any> {
    return this.http.get<any>(`${this.host}/listar/${pagina}/${estado}/${inicio}/${fin}/${idusuario}`);
  }

  getReporteSolicitudPermiso(parametrosReporte: ParametrosReporte): Observable<any> {
    return this.http.post<any>(`${this.host}/reporte/solicitud`, parametrosReporte, httpOptionsPDF);
  }
}
