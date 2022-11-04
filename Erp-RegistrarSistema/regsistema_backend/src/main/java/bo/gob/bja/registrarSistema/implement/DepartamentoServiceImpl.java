package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IDepartamentoDao;
import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.services.IDepartamentoService;

@Service
public class DepartamentoServiceImpl implements IDepartamentoService {

    @Autowired
    private IDepartamentoDao departamentoDao;

    @Override
    @Transactional(readOnly = true)
    public List<Departamento> findAll() {
        return (List<Departamento>) departamentoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Departamento findById(Long id) {
        return departamentoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Departamento save(Departamento departamento) {
        return departamentoDao.save(departamento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        departamentoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Departamento> findByDepartamentos(String buscarDepartamento) {
        return (List<Departamento>) departamentoDao.findByDepartamentos(buscarDepartamento);
    }

    @Override
    public List<Departamento> findByEstadoTrue() {
        return departamentoDao.findByEstadoTrue();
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

    @Override
    public List<Departamento> departamentoSinAsignar(Long idusuario) {
        return departamentoDao.departamentoSinAsignar(idusuario);
    }

    @Override
    public List<Departamento> departamentoInfraestructura(Long id) {
        return departamentoDao.departamentoInfraestructura(id);
    }
    
    
}
