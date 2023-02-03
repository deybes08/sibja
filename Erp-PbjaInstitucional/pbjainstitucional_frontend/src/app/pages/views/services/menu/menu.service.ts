import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../../environments/environment';
import { Menu } from '../../../../entities/menu';
import { Sistema } from '../../../../entities/sistema';
import { LoginService } from '../../services/login/login.service';
import { siglaSistema } from '../../../../config/constantes';

@Injectable({
  providedIn: 'root'
})
export class MenuService {

  private sigla = `${siglaSistema}`;

  private host = `${environment.host_registrarSistema}/api/menu`;

  constructor(private http: HttpClient, private loginService: LoginService) { }

  getAll(): Observable<Menu[]> {
    return this.http.get<Menu[]>(this.host);
  }

  getDetalleMenu(): Observable<Menu[]> {
    return this.http.get<Menu[]>(`${this.host}/detalle/${this.loginService.usuario.idusuario}/${this.sigla}`);
  }

  createMenu(menu: Menu): Observable<any> {
    return this.http.post<any>(this.host, menu).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateMenu(menu: Menu): Observable<any> {
    return this.http.put<any>(`${this.host}/${menu.idmenu}`, menu).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteMenu(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getListaMenuBySistema(sistema: Sistema): Observable<Menu[]> {
    return this.http.get<Menu[]>(`${this.host}/sistema/${sistema.idsistema}`);
  }

  getAllMenuActivosBySistema(sistema: Sistema):Observable<Menu[]>{
    return this.http.get<Menu[]>(`${this.host}/activo/${sistema.idsistema}`) 
  }

}
