package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Infraestructura;

public interface IInfraestructuraService {

    public List<Infraestructura> findAll();

    public Infraestructura findById(Long id);

    public Infraestructura save(Infraestructura infraestructura);

    public void delete(Long id);

    public List<Infraestructura> findByEstadoTrue();

    public List<Infraestructura> findAllMedicos(String usuario);
}
