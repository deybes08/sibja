package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ICursoDao;
import bo.gob.bja.rrhhbackend.entities.Curso;
import bo.gob.bja.rrhhbackend.services.ICursoService;

@Service
public class ICursoServiceImpl implements ICursoService{
    
    @Autowired
    private ICursoDao cursoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Curso> findAll(){
        return (List<Curso>) cursoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Curso findById(Long id) {
        return cursoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Curso save(Curso curso) {
        return cursoDao.save(curso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        cursoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Curso> findByCursoAndFilePersonal(String tematica, Long idFilePersonal, Pageable pageable) {
        return cursoDao.findByCursoAndFilePersonal(tematica, idFilePersonal, pageable);
    }

    @Override
    public List<Curso> findByIdPersona(Long idPersona) {
        return cursoDao.findByIdPersona(idPersona);
    }
}
