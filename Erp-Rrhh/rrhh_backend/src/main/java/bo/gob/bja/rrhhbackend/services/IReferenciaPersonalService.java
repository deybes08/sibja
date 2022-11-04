package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.ReferenciaPersonal;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IReferenciaPersonalService {

    public List<ReferenciaPersonal> findAll();

    public ReferenciaPersonal findById(Long id);

    public ReferenciaPersonal save(ReferenciaPersonal referenciaPersonal);

    public void delete(Long id);

    public List<ReferenciaPersonal> findByIdExperienciaLaboral(Long id);

}
