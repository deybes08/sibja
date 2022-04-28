export var siglaSistema = "app-pbja";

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

//propiedades del reporte
export class parametrosReporte {
    gestion: string;
    mes: string;
    departamento: string;
    provincia: string;
    municipio: string;
    redSalud: string;
    centroSalud: string;
}

export const gestiones = JSON.stringify([{id:'*',desc:'TODOS'},{id:'2016',desc:'2016'},{id:'2017',desc:'2017'},{id:'2018',desc:'2018'},
{id:'2019',desc:'2019'},{id:'2020',desc:'2020'},{id:'2021',desc:'2021'},{id:'2022',desc:'2022'}]);
