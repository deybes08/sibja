package bo.gob.bja.appReloj.daoSixth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSixth.IclockTransactionSixth;

public interface IIclockTransactionSixthDao extends JpaRepository<IclockTransactionSixth, Long>{
    
    @Query(value = "select * \n"
            + "from public.iclock_transaction ic \n"
            + "where ic.verificado = false", nativeQuery = true)
    public List<IclockTransactionSixth> listaMarcadosSinVeririvar();
}
