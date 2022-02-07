package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.DetalleHora;

public interface IDetalleHoraService {
    
    public List<DetalleHora> findAll();

    public DetalleHora findById(Long id);

    public DetalleHora save(DetalleHora detalleHora);

    public void delete(Long id);
}
