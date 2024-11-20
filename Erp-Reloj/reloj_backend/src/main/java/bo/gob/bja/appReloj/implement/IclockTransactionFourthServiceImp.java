package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.appReloj.daoFourth.IIclockTransactionFourthDao;
import bo.gob.bja.appReloj.entitiesFourth.IclockTransactionFourth;
import bo.gob.bja.appReloj.services.IIclockTransactionFourthService;

@Service
public class IclockTransactionFourthServiceImp implements IIclockTransactionFourthService{
    
    @Autowired
    private IIclockTransactionFourthDao iclockTransactionFourthDao;

    @Override
    public List<IclockTransactionFourth> listaMarcadosSinVeririvar() {
        return iclockTransactionFourthDao.listaMarcadosSinVeririvar();
    }

    @Override
    public IclockTransactionFourth save(IclockTransactionFourth iclockTransactionFourth) {
        return iclockTransactionFourthDao.save(iclockTransactionFourth);
    }
}
