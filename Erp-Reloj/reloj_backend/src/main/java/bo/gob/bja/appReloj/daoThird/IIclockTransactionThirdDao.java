package bo.gob.bja.appReloj.daoThird;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesThird.IclockTransactionThird;

public interface IIclockTransactionThirdDao extends JpaRepository<IclockTransactionThird, Long> {

    @Query(value = "select * \n"
            + "from public.iclock_transaction ic \n"
            + "where ic.verificado = false", nativeQuery = true)
    public List<IclockTransactionThird> listaMarcadosSinVeririvar();
}
