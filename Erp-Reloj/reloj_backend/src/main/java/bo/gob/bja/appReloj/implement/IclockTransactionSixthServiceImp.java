package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoSixth.IIclockTransactionSixthDao;
import bo.gob.bja.appReloj.entitiesSixth.IclockTransactionSixth;
import bo.gob.bja.appReloj.services.IIclockTransactionSixthService;

@Service
public class IclockTransactionSixthServiceImp implements IIclockTransactionSixthService{
    
    @Autowired
    private IIclockTransactionSixthDao iclockTransactionSixthDao;

    @Override
    public List<IclockTransactionSixth> listaMarcadosSinVeririvar() {
        return iclockTransactionSixthDao.listaMarcadosSinVeririvar();
    }

    @Override
    public IclockTransactionSixth save(IclockTransactionSixth iclockTransactionSixth) {
        return iclockTransactionSixthDao.save(iclockTransactionSixth);
    }
}
