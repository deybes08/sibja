package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeScP;

public interface IPersonnelEmployeeScPDao extends JpaRepository<PersonnelEmployeeScP, Long> {

    @Query(value = "select pe.* \n"
            + "from public.personnel_employee_scp pe \n"
            + "inner join public.asignacion_hora_scp ah on ah.emp_id = pe.id \n"
            + "where CURRENT_DATE >= ah.fecha_fin \n"
            + "union \n"
            + "select pe.* \n"
            + "from public.personnel_employee_scp pe \n"
            + "where not exists (select * \n"
            + "					from public.asignacion_hora_scp ah \n"
            + "					where ah.emp_id = pe.id)", nativeQuery = true)
    List<PersonnelEmployeeScP> personasDisponiblesAsignacionScPs();

    @Query(value = "select pe.* \n"
            + "from public.personnel_employee_scp pe \n"
            + "inner join public.asignacion_hora_scp ah on ah.emp_id = pe.id \n"
            + "where CURRENT_DATE <= ah.fecha_fin", nativeQuery = true)
    List<PersonnelEmployeeScP> personasHorarioAsignadoScP();
}
