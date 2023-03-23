package bo.gob.bja.suppv22.services;

import java.util.List;
import bo.gob.bja.suppv22.entities.Paquete;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.PaqueteDepartamento;

public interface IPaqueteDepartamentoService {
    
    public List<PaqueteDepartamento> findAll();

    public PaqueteDepartamento findById(Long id);

    public PaqueteDepartamento save(PaqueteDepartamento paqueteDepartamento);

    public void delete(Long id);

    public Page<PaqueteDepartamento> findPaqueteDepartamentos(String descripcion,Pageable pageable); 

    public List<PaqueteDepartamento> findByPaquete(Paquete paquete);

    public List<PaqueteDepartamento> findByDepartamentoIdDepartamento(Long idDepartamento);
    
}