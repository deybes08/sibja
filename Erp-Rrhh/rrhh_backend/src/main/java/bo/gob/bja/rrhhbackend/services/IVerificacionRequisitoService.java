package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.VerificacionRequisito;

public interface IVerificacionRequisitoService {
    
    public List<VerificacionRequisito> findAll();

    public VerificacionRequisito findById(Long id);

    public VerificacionRequisito save(VerificacionRequisito verificacionRequisito);

    public void delete(Long id);
}
