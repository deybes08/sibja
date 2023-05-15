export var siglaSistema = "app-pbja";
export var descripcionSistema = "Programa Bono Juana Azurduy";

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

export const formatdatepicker = function(fecha) {

    var anio = fecha.year;
    var mes=fecha.month;
    var dia=fecha.day;

    var str_mes=new String(mes);
    var str_dia=new String(dia);

    if(str_mes.length===1){mes="0"+mes;}
    if(str_dia.length===1){dia="0"+dia;}

    var resultado = anio +'-'+mes +'-'+ dia;

    return resultado;
};

export const keySedem = 'ewAiAE4ATwBNAEIAUgBFAF8AVQBTAFUAQQBSAEkATwAiADoAIgBBAEQATQBJAE4ASQBTAFQAUgBBAEQATwBSACAAQQBEAE0ASQBOAEkAUwBUAFIAQQBEAE8AUgAgAEEARABNAEkATgBJAFMAVABSAEEARABPAFIAIgAsACIASQBEAFMARQBHAF8AUABFAFIAUwBPAE4AQQBfAEUAWABUACIAOgAxACwAIgBOAE8ATQBCAFIARQBTACIAOgAiAEEARABNAEkATgBJAFMAVABSAEEARABPAFIAIgAsACIAQQBQAF8AUABBAFQARQBSAE4ATwAiADoAIgBBAEQATQBJAE4ASQBTAFQAUgBBAEQATwBSACIALAAiAEEAUABfAE0AQQBUAEUAUgBOAE8AIgA6ACIAQQBEAE0ASQBOAEkAUwBUAFIAQQBEAE8AUgAiACwAIgBOAFIATwBfAEMASQAiADoAIgAxADAAMAAwACIALAAiAEkARABDAF8ARQBYAFAARQBEAEkARABPACIAOgAyADEALAAiAEUAWABQAEUARABJAEQATwAiADoAIgBMAEEAIABQAEEAWgAiACwAIgBVAE4ASQBEAEEARABfAEEAVQBUAE8AUgBJAFoAQQAiADoAIgBHAEUAUgBFAE4AQwBJAEEAIABEAEUAIABTAFUAQgBTAEkARABJAE8AUwAiACwAIgBVAE4ASQBEAEEARABBAFUAVABPAFIASQBaAEEAIgA6AG4AdQBsAGwALAAiAFAARQBSAEYASQBMACIAOgAiAEEARABNAEkATgBfAFMASQBTACIALAAiAEkARABTAEUARwBfAFAARQBSAEYASQBMACIAOgAxACwAIgBMAE8ARwBJAE4AIgA6ACIAQQBEAE0ASQBOACIALAAiAEkARABTAEUARwBfAFUAUwBVAEEAUgBJAE8AXwBTAEkAUwBUAEUATQBBACIAOgAxACwAIgBJAEQARwBFAE4AXwBJAE4AUwBUAEkAVABVAEMASQBPAE4AUwBVAEMAVQBSAFMAQQBMACIAOgAxADEALAAiAFMAVQBDAFUAUgBTAEEATAAiADoAIgBTAE8AUABPAEMAQQBDAEgASQAgAEMARQBOAFQAUgBBAEwAIABMAEEAIABQAEEAWgAiACwAIgBJAEQARwBFAE4AXwBJAE4AUwBUAEkAVABVAEMASQBPAE4AIgA6ADUALAAiAEkATgBTAFQASQBUAFUAQwBJAE8ATgAiADoAIgBHAEUAUgBFAE4AQwBJAEEAIABEAEUAIABTAFUAQgBTAEkARABJAE8AUwAiACwAIgBJAEQARwBFAE4AXwBVAEIASQBDAEEAQwBJAE8ATgAiADoAMgAsACIAVQBCAEkAQwBBAEMASQBPAE4AIgA6ACIATABBACAAUABBAFoAIgAsACIARgBFAEMASABBAF8AQwBSAEUAQQBDAEkATwBOACIAOgAiADAAMAAwADEALQAwADEALQAwADEAVAAwADAAOgAwADAAOgAwADAAIgAsACIAQwBBAE0AQgBJAEEAUgBfAFAAQQBTAFMAVwBPAFIARAAiADoAZgBhAGwAcwBlACwAIgBTAHQAYQB0AGUAIgA6ADAALAAiAFUAbgBpAGQAYQBkAEUAagBlAGMAdQB0AG8AcgBhACIAOgBuAHUAbABsACwAIgBJAG4AcwB0AGkAdAB1AGMAaQBvAG4AIgA6AG4AdQBsAGwALAAiAE0AbwBkAHUAbABvACIAOgBuAHUAbABsACwAIgBTAGkAcwB0AGUAbQBhACIAOgBuAHUAbABsACwAIgBHAGUAcwB0AGkAbwBuACIAOgBuAHUAbABsACwAIgBVAHMAdQBhAHIAaQBvACIAOgBuAHUAbABsACwAIgBVAHIAbAAiADoAbgB1AGwAbAB9AA==';


export const httpOptionsPDF = {
  responseType: 'arraybuffer' as 'json',
};

export const dfechaActual = (new Date(new Date().getFullYear(), new Date().getMonth(), new Date().getDate()).toISOString().split('T')[0]).toString();

export const bloquearRetrocesoNavegador = function() {
    history.pushState(null, null, document.URL);
    window.addEventListener('popstate', function(event) {
      history.pushState(null, null, document.URL);
    });
};
