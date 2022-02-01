package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.Archivado;

public interface IArchivadoService {
    
    public List<Archivado> findAll();

    public Archivado findById(Long id);

    public Archivado save(Archivado archivado);

    public void delete(Long id);
}
