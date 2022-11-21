package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IProvinciaDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Provincia;
import bo.gob.bja.pbjaGerencial.services.IProvinciaService;

@Service
public class ProvinciaServiceImpl implements IProvinciaService{
 
    @Autowired
    private IProvinciaDao provinciaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Provincia> listProvinciasByDepartamento(String codigoDepartamento){
        return (List<Provincia>) provinciaDao.listProvinciasByDepartamento(codigoDepartamento);
    }
}
