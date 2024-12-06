package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.DetalleHora;

public interface IDetalleHoraService {
    
    public List<DetalleHora> findAll();

    public DetalleHora findById(Long id);

    public DetalleHora save(DetalleHora detalleHora);

    public void delete(Long id);

    public List<DetalleHora> findByHoraIngresoIdHorarioIngreso(Long idHoraIngreso);
}
