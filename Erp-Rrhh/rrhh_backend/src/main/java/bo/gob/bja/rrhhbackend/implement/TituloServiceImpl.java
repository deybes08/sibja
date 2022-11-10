package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ITituloDao;
import bo.gob.bja.rrhhbackend.entities.Titulo;
import bo.gob.bja.rrhhbackend.services.ITituloService;

@Service
public class TituloServiceImpl implements ITituloService{
    
    @Autowired
    private ITituloDao tituloDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Titulo> findAll(){
        return (List<Titulo>) tituloDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Titulo findById(Long id) {
        return tituloDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Titulo save(Titulo titulo) {
        return tituloDao.save(titulo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tituloDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Titulo> findByTituloAndFilePersonal(String titulo, Long idFilePersonal, Pageable pageable) {
        return tituloDao.findByTituloAndFilePersonal(titulo, idFilePersonal, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Titulo> findByIdPersona(Long idFilePersonal) {
        return tituloDao.findByIdPersona(idFilePersonal);
    }


}
