/*export var serverHost = 'localhost'
export var hostServer =  `https://${serverHost}:4200`;
export var host_login =  `https://${serverHost}:4200`;

export var host_rrhh = `https://${serverHost}:8788/appRRHH`;
export var host_registrarSistema = `https://${serverHost}:8781/registrarSistema`;

export var host = `https://${serverHost}:7777/bancarizacion`;
export var host_wara = `http://wara_dev.bja.gob.bo/menuPrincipal`;
//export var host_wara = `https://wara.bja.gob.bo/`;
export var recurso = '../../../../assets/';
*/
export var siglaSistema = "appbancarizacion";

/*************  Para Produccion  ***************************/
export var serverHost = 'sibja.bja.gob.bo'
export var localServerHost = 'sibja.bja.gob.bo'
export var hostServer =  `https://${serverHost}/sso-seguridad`;
export var host_login =  `https://${serverHost}/sso-seguridad`;
export var host_rrhh = `https://${localServerHost}:8788/appRRHH`;
export var host_registrarSistema = `https://${localServerHost}:8781/registrarSistema`;
export var host = `https://${localServerHost}:7777/bancarizacion`;
//export var host_wara = `http://wara_dev.bja.gob.bo/menuPrincipal`
export var host_wara = `https://wara.bja.gob.bo/menuPrincipal`
export const recurso = 'assets/';
/***********************************************************/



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


export const httpOptionsPDF ={
  responseType:'arraybuffer' as 'json',

}
