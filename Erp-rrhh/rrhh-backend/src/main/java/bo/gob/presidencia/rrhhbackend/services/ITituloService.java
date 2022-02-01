package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.rrhhbackend.entities.Titulo;

public interface ITituloService {
    
    public List<Titulo> findAll();

    public Titulo findById(Long id);

    public Titulo save(Titulo titulo);

    public void delete(Long id);

    public Page<Titulo> findByTituloAndFilePersonal(String titulo, Long idFilePersonal, Pageable pageable);
}
