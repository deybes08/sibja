package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.Paquete;

public interface IPaqueteService {
    public List<Paquete> findAll();

    public Paquete findById(Long id);

    public Paquete save(Paquete paquete);

    public void delete(Long id); 

    public Page<Paquete> findPaquetes(String descripcion,Pageable pageable); 

    public List<Paquete> findPaqueteByBeneficiario(Long idPersona);
}
