package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.PersonaDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPersonaDTODao extends JpaRepository<PersonaDTO, Long> {

    @Query(value = "select p.idpersona, p.nombres, p.primer_apellido, p.segundo_apellido, p.nro_documento, p.tercer_apellido, p.complemento, p.extension \n"
            + "from nucleo.persona p \n"
            + "where p.idpersona = :id limit 1", nativeQuery = true)
    PersonaDTO getPersona(Long id);
    
    @Query(
            value = "select p.idpersona, p.nombres, p.primer_apellido, p.segundo_apellido, p.nro_documento, p.tercer_apellido, p.complemento, p.extension \n"
            + "from subsidio.subsidio s \n"
            + "join subsidio.asignacion_titular_suppv ats using(id_subsidio)\n"
            + "join nucleo_bono.titular t using(id_titular)\n"
            + "join nucleo.persona p on t.idpersona = p.idpersona \n"
            + "where s.id_subsidio = :id and ats.estado_registro and s.estado_registro and ats.estado limit 1",
            nativeQuery = true)
    PersonaDTO getTitularSubsidio(Long id);
}
