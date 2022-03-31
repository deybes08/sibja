import { HttpClient } from '@angular/common/http';
import { Injectable } from "@angular/core";
import { Observable, throwError } from "rxjs";
import { catchError, map, tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { Categoria } from '../../../entities/categoria';

@Injectable({
    providedIn: 'root'
})
export class CategoriaService {
  private host = `${environment.host_local}/api/categorias`;

  constructor(private http: HttpClient) {}

  getAllCategorias(): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(this.host);
  }

  getCategoriaById(idcategoria: number): Observable<any> {
    return this.http.get<any>(`${this.host}/${idcategoria}`);
  }

  getAllCategoriaPage(page: number, parametrosBusqueda: object): Observable<any> {
    /***************extraer variables del objeto******************/
    let descripcion = parametrosBusqueda["descripcion"];
    /*************************************************************/
    return this.http.get(`${this.host}/page/${page}/${descripcion}`).pipe(
      tap((response: any) => {
        (response.content as Categoria[]).forEach((categoria) => {});
      }),
      map((response: any) => {
        (response.content as Categoria[]).map((categoria) => {
          return categoria;
        });
        return response;
      }),
      tap((response) => {
        (response.content as Categoria[]).forEach((categoria) => {});
      })
    );
  }

  createCategoria(categoria: Categoria): Observable<any> {
    return this.http.post<any>(this.host, categoria).pipe(
      catchError((e) => {
        console.log(e.error.mensaje);
        Swal.fire("Error al Crear", e.error.mensaje, "error");
        return throwError(e);
      })
    );
  }

  updateCategoria(categoria: Categoria): Observable<any> {
    return this.http.put<any>(`${this.host}/${categoria.idcategoria}`, categoria).pipe(
      catchError((e) => {
        console.log(e.error.mensaje);
        Swal.fire("Error al editar ", e.error.mensaje, "error");
        return throwError(e);
      })
    );
  }

  getAllCategoriasVigentes(estado: String): Observable<Categoria[]> {
    return this.http.get<Categoria[]>(`${this.host}/vigente/${estado}`);
  }
}
