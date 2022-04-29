package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IProvinciaService {
    
    public List<Provincia> findAll();

    public Provincia findById(Long id);

    public Provincia save(Provincia provincia);

    public void delete(Long id);

    public Page<Provincia> findByDescripcionAndDepartamento(String descripcion, Departamento departamento, Pageable pageable);

    public List<Provincia> findByDepartamentoAndEstadoTrue(Departamento departamento);
}
