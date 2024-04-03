import { ParametrosReporte } from "../entities/parametrosReporte";

export var siglaSistema = "app-pbjaGerencial";
export var descripcionSistema = "Pbja Gerencial";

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

export const verificadorFiltroReporte = function(parametrosReporte:ParametrosReporte) {

    let nuevoParametroReporte = new ParametrosReporte();
    nuevoParametroReporte.tipo = parametrosReporte.tipo;
    nuevoParametroReporte.usuario = parametrosReporte.usuario;
    nuevoParametroReporte.tipoActivacion = parametrosReporte.tipoActivacion;
    nuevoParametroReporte.activacion = parametrosReporte.activacion;

    if (parametrosReporte.fechaInicio === undefined || parametrosReporte.fechaInicio === "undefined"){nuevoParametroReporte.fechaInicio = '2015-01-01';}else{nuevoParametroReporte.fechaInicio = parametrosReporte.fechaInicio;}

    if (parametrosReporte.fechaFin === undefined || parametrosReporte.fechaFin === "undefined"){nuevoParametroReporte.fechaFin = (new Date().toISOString().split('T')[0]).toString();}else{nuevoParametroReporte.fechaFin = parametrosReporte.fechaFin;}

    if (parametrosReporte.gestion === undefined || parametrosReporte.gestion === "undefined"){nuevoParametroReporte.gestion = '%';}else{nuevoParametroReporte.gestion = parametrosReporte.gestion;}

    if (parametrosReporte.mes === undefined || parametrosReporte.mes === "undefined"){nuevoParametroReporte.mes = '%';}else{nuevoParametroReporte.mes = parametrosReporte.mes;}

    /*if (parametrosReporte.gestion === undefined || parametrosReporte.gestion === "undefined"){nuevoParametroReporte.gestion = '%';
    }else{
        nuevoParametroReporte.gestion = parametrosReporte.gestion;
        nuevoParametroReporte.fechaInicio = (new Date(parseInt(parametrosReporte.gestion), 0, 1).toISOString().split('T')[0]).toString();
        nuevoParametroReporte.fechaFin = (new Date(parseInt(parametrosReporte.gestion), 11, 31).toISOString().split('T')[0]).toString();
    } 

    if (parametrosReporte.mes === undefined || parametrosReporte.mes === "undefined"){nuevoParametroReporte.mes = '%';}else{nuevoParametroReporte.mes = parametrosReporte.mes;}

    if (parametrosReporte.mes !== '%' && parametrosReporte.mes !== undefined  && parametrosReporte.mes !== "undefined" 
     && parametrosReporte.gestion !== '%' && parametrosReporte.gestion !== undefined && parametrosReporte.gestion !== "undefined"){
        nuevoParametroReporte.fechaInicio = (new Date(parseInt(parametrosReporte.gestion), dameMes(parametrosReporte.mes), 1).toISOString().split('T')[0]).toString();
        nuevoParametroReporte.fechaFin = (new Date(parseInt(parametrosReporte.gestion), dameMes(parametrosReporte.mes)+1, 0).toISOString().split('T')[0]).toString();
    }*/

    if (parametrosReporte.departamento === undefined || parametrosReporte.departamento === "undefined"){nuevoParametroReporte.departamento = '%';}else{nuevoParametroReporte.departamento = parametrosReporte.departamento;}

    if (parametrosReporte.provincia === undefined || parametrosReporte.provincia === "undefined"){nuevoParametroReporte.provincia = '%';}else{nuevoParametroReporte.provincia = parametrosReporte.provincia;}

    if (parametrosReporte.municipio === undefined || parametrosReporte.municipio === "undefined"){nuevoParametroReporte.municipio = '%';}else{nuevoParametroReporte.municipio = parametrosReporte.municipio;}

    if (parametrosReporte.redSalud === undefined || parametrosReporte.redSalud === "undefined"){nuevoParametroReporte.redSalud = '%';}else{nuevoParametroReporte.redSalud = parametrosReporte.redSalud;}

    if (parametrosReporte.centroSalud === undefined || parametrosReporte.centroSalud === "undefined"){nuevoParametroReporte.centroSalud = '%';}else{nuevoParametroReporte.centroSalud = parametrosReporte.centroSalud;}    

    if (parametrosReporte.medico === undefined || parametrosReporte.medico === "undefined"){nuevoParametroReporte.medico = '%';}else{nuevoParametroReporte.medico = parametrosReporte.medico;}    

    if (parametrosReporte.idactivacion === undefined){nuevoParametroReporte.idactivacion = 0;}else{nuevoParametroReporte.idactivacion = parametrosReporte.idactivacion;}

    if (parametrosReporte.obsBeneficiario === undefined || parametrosReporte.obsBeneficiario === "undefined"){nuevoParametroReporte.obsBeneficiario = '%';}else{nuevoParametroReporte.obsBeneficiario = parametrosReporte.obsBeneficiario;}   

    if (parametrosReporte.obsTitular === undefined || parametrosReporte.obsTitular === "undefined"){nuevoParametroReporte.obsTitular = '%';}else{nuevoParametroReporte.obsTitular = parametrosReporte.obsTitular;}   

    if (parametrosReporte.dyear && Array.isArray(parametrosReporte.dyear)){nuevoParametroReporte.dyear = parametrosReporte.dyear;}else{nuevoParametroReporte.dyear = []}

    if (parametrosReporte.dmonth && Array.isArray(parametrosReporte.dmonth)){nuevoParametroReporte.dmonth = parametrosReporte.dmonth;}else{nuevoParametroReporte.dmonth = []}

    if (parametrosReporte.ddepartament && Array.isArray(parametrosReporte.ddepartament)){nuevoParametroReporte.ddepartament = parametrosReporte.ddepartament;}else{nuevoParametroReporte.ddepartament = []} 

    if (parametrosReporte.dmunicipality && Array.isArray(parametrosReporte.dmunicipality)){nuevoParametroReporte.dmunicipality = parametrosReporte.dmunicipality;}else{nuevoParametroReporte.dmunicipality = []}

    if (parametrosReporte.dhealthNetwork && Array.isArray(parametrosReporte.dhealthNetwork)){nuevoParametroReporte.dhealthNetwork = parametrosReporte.dhealthNetwork;}else{nuevoParametroReporte.dhealthNetwork = []}

    if (parametrosReporte.dhealthSector && Array.isArray(parametrosReporte.dhealthSector)){nuevoParametroReporte.dhealthSector = parametrosReporte.dhealthSector;}else{nuevoParametroReporte.dhealthSector = []}

    if (parametrosReporte.dhealthLevel && Array.isArray(parametrosReporte.dhealthLevel)){nuevoParametroReporte.dhealthLevel = parametrosReporte.dhealthLevel;}else{nuevoParametroReporte.dhealthLevel = []}
    
    if (parametrosReporte.dhealthCenter && Array.isArray(parametrosReporte.dhealthCenter)){nuevoParametroReporte.dhealthCenter = parametrosReporte.dhealthCenter;}else{nuevoParametroReporte.dhealthCenter = []}

    if (parametrosReporte.dbrigade && Array.isArray(parametrosReporte.dbrigade)){nuevoParametroReporte.dbrigade = parametrosReporte.dbrigade;}else{nuevoParametroReporte.dbrigade = []}

    if (parametrosReporte.dpackageStatus && Array.isArray(parametrosReporte.dpackageStatus)){nuevoParametroReporte.dpackageStatus = parametrosReporte.dpackageStatus;}else{nuevoParametroReporte.dpackageStatus = []}

    if (parametrosReporte.dtypeReport === undefined || parametrosReporte.dtypeReport === null){nuevoParametroReporte.dtypeReport = 3;}else{nuevoParametroReporte.dtypeReport = parametrosReporte.dtypeReport;}

    return nuevoParametroReporte;
};

