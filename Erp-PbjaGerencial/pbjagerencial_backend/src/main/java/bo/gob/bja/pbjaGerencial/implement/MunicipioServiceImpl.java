package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IMunicipioDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Municipio;
import bo.gob.bja.pbjaGerencial.services.IMunicipioService;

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
