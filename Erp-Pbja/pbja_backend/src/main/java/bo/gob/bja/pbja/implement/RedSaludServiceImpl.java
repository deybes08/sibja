package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IRedSaludDao;
import bo.gob.bja.pbja.entitiesSecondary.RedSalud;
import bo.gob.bja.pbja.services.IRedSaludService;

@Service
public class RedSaludServiceImpl implements IRedSaludService{
    
    @Autowired
    private IRedSaludDao redSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<RedSalud> listRedSaludByDepartamento(Long IdDepartamento){
        return (List<RedSalud>) redSaludDao.listRedSaludByDepartamento(IdDepartamento);
    }
}
