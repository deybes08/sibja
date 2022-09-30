export var siglaSistema = "app-rrhh";
export var descripcionSistema = "Recursos Humanos";

export const eliminar = ({
    title: 'Estás seguro?',
    text: "¡No podrás revertir esto!",
    icon: "warning",
    showCancelButton: true,
    confirmButtonColor: '#28a745',
    cancelButtonColor: '#d33',
    confirmButtonText: 'Si, elimínalo!'
});

export const fecha = function(fecha) {

    var anio = fecha.getFullYear();
    var mes=fecha.getMonth()+1;
    var dia=fecha.getDate();

    var str_mes=new String(mes);
    var str_dia=new String(dia);

    if(str_mes.length===1){mes="0"+mes;}
    if(str_dia.length===1){dia="0"+dia;}

    var resultado = anio +'-'+mes +'-'+ dia;

    return resultado;
};

export const formatofecha = function(fecha) {
    var fechaSinFormato =  new Date(fecha);
    var fechaFormateada= fechaSinFormato.setDate(fechaSinFormato.getDate());
    return fechaFormateada;
}

export const formatohora = function(fecha) {
    var hora=fecha.getHours();
    var minuto=fecha.getMinutes();
    var segundo=fecha.getSeconds();
    var str_hora=new String(hora);
    var str_minuto=new String(minuto);
    var str_segundo=new String(segundo);
    if(str_hora.length===1){hora="0"+hora;}
    if(str_minuto.length===1){minuto="0"+minuto;}
    if(str_segundo.length===1){segundo="0"+segundo;}
    var horaFormateada = hora +':'+minuto +':'+segundo;
    return horaFormateada;
}


export const formatdatepicker = function (fecha) {

  var anio = fecha.year;
  var mes = fecha.month;
  var dia = fecha.day;

  var str_mes = new String(mes);
  var str_dia = new String(dia);

  if (str_mes.length === 1) {
    mes = '0' + mes;
  }
  if (str_dia.length === 1) {
    dia = '0' + dia;
  }

  var resultado = anio + '-' + mes + '-' + dia;

  return resultado;
};

export const mensajes = {
  dias_habiles: 'Solo se debe seleccionar días hábiles',
  fecha_inicio: {
    anterior: 'La fecha de inicio tiene que ser igual o posterior a la fecha actual'
  },
  fecha_fin: {
    anterior: 'La fecha de fin debe ser igual o posterior a la fecha inicio',
    fecha_maxima: 'La fecha fin no debe pasar los días permitidos para este permiso'
  },
  hora_termino: {
    hora_maxima: 'La hora no debe ser superior a las horas permitidas para este permiso',
    hora_menor_a_hora_inicio: 'La hora de término debe ser posterior a la hora de inicio'
  }
};

export const httpOptionsPDF = {
  responseType: 'arraybuffer' as 'json',

};

