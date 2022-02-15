package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.DetalleHora;

public interface IDetalleHoraService {
    
    public List<DetalleHora> findAll();

    public DetalleHora findById(Long id);

    public DetalleHora save(DetalleHora detalleHora);

    public void delete(Long id);
}
