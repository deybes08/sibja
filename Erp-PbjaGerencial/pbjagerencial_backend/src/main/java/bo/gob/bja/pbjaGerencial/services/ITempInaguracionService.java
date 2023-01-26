package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entities.TempInaguracion;

public interface ITempInaguracionService {
    
    public List<TempInaguracion> findAll();

    public TempInaguracion findById(Long id);

    public TempInaguracion save(TempInaguracion tempInaguracion);

    public void delete(Long id);

    public void actulaizaInaguracion(Boolean estado, Long idTempInaguracion);

    public List<TempInaguracion> findByGestionAndEstadoTrue(String gestion);
}
