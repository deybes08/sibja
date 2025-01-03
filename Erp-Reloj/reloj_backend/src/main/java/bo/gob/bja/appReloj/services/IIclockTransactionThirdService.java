package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesThird.IclockTransactionThird;

public interface IIclockTransactionThirdService {
    
    public List<IclockTransactionThird> listaMarcadosSinVeririvar();

    public IclockTransactionThird save(IclockTransactionThird iclockTransactionThird);
}
