import { nombremes } from "./constantes";

 //chars 
 export const stackedChartOptionsAreaChartMonto = {
    chart: {
      type: 'stackedAreaChart',
      height: 450,
      useInteractiveGuideline: true,
      x: function(d){return d[0];},
      y: function(d){return d[1];},
      pointSize: 0.2,
      margin : { top: 20, right: 25, bottom: 40, left: 95 },
      controlLabels: { stacked: 'Apilado',stream: 'Corriente',expanded: 'Expandido' },
      showControls: true,
      duration: 300,
      xAxis: {
        tickFormat: function(d) {
          d = new Date(d * 1000);
          d = nombremes[d.getMonth()] + ' ' + d.getDate();
          return d;
        }
      },
      yAxis: {
        axisLabel: "Monto Expresado" + "\n"+" en (Bs)",
        axisLabelDistance: 20,
        tickFormat: function(d){
          return d3.format(',')(d)+'.Bs';
        },

      }
    }
  }

 export const stackedChartOptionsAreaChartCantidad = {
    chart: {
      type: 'stackedAreaChart',
      height: 450,
      useInteractiveGuideline: true,
      x: function(d){return d[0];},
      y: function(d){return d[1];},
      pointSize: 0.5,
      margin : { top: 20, right: 25, bottom: 40, left: 60 },
      controlLabels: { stacked: 'Apilado',stream: 'Corriente',expanded: 'Expandido' },
      showControls: true,
      duration: 300,
      xAxis: {
        tickFormat: function(d) {
          d = new Date(d * 1000);
          d = nombremes[d.getMonth()] + ' ' + d.getDate();
          return d;
        }
      },
      yAxis: {
        axisLabel: "Cantidad de Controles",
        axisLabelDistance: -5,
        tickFormat: function(d){
          return d3.format(',')(d);
        },

      }
    }
  }

  export const stackedChartOptionsMultiBarChartMonto = {
    chart: {
      type: 'multiBarChart',
      height: 450,
      margin : {
        top: 20,
        right: 20,
        bottom: 40,
        left: 95
      },
      x: function(d){return d.label},
      y: function(d){return d.value},
      controlLabels: { stacked: 'Apilado',grouped: 'Agrupado'},
      showControls: true,
      showValues: false,
      duration: 500,
      xAxis: {
        axisLabel: 'Meses de Activacion'
      },
      yAxis: {
        axisLabel: "Monto Expresado" + "\n"+" en (Bs)",
        axisLabelDistance: 25,
        tickFormat: function(d){
          return d3.format(',')(d)+'.Bs';
        },

      }
    }
  }

  export const stackedCharOptionsMultiBarChartCantidad = {
    chart: {
      type: 'multiBarChart',
      height: 450,
      margin : {
        top: 20,
        right: 20,
        bottom: 40,
        left: 85
      },
      x: function(d){return d.label},
      y: function(d){return d.value},
      controlLabels: { stacked: 'Apilado',grouped: 'Agrupado'},
      showControls: true,
      showValues: false,
      duration: 500,
      xAxis: {
        axisLabel: 'Meses de Activacion'
      },
      yAxis: {
        axisLabel: "Cantidad de Controles",
        axisLabelDistance: 10,
        tickFormat: function(d){
          return d3.format(',')(d);
        },

      }
    }
  }