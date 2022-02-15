package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.Departamento;

public interface IDepartamentoDao extends JpaRepository<Departamento, Long>{
    
}
