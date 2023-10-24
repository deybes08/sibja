package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import java.util.List;

public interface IEntregaPaqueteService {

    public EntregaPaquete save(EntregaPaquete entregaPaquete);

    public EntregaPaquete findByIdPaqueteHabilitado(Long idPaqueteHabilitado);

    public List<EntregaPaquete> verificarPaquete(Long idPaqueteHabilitado);

    public List<EntregaPaquete> verificarTiempoEntregaPaquete(Long idPaqueteHabilitado);
}
