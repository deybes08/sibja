package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesFifth.IclockTransactionFifth;

public interface IIclockTransactionFifthService {
    
    public List<IclockTransactionFifth> listaMarcadosSinVeririvar();

    public IclockTransactionFifth save(IclockTransactionFifth iclockTransactionFifth);
}
