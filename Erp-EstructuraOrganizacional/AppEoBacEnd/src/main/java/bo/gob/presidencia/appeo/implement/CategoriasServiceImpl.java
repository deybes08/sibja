package bo.gob.presidencia.appeo.implement;

import bo.gob.presidencia.appeo.dao.ICategoriasDao;
import bo.gob.presidencia.appeo.entities.Categorias;
import bo.gob.presidencia.appeo.services.ICategoriasService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CategoriasServiceImpl implements ICategoriasService{
    
    @Autowired
    private ICategoriasDao categoriasDao;

    @Override
    @Transactional(readOnly = true)
    public List<Categorias> findByAll() {
        return (List<Categorias>) categoriasDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Categorias findById(Long id) {
        return categoriasDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Categorias save(Categorias categorias) {
        return categoriasDao.save(categorias);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Categorias> findByEstadoRegistro() {
        return categoriasDao.findByEstadoRegistro(true);
    }    

    @Override
    @Transactional(readOnly = true)
    public Page<Categorias> findCategorias(String descripcion, Pageable pageable) {
        return categoriasDao.findCategorias(descripcion, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Categorias> findByEstado(String estado) {
        return (List<Categorias>) categoriasDao.findByEstado(estado);
    }
}
