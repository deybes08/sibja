package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.TipoHorario;

public interface ITipoHorarioService {
    
    public List<TipoHorario> findAll();

    public TipoHorario findById(Long id);

    public TipoHorario save(TipoHorario tipoHorario);

    public void delete(Long id);
}
