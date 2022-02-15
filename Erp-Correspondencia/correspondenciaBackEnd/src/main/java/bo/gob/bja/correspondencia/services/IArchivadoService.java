package bo.gob.bja.correspondencia.services;

import java.util.List;

import bo.gob.bja.correspondencia.entities.Archivado;

public interface IArchivadoService {
    
    public List<Archivado> findAll();

    public Archivado findById(Long id);

    public Archivado save(Archivado archivado);

    public void delete(Long id);
}
