package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeSp;

public interface IPersonnelEmployeeSpDao extends JpaRepository<PersonnelEmployeeSp, Long> {

        @Query(value = "select pe.* \n"
                        + "from public.personnel_employee_sp pe \n"
                        + "inner join public.asignacion_hora_sp ah on ah.emp_id = pe.id \n"
                        + "where CURRENT_DATE >= ah.fecha_fin \n"
                        + "union \n"
                        + "select pe.* \n"
                        + "from public.personnel_employee_sp pe \n"
                        + "where not exists (select * \n"
                        + "					from public.asignacion_hora_sp ah \n"
                        + "					where ah.emp_id = pe.id)", nativeQuery = true)
        List<PersonnelEmployeeSp> personasDisponiblesAsignacionSp();

        @Query(value = "select pe.* \n"
                        + "from public.personnel_employee_sp pe \n"
                        + "inner join public.asignacion_hora_sp ah on ah.emp_id = pe.id \n"
                        + "where CURRENT_DATE <= ah.fecha_fin", nativeQuery = true)
        List<PersonnelEmployeeSp> personasHorarioAsignadoSp();
}
