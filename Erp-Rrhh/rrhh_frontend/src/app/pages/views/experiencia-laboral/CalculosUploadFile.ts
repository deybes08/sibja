const unidadTamanioArchivo = 1024;
const archivosArr = [];


export const getTamanioArchivo = (tamañoArchivo: number): number => {
  if (tamañoArchivo > 0) {
    if (tamañoArchivo < unidadTamanioArchivo * unidadTamanioArchivo) {
      tamañoArchivo = parseFloat((tamañoArchivo / unidadTamanioArchivo).toFixed(2));
    } else if (
      tamañoArchivo <
      unidadTamanioArchivo * unidadTamanioArchivo * unidadTamanioArchivo
    ) {
      tamañoArchivo = parseFloat(
        (unidadTamanioArchivo / unidadTamanioArchivo / unidadTamanioArchivo).toFixed(2)
      );
    }
  }

  return tamañoArchivo;
};

export const getArchivoTamanioUnidad = (tamañoArchivo: number) => {
  let tamanioArchivoPalabras = 'bytes';

  if (tamañoArchivo > 0) {
    if (tamañoArchivo < unidadTamanioArchivo) {
      tamanioArchivoPalabras = 'bytes';
    } else if (tamañoArchivo < unidadTamanioArchivo * unidadTamanioArchivo) {
      tamanioArchivoPalabras = 'KB';
    } else if (
      tamañoArchivo <
      unidadTamanioArchivo * unidadTamanioArchivo * unidadTamanioArchivo
    ) {
      tamanioArchivoPalabras = 'MB';
    }
  }

  return tamanioArchivoPalabras;
};

export const procesarArchivos = (archivos, idExperienciaLaboral) => {
  for (const archivo of archivos) {
    const reader = new FileReader();
    reader.readAsDataURL(archivo);
    reader.onload = (event: any) => {
      archivosArr.push({
        nombre: archivo.name,
        tamanio: getTamanioArchivo(archivo.size) + ' ' + getArchivoTamanioUnidad(archivo.size),
        tipo: archivo.type,
        img: event.target.result,
        progreso: 0
      });
    };
  }
};

export const validarTipoArchivo = (archivo): boolean => {
  const reg = /(.*?)\.(jpg|bmp|jpeg)$/;
  const extensionesPermitidas: Array<string> = ['jpg', 'jpeg', 'bmp'];
  let ok = false;
  extensionesPermitidas.forEach(extension => {
    if (archivo.type.match('image/' + extension)) { ok = true; }
  });
  if (!ok) { return false; } else {
    return true;
  }
};

export const validarTipoArchivoPdf = (archivo): boolean => {
  const reg = /(.*?)\.(pdf)$/;
  const extensionesPermitidas: Array<string> = ['pdf'];
  let ok = false;
  extensionesPermitidas.forEach(extension => {
    if (archivo.type.match('application/' + extension)) { ok = true; }
  });
  if (!ok) { return false; } else {
    return true;
  }
};

export const validarArchivoXlsx = (archivo): boolean => {
  const esTipoValido = archivo.type === 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet';
  console.log('esTipoValido', esTipoValido);
    const tieneExtensionValida = archivo.name.toLowerCase().endsWith('.xlsx');

  console.log('tieneExtensionValida', tieneExtensionValida);

  return esTipoValido && tieneExtensionValida ? true:false;
}

