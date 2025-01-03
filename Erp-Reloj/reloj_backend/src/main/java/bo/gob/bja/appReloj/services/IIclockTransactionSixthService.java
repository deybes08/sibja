package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSixth.IclockTransactionSixth;

public interface IIclockTransactionSixthService {
    
    public List<IclockTransactionSixth> listaMarcadosSinVeririvar();

    public IclockTransactionSixth save(IclockTransactionSixth iclockTransactionSixth);
}
