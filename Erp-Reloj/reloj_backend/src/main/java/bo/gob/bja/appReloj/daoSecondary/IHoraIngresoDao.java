package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.HoraIngreso;

public interface IHoraIngresoDao extends JpaRepository<HoraIngreso, Long> {

    @Query(value = "select * \n"
            + "from public.horario_ingreso hi \n"
            + "where hi.estado = 'ACTIVO';", nativeQuery = true)
    List<HoraIngreso> listHoraIngresoActivo();
}