const dameMes = function(mes){
    let indice = 0;
    switch (mes) {
        case 'Enero': indice = 0; break;
        case 'Febrero': indice = 1; break;
        case 'Marzo': indice = 2; break;
        case 'Abril': indice = 3; break;
        case 'Mayo': indice = 4; break;
        case 'Junio': indice = 5; break;
        case 'Julio': indice = 6; break;
        case 'Agosto': indice = 7; break;
        case 'Septiembre': indice = 8; break;
        case 'Octubre': indice = 9; break;
        case 'Noviembre': indice = 10; break;
        case 'Diciembre': indice = 11; break;
    }
    return indice;
}

export const httpOptionsPDF ={
  responseType:'arraybuffer' as 'json',
  reportProgress:true  
}

/*export const gestiones = JSON.stringify([{id:'2016',desc:'2016'},{id:'2017',desc:'2017'},{id:'2018',desc:'2018'},
{id:'2019',desc:'2019'},{id:'2020',desc:'2020'},{id:'2021',desc:'2021'},{id:'2022',desc:'2022'},{id:'2023',desc:'2023'}]);
*/

export const gestiones = function(){
    const gestion = [];
    for (let i = 2016; i <= new Date().getFullYear(); i++) {
        gestion.push({id:i.toString(),desc:i.toString()});
    }
    return gestion;
}

