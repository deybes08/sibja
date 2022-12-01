package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IRedSaludDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.RedSalud;
import bo.gob.bja.pbjaGerencial.services.IRedSaludService;

@Service
public class RedSaludServiceImpl implements IRedSaludService{
    
    @Autowired
    private IRedSaludDao redSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<RedSalud> listRedSaludByDepartamento(String codigoDepartamento){
        return (List<RedSalud>) redSaludDao.listRedSaludByDepartamento(codigoDepartamento);
    }
}
