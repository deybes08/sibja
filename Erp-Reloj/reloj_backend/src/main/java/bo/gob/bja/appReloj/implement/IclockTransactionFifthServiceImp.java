package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoFifth.IIclockTransactionFifthDao;
import bo.gob.bja.appReloj.entitiesFifth.IclockTransactionFifth;
import bo.gob.bja.appReloj.services.IIclockTransactionFifthService;

@Service
public class IclockTransactionFifthServiceImp implements IIclockTransactionFifthService{
    
    @Autowired
    private IIclockTransactionFifthDao iclockTransactionFifthDao;

    @Override
    public List<IclockTransactionFifth> listaMarcadosSinVeririvar() {
        return iclockTransactionFifthDao.listaMarcadosSinVeririvar();
    }

    @Override
    public IclockTransactionFifth save(IclockTransactionFifth iclockTransactionFifth) {
        return iclockTransactionFifthDao.save(iclockTransactionFifth);
    }
}
