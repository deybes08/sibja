package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IMunicipioDao;
import bo.gob.bja.pbja.entitiesSecondary.Municipio;
import bo.gob.bja.pbja.services.IMunicipioService;

@Service
public class MunicipioServiceImpl implements IMunicipioService{
    
    @Autowired
    private IMunicipioDao municipioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Municipio> listMunicipiosByProvincia(Long IdProvincia){
        return (List<Municipio>) municipioDao.listMunicipiosByProvincia(IdProvincia);
    }
}
