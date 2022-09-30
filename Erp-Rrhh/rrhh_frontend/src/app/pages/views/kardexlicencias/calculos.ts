import {NgbCalendar, NgbDate, NgbDatepickerConfig, NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';

const config = new NgbDatepickerConfig();


/**
 * calcula la fecha de inicio que se mostrara en el input date
 * @param calend
 */

export const getFechaInicio = (calend: NgbCalendar): NgbDate => {
  const hoy = new Date();
  // const fecha_aux = new NgbDate(2022, 9, 27);
  const fecha_aux = new NgbDate(hoy.getFullYear(), hoy.getMonth() + 1, hoy.getDate());
  let fecha_inicio = fecha_aux;
  const diaSemana = getDiaSemana({year: fecha_aux.year, month: fecha_aux.month, day: fecha_aux.day}, calend);
  const totalDiasMes = getTotalDiasMes(fecha_aux);
  if (fecha_aux.day >= totalDiasMes) {
    switch (diaSemana) {
      case 1:
      case 2:
      case 3:
      case 4:
      case 7:
        fecha_inicio = new NgbDate(fecha_aux.year, fecha_aux.month + 1, 1);
        break;
      case 5:
        fecha_inicio = new NgbDate(fecha_aux.year, fecha_aux.month + 1, 3);
        break;
      case 6:
        fecha_inicio = new NgbDate(fecha_aux.year, fecha_aux.month + 1, 2);
        break;
    }
  } else {
    fecha_inicio = new NgbDate(fecha_aux.year, fecha_aux.month, fecha_aux.day + 1);
  }
  return fecha_inicio;
};

/**
 * Devuelve el número de días que tiene un mes
 * @param date
 */
export const getTotalDiasMes = (date: NgbDate): number => {
  return new Date(date.year, date.month, 0).getDate();
};

/**
 * Devuelve el dia de la semana
 * 1: Lunes, 2: Martes, 3: Miercoles, 4: Jueves, 5: Viernes, 6: Sábado 7: Domingo
 * @param date
 * @param calend
 */
export const getDiaSemana = (date: NgbDateStruct, calend: NgbCalendar): number => {
  return calend.getWeekday(new NgbDate(date.year, date.month, date.day));
};

/**
 * Metodo para poder cambiar las configuracionnes del calendario
 * @param minDate
 */
export const getCongiguracionCalendario = (minDate: NgbDateStruct): NgbDatepickerConfig => {
  config.outsideDays = 'hidden';
  config.minDate = minDate;
  return config;
};

/**
 * callback para poder enviar las fechas a deshabilitar
 * @param markDisabled
 */
export const desabilitarFechas = (markDisabled: (date: NgbDate) => boolean) => {
  return config.markDisabled = markDisabled;
};


