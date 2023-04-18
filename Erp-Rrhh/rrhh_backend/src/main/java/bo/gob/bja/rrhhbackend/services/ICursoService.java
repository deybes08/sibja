package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Curso;

public interface ICursoService {
    
    public List<Curso> findAll();

    public Curso findById(Long id);

    public Curso save(Curso curso);

    public void delete(Long id);

    public Page<Curso> findByCursoAndFilePersonal(String tematica, Long idFilePersonal, Pageable pageable);

    public List<Curso> findByIdPersona(Long idPersona);
}
