import { Pipe, PipeTransform } from '@angular/core';
import {Memorandum} from '../../../entities/memorandum';

@Pipe({
  name: 'filtrarMemos'
})
export class FiltrarMemosPipe implements PipeTransform {

  transform(memorandums: Memorandum[], idTipoMemorandum: number): Memorandum[] {
    if (!memorandums) { return []; }
    if (idTipoMemorandum === 0) { return memorandums; }
    return memorandums.filter(memo => memo.tipoMemorandum.idTipoMemorandum === idTipoMemorandum);
  }

}
