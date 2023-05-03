package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPersonaDao extends JpaRepository<Persona, Long> {

    @Query(
            value = "select p.*, 0 as clazz_, 0 as codigo_unico_migrado, false as defuncion, \n"
            + "0 as id_beneficiario_migrado, 23 as id_pais, false as pioc, '' as tipo_migrado \n"
            + "from subsidio.subsidio s \n"
            + "join subsidio.asignacion_titular_suppv ats using(id_subsidio)\n"
            + "join nucleo_bono.titular t using(id_titular)\n"
            + "join nucleo.persona p on t.idpersona = p.idpersona \n"
            + "where s.id_subsidio = :id and ats.estado",
            nativeQuery = true)
    Persona getTitularSubsidio(Long id);

    @Query(
            value = "select p.*, 0 as clazz_\n"
            + "from nucleo.persona p \n"
            + "where p.idpersona = :id limit 1",
            nativeQuery = true)
    Persona findPersona(Long id);
}
