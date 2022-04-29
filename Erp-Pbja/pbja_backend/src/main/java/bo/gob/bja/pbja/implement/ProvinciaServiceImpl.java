package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IProvinciaDao;
import bo.gob.bja.pbja.entitiesSecondary.Provincia;
import bo.gob.bja.pbja.services.IProvinciaService;

@Service
public class ProvinciaServiceImpl implements IProvinciaService{
 
    @Autowired
    private IProvinciaDao provinciaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Provincia> listProvinciasByDepartamento(Long IdDepartamento){
        return (List<Provincia>) provinciaDao.listProvinciasByDepartamento(IdDepartamento);
    }
}
