package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesFourth.IclockTransactionFourth;

public interface IIclockTransactionFourthService {
    
    public List<IclockTransactionFourth> listaMarcadosSinVeririvar();

    public IclockTransactionFourth save(IclockTransactionFourth iclockTransactionFourth);
}
