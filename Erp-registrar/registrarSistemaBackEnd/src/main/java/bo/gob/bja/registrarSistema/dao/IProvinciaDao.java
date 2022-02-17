package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IProvinciaDao extends JpaRepository<Provincia, Long>{
    
    Page<Provincia> findByDescripcionAndDepartamentoOrderByDescripcionDesc(String descripcion, Departamento departamento, Pageable pageable);
}
