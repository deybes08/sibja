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
                        + "f.*, \n"
                        + "TO_CHAR( \n"
                        + "   CAST(CASE \n"
                        + "        WHEN f.entrada IS NOT NULL THEN \n"
                        + "            CASE \n"
                        + "                WHEN CAST(f.entrada AS TIME) <= f.hora_entrada + (f.tolerancia * INTERVAL '1 minute') THEN '00:00' \n"
                        + "                ELSE DATE_TRUNC('minute', CAST(f.entrada AS TIME) - (CAST(f.hora_entrada AS TIME) + (f.tolerancia * INTERVAL '1 minute'))) \n"
                        + "            END \n"
                        + "        ELSE '00:00' \n"
                        + "    END AS TIME), 'HH24:MI') AS atraso, \n"
                        + "CAST(CASE \n"
                        + "    WHEN f.entrada IS NULL AND f.salida IS NULL THEN 'SIN MARCADO' \n"
                        + "    ELSE \n"
                        + "        CASE \n"
                        + "            WHEN f.entrada IS NULL OR f.salida IS NULL THEN 'INCOMPLETO' \n"
                        + "            ELSE 'COMPLETO' \n"
                        + "        END \n"
                        + "END AS VARCHAR) AS observacion, \n"
                        + "CAST(CASE \n"
                        + "    WHEN f.entrada IS NULL AND f.salida IS NULL THEN CAST(f.hora_salida AS TIME) - CAST(f.hora_entrada AS TIME) \n"
                        + "    ELSE '00:00:00' \n"
                        + "END AS VARCHAR) AS ausencia, \n"
                        + "j.descripcion as justificacion, \n"
                        + "TO_CHAR( \n"
                        + "    CAST( \n"
                        + "        CASE \n"
                        + "            WHEN f.entrada IS NOT NULL AND f.salida IS NOT NULL THEN \n"
                        + "                (CAST(f.hora_salida AS TIME) - CAST(f.hora_entrada AS TIME)) - \n"
                        + "                (CAST(f.entrada AS TIME) - (CAST(f.hora_entrada AS TIME) + (f.tolerancia * INTERVAL '1 minute'))) \n"
                        + "            ELSE \n"
                        + "                '00:00' \n"
                        + "        END \n"
                        + "    AS TIME), \n"
                        + "'HH24:MI') AS jornada \n"
                        + "FROM \n"
                        + "asistencia_por_fechas( ?1, ?2, ?3) AS f \n"
                        + "LEFT JOIN LATERAL ( \n"
                        + "SELECT \n"
                        + "    js.id, \n"
                        + "    js.fecha_inicio, \n"
                        + "    js.fecha_fin, \n"
                        + "    tb.descripcion \n"
                        + "FROM \n"
                        + "    public.justificativo_sp AS js \n"
                        + "inner join public.tipo_boleta tb on tb.id_tipo_boleta = js.id_tipo_boleta \n"
                        + "WHERE \n"
                        + "    js.id = f.id \n"
                        + "    AND f.fecha_serie BETWEEN js.fecha_inicio AND js.fecha_fin \n"
                        + "ORDER BY \n"
                        + "    js.fecha_inicio ASC, \n"
                        + "    js.id ASC \n"
                        + "LIMIT 1 \n"
                        + ") AS j ON TRUE \n"
                        + "ORDER BY \n"
                        + "f.fecha_serie;", nativeQuery = true)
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
