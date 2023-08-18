package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Calculo;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICalculoService {

    public List<Calculo> findAll();

    public Calculo findById(Long id);

    public Calculo save(Calculo calculo);

    public void delete(Long id);

    public Page<Calculo> findCalculos(String fum, Pageable pageable, String usuario);

}