export const meses = JSON.stringify([{id:'01',desc:'Enero'},{id:'02',desc:'Febrero'},{id:'03',desc:'Marzo'},
{id:'04',desc:'Abril'},{id:'05',desc:'Mayo'},{id:'06',desc:'Junio'},{id:'07',desc:'Julio'},{id:'08',desc:'Agosto'},
{id:'09',desc:'Septiembre'},{id:'10',desc:'Octubre'},{id:'11',desc:'Noviembre'},{id:'12',desc:'Diciembre'}]);

export const mesesInt = JSON.stringify([{id:1,desc:'Enero'},{id:2,desc:'Febrero'},{id:3,desc:'Marzo'},
{id:4,desc:'Abril'},{id:5,desc:'Mayo'},{id:6,desc:'Junio'},{id:7,desc:'Julio'},{id:8,desc:'Agosto'},
{id:9,desc:'Septiembre'},{id:10,desc:'Octubre'},{id:11,desc:'Noviembre'},{id:12,desc:'Diciembre'}]);

export const nombremes = ['Ene', 'Feb', 'Mar', 'Abr', 'May', 'Jun', 'Jul', 'Ago', 'Sep', 'Oct', 'Nov', 'Dic'];

export const danio = new Date(new Date(new Date().getFullYear(), new Date().getMonth(), new Date().getDate()-1).toISOString().split('T')[0]).getFullYear();
export const dmes = new Date(new Date(new Date().getFullYear(), new Date().getMonth(), new Date().getDate()-1).toISOString().split('T')[0]).getMonth()+1;
export const ddia = new Date(new Date(new Date().getFullYear(), new Date().getMonth(), new Date().getDate()-1).toISOString().split('T')[0]).getDate()+1;
export const dfechainicio = (new Date(new Date().getFullYear(), 0, 1).toISOString().split('T')[0]).toString();
export const dfechafin = (new Date(new Date().getFullYear(), new Date().getMonth(), new Date().getDate()-1).toISOString().split('T')[0]).toString();
export const dfechafinActual = (new Date(new Date().getFullYear(), new Date().getMonth(), new Date().getDate()).toISOString().split('T')[0]).toString();

export const brigade = JSON.stringify([{id:'SI',desc:'SI'},{id:'NO',desc:'NO'}]);

export const packageStatus = JSON.stringify([{id:'ACTIVADO',desc:'HABILITADO'},{id:'ENTREGADO',desc:'ENTREGADO'}]);

export const typeReport = JSON.stringify([{id:1,desc:'RESUMEN'},{id:2,desc:'DETALLE'},{id:3,desc:'RESUMEN Y DETALLE'}]);

export const quitarAcentos = function (str) {
    return str.normalize("NFD").replace(/[\u0300-\u036f]/g, "");
}