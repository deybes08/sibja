import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from './../../../../../environments/environment';
import { Menu } from '../../../../entities/menu';
import { SubMenu } from '../../../../entities/submenu';

@Injectable({
  providedIn: 'root'
})
export class SubmenuService {

  private host = `${environment.host_registrarSistema}/api/submenu`;

  constructor(private http: HttpClient) { }

  getBuscarSubMenu(menu: Menu): Observable<SubMenu[]> {
    return this.http.get<SubMenu[]>(`${this.host}/buscar/${menu.idmenu}`);
  }

  createSubMenu(submenu: SubMenu): Observable<any> {
    return this.http.post<any>(this.host, submenu).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateSubMenu(submenu: SubMenu): Observable<any> {
    return this.http.put<any>(`${this.host}/${submenu.idsubmenu}`, submenu).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteSubMenu(id: number): Observable<any> {
    return this.http.delete<any>(`${this.host}/${id}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  getSubMenuNoAsignados(idrol: number, idmenu: number): Observable<SubMenu[]> {
    return this.http.get<SubMenu[]>(`${this.host}/noasignados/${idrol}/${idmenu}`);
  }

  getSubMenuAsignados(idrol: number, idmenu: number): Observable<SubMenu[]> {
    return this.http.get<SubMenu[]>(`${this.host}/asignados/${idrol}/${idmenu}`);
  }
}
