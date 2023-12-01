package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IDepartamentoDao;
import bo.gob.bja.suppv.entities.Departamento;
import bo.gob.bja.suppv.services.IDepartamentoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartamentoServiceImpl implements IDepartamentoService {

    @Autowired
    private IDepartamentoDao departamentoDao;

    @Override
    public Departamento findById(Long id) {
        return departamentoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Departamento> departamentosAsignados(Long idusuario) {
        return (List<Departamento>) departamentoDao.departamentosAsignados(idusuario);
    }

    @Override
    @Transactional(readOnly = true)
    public Departamento departamentosBaseTrabajo(Long idusuario) {
        return departamentoDao.departamentosBaseTrabajo(idusuario);
    }

}
