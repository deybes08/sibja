package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.entities.TestSubsidio;
import bo.gob.bja.suppv.services.ITestSubsidioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import bo.gob.bja.suppv.dao.ITestSubsidioDao;

@Service
public class TestSubsidioServiceImpl implements ITestSubsidioService {

    @Autowired
    private ITestSubsidioDao testSubsidioDao;

    @Override
    @Transactional
    public TestSubsidio save(TestSubsidio testSubsidio) {
        return testSubsidioDao.save(testSubsidio);
    }

    @Override
    public TestSubsidio getNroUltimoFormulario() {
       return testSubsidioDao.getNroUltimoFormulario();
    }
}
