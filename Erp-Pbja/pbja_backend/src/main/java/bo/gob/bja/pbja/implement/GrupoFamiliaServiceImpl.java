package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IGrupoFamiliaDao;
import bo.gob.bja.pbja.entities.GrupoFamilia;
import bo.gob.bja.pbja.services.IGrupoFamiliaService;

@Service
public class GrupoFamiliaServiceImpl implements IGrupoFamiliaService {
    
    @Autowired
    private IGrupoFamiliaDao grupoFamiliaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<GrupoFamilia> findAll(){
        return (List<GrupoFamilia>) grupoFamiliaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public GrupoFamilia findById(Long id) {
        return grupoFamiliaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public GrupoFamilia save(GrupoFamilia grupoFamilia) {
        return grupoFamiliaDao.save(grupoFamilia);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        grupoFamiliaDao.deleteById(id);
    }
}
