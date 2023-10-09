package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IDepartamentoDao;
import bo.gob.bja.servicios.entities.Departamento;
import bo.gob.bja.servicios.services.IDepartamentoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartamentoServiceImpl implements IDepartamentoService {

    @Autowired
    private IDepartamentoDao departamentoDao;

    @Override
    public List<Departamento> findAll() {
        return departamentoDao.findAll();
    }

}
