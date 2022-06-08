package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Gestion;
import bo.gob.bja.rrhhbackend.entities.VerificacionRequisito;

public interface IVerificacionRequisitoService {
    
    public List<VerificacionRequisito> findAll();

    public VerificacionRequisito findById(Long id);

    public VerificacionRequisito save(VerificacionRequisito verificacionRequisito);

    public void delete(Long id);

    public Page<VerificacionRequisito> findByFilePersonalAndGestion(FilePersonal filePersonal, Gestion gestion, Pageable page);

    public List<VerificacionRequisito> findByFilePersonalAndGestion(FilePersonal filePersonal, Gestion gestion);
}
