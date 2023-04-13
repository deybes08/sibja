package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Embarazo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IEmbarazoDao extends JpaRepository<Embarazo, Long> {

    @Query(
            value = "select e.*\n"
            + "from nucleo_bono.embarazo e \n"
            + "join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
            + "where bc.idpersona = :idPersona",
            nativeQuery = true)
    List<Embarazo> findEmbarazoByIdPersona(Long idPersona);
}
