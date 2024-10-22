package bo.gob.bja.appReloj.daoFourth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesFourth.IclockTransactionFourth;

public interface IIclockTransactionFourthDao extends JpaRepository<IclockTransactionFourth, Long>{
    
    @Query(value = "select * \n"
            + "from public.iclock_transaction ic \n"
            + "where ic.verificado = false", nativeQuery = true)
    public List<IclockTransactionFourth> listaMarcadosSinVeririvar();
}
