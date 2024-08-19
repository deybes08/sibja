package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;

public interface IAsignacionTitularSuppvDao extends JpaRepository<AsignacionTitularSuppv, Long> {

        @Query(value = "select \n"
                        + "    ats.* \n"
                        + "from \n"
                        + "    subsidio.asignacion_titular_suppv ats \n"
                        + "join subsidio.subsidio s \n"
                        + "            using(id_subsidio) \n"
                        + "where \n"
                        + "    id_subsidio = :id \n"
                        + "    and ats.estado_registro \n"
                        + "    and s.estado_registro \n"
                        + "    and ats.estado", nativeQuery = true)
        AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);

        @Query(value = "select \n"
                        + "	* \n"
                        + "from \n"
                        + "	subsidio.asignacion_titular_suppv ats \n"
                        + "where \n"
                        + "	estado_registro  \n"
                        + "	and estado = false\n"
                        + "	and id_subsidio = :id \n"
                        + "group by \n"
                        + "	ats.id_asignacion_titular_suppv, \n"
                        + "	ats.id_subsidio, \n"
                        + "	ats.id_titular, \n"
                        + "	ats.estado_registro", nativeQuery = true)
        List<AsignacionTitularSuppv> listarAnterioresTitulares(Long id);

        @Query(value = "select \n"
                        + "	ats.* \n"
                        + "from \n"
                        + "	subsidio.asignacion_titular_suppv ats \n"
                        + "inner join nucleo_bono.titular t on \n"
                        + "	t.id_titular = ats.id_titular \n"
                        + "inner join nucleo.persona p on \n"
                        + "	p.idpersona = t.idpersona \n"
                        + "inner join subsidio.subsidio s on \n"
                        + "	s.id_subsidio = ats.id_subsidio \n"
                        + "where \n"
                        + "	p.idpersona = :idPersona \n"
                        + "	and ats.id_subsidio = :idSubsidio \n"
                        + "	and ats.estado", nativeQuery = true)
        AsignacionTitularSuppv findTitularAsignadoRegistrado(Long idPersona, Long idSubsidio);

        @Query(value = "select \n"
                        + "	ats.*, concat(p.nro_documento, p.complemento) \n"
                        + "from \n"
                        + "	subsidio.asignacion_titular_suppv ats \n"
                        + "inner join nucleo_bono.titular t on \n"
                        + "	t.id_titular = ats.id_titular \n"
                        + "inner join nucleo.persona p on \n"
                        + "	p.idpersona = t.idpersona \n"
                        + "inner join subsidio.subsidio s on \n"
                        + "	s.id_subsidio = ats.id_subsidio \n"
                        + "where \n"
                        + "	concat(p.nro_documento, p.complemento) = :nroDocumento \n"
                        + "	and ats.id_subsidio = :idSubsidio \n"
                        + "	and ats.estado", nativeQuery = true)
        AsignacionTitularSuppv findNuevaTitularAsignadoRegistrado(String nroDocumento, Long idSubsidio);
}
