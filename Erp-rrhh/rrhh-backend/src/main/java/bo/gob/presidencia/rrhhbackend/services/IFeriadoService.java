package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.Feriado;

public interface IFeriadoService {
    
    public List<Feriado> findAll();

    public Feriado findById(Long id);

    public Feriado save(Feriado feriado);

    public void delete(Long id);
}
