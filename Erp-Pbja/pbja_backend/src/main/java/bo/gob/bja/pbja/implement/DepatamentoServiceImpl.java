package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IDepartamentoDao;
import bo.gob.bja.pbja.entitiesSecondary.Departamento;
import bo.gob.bja.pbja.services.IDepartamentoService;

@Service
public class DepatamentoServiceImpl implements IDepartamentoService {
    
    @Autowired
    private IDepartamentoDao departamentoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Departamento> listDepartamentos(){
        return (List<Departamento>) departamentoDao.listDepartamentos();
    }
}
