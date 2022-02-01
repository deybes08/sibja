import { Injectable, Input } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class PaginadorService {
  paginas: number[];
  botonActivoPaginador:number = 0;

  constructor() { }

  ordenarPaginador(paginaElegida:number, nroPaginasTotales:number){
    paginaElegida++; //Correccion para diferencia entre numeracion de paginador y numero de ruta
    this.botonActivoPaginador = paginaElegida;
 
    let limiteInferior = paginaElegida - 5; 
    let limiteSuperior = paginaElegida + 4;
  
    if(limiteInferior <= 0){
        limiteInferior = 1;
  
        if(nroPaginasTotales >= 10){
            limiteSuperior = 10;
        }else{
            limiteSuperior = nroPaginasTotales;
        }
    }
  
    if(limiteSuperior > nroPaginasTotales){
        if(nroPaginasTotales >= 10){
            limiteInferior = nroPaginasTotales - 9;
        }else{
            limiteInferior = 1;
        }
      
        limiteSuperior = nroPaginasTotales;
    }
  
    let contador = limiteInferior;  
    this.paginas = new Array();
  
    for(var i = 0; i < 5;i++){
        if(contador <= limiteSuperior){
            this.paginas.push(contador);
            contador++;
        }  
    }
  
    let auxiliar = contador;
    for(var i = auxiliar; i <= limiteSuperior; i++){
        if(contador <= limiteSuperior){
            this.paginas.push(contador);
            contador++;
        }
    }
    return this.paginas;
  }
}