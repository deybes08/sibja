package bo.gob.bja.appReloj.daoFifth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesFifth.IclockTransactionFifth;

public interface IIclockTransactionFifthDao extends JpaRepository<IclockTransactionFifth, Long> {
    
    @Query(value = "select * \n"
            + "from public.iclock_transaction ic \n"
            + "where ic.verificado = false", nativeQuery = true)
    public List<IclockTransactionFifth> listaMarcadosSinVeririvar();
}
