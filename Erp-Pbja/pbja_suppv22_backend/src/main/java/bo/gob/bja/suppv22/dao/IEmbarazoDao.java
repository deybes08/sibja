package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.Embarazo;

public interface IEmbarazoDao extends JpaRepository<Embarazo, Long> {
    
}
