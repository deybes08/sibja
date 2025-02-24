package bo.gob.bja.appReloj.daoSecondary;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.IclockTransaction;

public interface IIclockTransactionDao extends JpaRepository<IclockTransaction, Long> {

        @Query(value = "select * \n"
                        + "from public.iclock_transaction \n"
                        + "where emp_code = :empCode \n"
                        + "and date(punch_time) between :fechaInicio and :fechaFin", nativeQuery = true)
        List<IclockTransaction> listaMarcadosByPersonaAndFecha(String empCode, LocalDate fechaInicio,
                        LocalDate fechaFin);

        @Query(value = "SELECT \n"
                        + "*, \n"
                        + "cast(case \n"
                        + "	when entrada is not null then \n"
                        + "		case \n"
                        + "			when CAST(entrada AS time) <= hora_entrada + (tolerancia * INTERVAL '1 minute') then '00:00:00' \n"
                        + "			else CAST(entrada AS time) - (CAST(hora_entrada AS time) + (tolerancia * INTERVAL '1 minute')) \n"
                        + "		end \n"
                        + "	else '00:00:00' \n"
                        + "end as time) atraso, \n"
                        + "cast(case \n"
                        + "	when entrada is null and salida is null then 'SIN MARCADO' \n"
                        + "	else \n"
                        + "		case \n"
                        + "			when entrada is null or salida is null then 'INCOMPLETO' \n"
                        + "			else 'COMPLETO' \n"
                        + "		end \n"
                        + "end as varchar) observacion, \n"
                        + "cast(case \n"
                        + "	when entrada is null and salida is null then CAST(hora_salida AS time) - CAST(hora_entrada AS time) \n"
                        + "	else '00:00:00' \n"
                        + "end as varchar) ausencia, \n"
                        + "cast('PENDIENTE'as varchar) justificacion, \n"
                        + "cast(case \n"
                        + "	when entrada is not null and salida is not null then (CAST(hora_salida AS time) - CAST(hora_entrada AS time)) - (CAST(entrada AS time) - (CAST(hora_entrada AS time) + (tolerancia * INTERVAL '1 minute'))) \n"
                        + "	else '00:00:00' \n"
                        + "end as time) jornada \n"
                        + "FROM asistencia_por_fechas(?1, ?2, ?3);", nativeQuery = true)
        public List<Object[]> listaAsistenciaByEmpleado(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
                        String codEmpParametro);

        @Query(value = "select \n"
                        + "	cod_emp, \n"
                        + "	to_char(sum(case \n"
                        + "        when entrada is not null then \n"
                        + "            case \n"
                        + "                when CAST(entrada AS time) <= hora_entrada + (tolerancia * INTERVAL '1 minute') then interval '0' \n"
                        + "                else CAST(entrada AS time) - (CAST(hora_entrada AS time) + (tolerancia * INTERVAL '1 minute')) \n"
                        + "            end \n"
                        + "        else interval '0' \n"
                        + "    end), 'HH24:MI') as atraso, \n"
                        + "	to_char(sum(case \n"
                        + "       when entrada is not null and salida is not null then (CAST(hora_salida AS time) - CAST(hora_entrada AS time)) - (CAST(entrada AS time) - (CAST(hora_entrada AS time) + (tolerancia * INTERVAL '1 minute'))) \n"
                        + "        else interval '0' \n"
                        + "    end), 'HH24:MI') as jornada \n"
                        + "from public.asistencia_por_fechas(?1, ?2, ?3) \n"
                        + "group by (cod_emp)", nativeQuery = true)
        public Object[] listSumatoria(LocalDate fechaInicioParametro, LocalDate fechaFinParametro,
                        String codEmpParametro);

}
