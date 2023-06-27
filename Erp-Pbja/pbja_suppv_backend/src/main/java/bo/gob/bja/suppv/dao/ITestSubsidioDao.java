package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.TestSubsidio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ITestSubsidioDao extends JpaRepository<TestSubsidio, Long> {

    @Query(
            value = "select s.* \n"
            + "from subsidio.test_subsidio s  \n"
            + "order by cast(numero_formulario_suppv as integer) desc\n"
            + "limit 1",
            nativeQuery = true)
    TestSubsidio getNroUltimoFormulario();
}
