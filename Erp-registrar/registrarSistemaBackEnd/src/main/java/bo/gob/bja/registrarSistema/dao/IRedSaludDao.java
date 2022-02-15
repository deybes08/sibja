package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludDao extends JpaRepository<RedSalud, Long>{
    
}
