package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IProvinciaDao;
import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.services.IProvinciaService;

@Service
public class ProvinciaServiceImpl implements IProvinciaService{
    
    @Autowired
    private IProvinciaDao provinciaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Provincia> findAll(){
        return (List<Provincia>) provinciaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Provincia findById(Long id) {
        return provinciaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Provincia save(Provincia provincia) {
        return provinciaDao.save(provincia);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        provinciaDao.deleteById(id);
    }

    @Override
    public Page<Provincia> findByDescripcionAndDepartamento(String descripcion,
            Departamento departamento, Pageable pageable) {
                
        return provinciaDao.findByDescripcionAndDepartamentoOrderByDescripcionDesc(descripcion, departamento, pageable);
    }

    @Override
    public List<Provincia> findByDepartamentoAndEstadoTrue(Departamento departamento) {
        return provinciaDao.findByDepartamentoAndEstadoTrue(departamento);
    }
}
