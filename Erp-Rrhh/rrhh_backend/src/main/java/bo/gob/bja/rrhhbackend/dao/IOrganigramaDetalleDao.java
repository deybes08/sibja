package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Organigrama;
import bo.gob.bja.rrhhbackend.entities.OrganigramaDetalle;
import bo.gob.bja.rrhhbackend.entities.UnidadOrganizacional;

public interface IOrganigramaDetalleDao extends JpaRepository<OrganigramaDetalle, Long> {

    List<OrganigramaDetalle> findByEstadoRegistro(Boolean estadoRegistro);

    Page<OrganigramaDetalle> findByOrganigramaAndUnidadorganizacionalAndEstadoRegistroTrue(Organigrama organigrama,
            UnidadOrganizacional unidadOrganizacional, Pageable pageable);

    Page<OrganigramaDetalle> findByOrganigramaAndEstadoRegistroTrue(Organigrama organigrama, Pageable pageable);

    List<OrganigramaDetalle> findByUnidadorganizacionalAndEstadoRegistroTrue(UnidadOrganizacional unidadOrganizacional);

    @Query(value = "select od.* \n"
            + "from estructura_organizacional.organigrama_detalle as od join estructura_organizacional.unidad_organizacional uo using(iduo)\n"
            + "where not exists (select condicion_laboral.*\n"
            + "                    from estructura_organizacional.organigrama_detalle join rrhh.condicion_laboral using(idorganigramadetalle)\n"
            + "                    where organigrama_detalle.idorganigramadetalle=od.idorganigramadetalle and condicion_laboral.estado is true)	\n"
            + "and od.estado = 'VIGENTE' and od.estado_registro is true and uo.iduo=:iduo", nativeQuery = true)
    List<OrganigramaDetalle> findDetalleByUnidadOrganizacional(Long iduo);

    @Transactional
    @Modifying
    @Query(value = "update estructura_organizacional.organigrama_detalle set estado=:estado where idorganigrama=:idorganigrama ", nativeQuery = true)
    void actulaizarOrganigramaDetalle(String estado, Long idorganigrama);

    @Query(value = "select od.* \n"
            + "from estructura_organizacional.organigrama_detalle as od join estructura_organizacional.unidad_organizacional uo using(iduo)\n"
            + "where not exists (select condicion_laboral.*\n"
            + "                    from estructura_organizacional.organigrama_detalle join rrhh.condicion_laboral using(idorganigramadetalle)\n"
            + "                    where organigrama_detalle.idorganigramadetalle=od.idorganigramadetalle and condicion_laboral.estado is true)	\n"
            + "and od.estado = 'VIGENTE' and od.estado_registro is true and uo.iduo=:iduo and od.item <> 'N/C'", nativeQuery = true)
    List<OrganigramaDetalle> findDetalleByUnidadOrganizacionalItem(Long iduo);

    @Query(value = "select od.* \n"
            + "from estructura_organizacional.organigrama_detalle as od join estructura_organizacional.unidad_organizacional uo using(iduo)\n"
            + "where not exists (select condicion_laboral.*\n"
            + "                    from estructura_organizacional.organigrama_detalle join rrhh.condicion_laboral using(idorganigramadetalle)\n"
            + "                    where organigrama_detalle.idorganigramadetalle=od.idorganigramadetalle and condicion_laboral.estado is true)	\n"
            + "and od.estado = 'VIGENTE' and od.estado_registro is true and uo.iduo=:iduo and od.item = 'N/C'", nativeQuery = true)
    List<OrganigramaDetalle> findDetalleByUnidadOrganizacionalEventual(Long iduo);

    @Query(value = "select od.* \n"
            + "from estructura_organizacional.organigrama_detalle od \n"
            + "inner join rrhh.condicion_laboral cl on cl.idorganigramadetalle = od.idorganigramadetalle \n"
            + "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal \n"
            + "inner join rrhh.empleado e on e.idpersona = fp.idpersona \n"
            + "where cl.estado \n"
            + "and e.idpersona = :idPersona", nativeQuery = true)
    OrganigramaDetalle findOrganigramaDetalle(Long idPersona);
}
