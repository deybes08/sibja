import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, throwError } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from './../../../../../environments/environment';
import { Producto } from '../../../../entities/suppv/producto';

@Injectable({
  providedIn: 'root'
})
export class ProductoService {

  private host = `${environment.host}/api/producto`;

  constructor(private http: HttpClient) { }

  getAllProducto(): Observable<Producto[]> {
    return this.http.get<Producto[]>(this.host);
  }

  getAllProductos(page: number, buscar: string): Observable<any> {
    return this.http.get(this.host + '/page/' + page  + '/' + buscar).pipe(
      tap((response: any) => {
        (response.content as Producto[]).forEach(producto => {});
      }),
      map((response: any) => {
        (response.content as Producto[]).map(producto => {
          return producto;
        });
        return response;
      }),
      tap(response => {
        (response.content as Producto[]).forEach(producto => {});
      })
    );
  }

  createProducto(producto: Producto): Observable<any> {
    return this.http.post<any>(this.host, producto).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Crear', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  updateProducto(producto: Producto): Observable<any> {
    return this.http.put<any>(`${this.host}/${producto.idProducto}`, producto).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Editar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }

  deleteProducto(producto: Producto): Observable<any> {
    return this.http.delete<any>(`${this.host}/${producto.idProducto}`).pipe(
      catchError(e => {
        console.log(e.error.mensaje);
        swal.fire('Error al Eliminar', e.error.mensaje, 'error');
        return throwError(e);
      })
    );
  }
}
