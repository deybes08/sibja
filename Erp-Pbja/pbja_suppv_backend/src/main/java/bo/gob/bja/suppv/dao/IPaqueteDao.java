package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.Paquete;

public interface IPaqueteDao extends JpaRepository<Paquete, Long> {

    @Query(value = "SELECT paquete.*, 0 as clazz_ \n"
            + "FROM subsidio.paquete \n"
            + "WHERE descripcion_paquete like '%' || replace(?1, '*', '%') || '%' \n"
            + "and estado = true \n"
            + "group by id_paquete \n"
            + "order by (descripcion_paquete)", countQuery = "SELECT count(*) \n"
                    + "FROM subsidio.paquete \n"
                    + "WHERE descripcion_paquete like concat('%', replace(?1, '*', '%'), '%') \n"
                    + "and estado_registro = true \n"
                    + "group by id_paquete \n"
                    + "order by (descripcion_paquete)", nativeQuery = true)
    Page<Paquete> findPaquetes(String descripcion, Pageable pageable);

    @Query(value = "select pq.* \n"
            + "from nucleo.persona p \n"
            + "inner join nucleo_bono.beneficiario b on p.idpersona = b.idpersona \n"
            + "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
            + "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
            + "inner join nucleo_bono.inscripcion i on e.id_inscripcion = i.id_inscripcion \n"
            + "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
            + "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
            + "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
            + "inner join subsidio.paquete pq on pq.id_paquete = ph.idpaquete \n"
            + "where pq.estado_registro = true and b.defuncion = false and bc.estado = true \n"
            + "and s.estado_registro = true and cs.estado_registro = true \n"
            + "and cs.estado_control_subsidio = 'HABILITADO' \n"
            + "and b.idpersona = :idPersona", nativeQuery = true)
    List<Paquete> findPaqueteByBeneficiario(Long idPersona);
}
