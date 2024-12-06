package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.DetalleHora;

public interface IDetalleHoraDao extends JpaRepository<DetalleHora, Long> {

    @Query(value = "select dh.* \n"
            + "from public.horario_ingreso hi \n"
            + "inner join public.detalle_hora dh on dh.id_horario_ingreso = hi.id_horario_ingreso \n"
            + "where dh.id_horario_ingreso = :idHoraIngreso", nativeQuery = true)
    List<DetalleHora> findByHoraIngresoIdHorarioIngreso(Long idHoraIngreso);
}
