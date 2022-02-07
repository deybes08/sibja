package bo.gob.presidencia.appeo.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.appeo.entities.DetalleEscalaSalarial;
import bo.gob.presidencia.appeo.entities.EscalaSalarial;

public interface IDetalleEscalaSalarialService {
    
    public List<DetalleEscalaSalarial> findByAll();
    
    public DetalleEscalaSalarial findById(Long id);
    
    public DetalleEscalaSalarial save(DetalleEscalaSalarial detalleEscalaSalarial);

    public Page<DetalleEscalaSalarial> findByEscalaSalarial(EscalaSalarial escalaSalarial, Pageable pageable); 

    public List<DetalleEscalaSalarial> findByDetalleEscalaSalarialDisponible(Long idEscalaSalarial);
}
