package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.Embarazo;

public interface IEmbarazoDao extends JpaRepository<Embarazo, Long> {
    
}
