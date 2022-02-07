package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.LimitePermitido;

public interface ILimitePermitidoService {

    public List<LimitePermitido> findAll();

    public LimitePermitido findById(Long id);

    public LimitePermitido save(LimitePermitido limitePermitido);

    public void delete(Long id);
}