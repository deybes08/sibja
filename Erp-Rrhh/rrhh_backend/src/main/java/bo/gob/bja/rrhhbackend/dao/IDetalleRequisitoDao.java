package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;
import bo.gob.bja.rrhhbackend.entities.Gestion;

public interface IDetalleRequisitoDao extends JpaRepository<DetalleRequisito, Long> {

    Page<DetalleRequisito> findByGestion(Gestion gestion, Pageable page);

    List<DetalleRequisito> findByGestion(Gestion gestion);

    @Query(value = "select * \n"
    + "from rrhh.detalle_requisito dr \n" 
    + "where not exists (select * \n"
    + "                    from rrhh.verificacion_requisito vr \n"
    + "                    where vr.id_detalle_requisito = dr.id_detalle_requito \n"
    + "                    and vr.id_file_personal = :idFilePersonal) \n"
    + "and dr.id_gestion = :idGestion and dr.estado = true", nativeQuery = true)
    List<DetalleRequisito> findRequisitosDisponibles(Long idGestion, Long idFilePersonal);
}
