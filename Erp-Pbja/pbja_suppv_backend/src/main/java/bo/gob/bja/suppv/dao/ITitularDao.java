package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.Titular;

public interface ITitularDao extends JpaRepository<Titular, Long> {

    @Query(value = "select \n"
            + "	* \n"
            + "from \n"
            + "	nucleo_bono.titular t \n"
            + "inner join nucleo.persona p on \n"
            + "	t.idpersona = p.idpersona \n"
            + "where \n"
            + "	p.idpersona = :idPersona \n"
            + "	and t.estado_registro", nativeQuery = true)
    Titular findTitularAssigned(Long idPersona);
}
