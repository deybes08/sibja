package bo.gob.bja.pbja.dao;

import java.sql.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoDao extends JpaRepository<PaqueteHabilitado, Long> {

    public List<Paquete> findByPaquete(Paquete paquete);

    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio);

    @Query(value = "select * \n"
            + "from subsidio.paquete_habilitado ph inner join subsidio.control_subsidio cs \n"
            + "on ph.idcontrolsubsidio = cs.id_control_subsidio inner join subsidio.subsidio s \n"
            + "on cs.idsubsidio = s.id_subsidio inner join nucleo_bono.embarazo e \n"
            + "on s.idinscripcion = e.id_inscripcion inner join nucleo_bono.beneficiario_condicion bc \n"
            + "on e.id_beneficiario_condicion = bc.id_beneficiario_condicion inner join nucleo_bono.beneficiario b \n"
            + "on bc.idpersona = b.idpersona \n"
            + "where bc.idpersona = :idBeneficiario", nativeQuery = true)
    public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario);

    @Query(value = "select ph.id_paquete_habilitado as nro_ticket, p.nro_documento as nro_celuda, p.complemento, p.extension, p.nombres, \n"
            + "p.primer_apellido, p.segundo_apellido, p.fecha_nacimiento, cs.fecha_control as fecha_control_medico, ph.numero_paquete as nro_paquete, \n"
            + "titular.nro_documento as ci_titular, titular.fecha_nacimiento as fecha_nacimiento_titular, \n"
            + "concat(titular.nombres, ' ', titular.primer_apellido, ' ', titular.segundo_apellido) as nombre_completo_titular \n"
            + "from nucleo_bono.beneficiario b \n"
            + "inner join nucleo.persona p on p.idpersona = b.idpersona \n"
            + "inner join nucleo_bono.beneficiario_condicion bc on bc.idpersona = b.idpersona \n"
            + "inner join nucleo_bono.embarazo e on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
            + "inner join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
            + "inner join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio \n"
            + "inner join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio \n"
            + "inner join ( \n"
            + "   select s.id_subsidio , p.nro_documento ,p.fecha_nacimiento ,p.primer_apellido, p.nombres, \n"
            + "   p.segundo_apellido \n"
            + "   from nucleo_bono.titular t \n"
            + "   inner join nucleo.persona p on p.idpersona = t.idpersona \n"
            + "   inner join subsidio.asignacion_titular_suppv ats on ats.id_titular  = t.id_titular \n"
            + "   inner join subsidio.subsidio s on s.id_subsidio = ats.id_subsidio \n"
            + "   where ats.estado = true \n"
            + ") titular on titular.id_subsidio= s.id_subsidio \n"
            + "where concat(p.nro_documento, p.complemento) = :nroDocumento and p.fecha_nacimiento = :fechaNacimiento \n"
            + "and ph.numero_formulario_suppv != '' and s.estado = true", nativeQuery = true)
    public List<Object[]> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento);
}
