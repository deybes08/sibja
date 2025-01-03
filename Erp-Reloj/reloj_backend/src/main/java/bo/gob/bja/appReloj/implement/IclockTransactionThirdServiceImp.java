package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoThird.IIclockTransactionThirdDao;
import bo.gob.bja.appReloj.entitiesThird.IclockTransactionThird;
import bo.gob.bja.appReloj.services.IIclockTransactionThirdService;

@Service
public class IclockTransactionThirdServiceImp implements IIclockTransactionThirdService{
    
    @Autowired
    private IIclockTransactionThirdDao iclockTransactionThirdDao;

    @Override
    public List<IclockTransactionThird> listaMarcadosSinVeririvar() {
        return iclockTransactionThirdDao.listaMarcadosSinVeririvar();
    }

    @Override
    public IclockTransactionThird save(IclockTransactionThird iclockTransactionThird) {
        return iclockTransactionThirdDao.save(iclockTransactionThird);
    }
}
