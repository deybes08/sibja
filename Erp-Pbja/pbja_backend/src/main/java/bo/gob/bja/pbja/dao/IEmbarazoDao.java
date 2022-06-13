package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Embarazo;

public interface IEmbarazoDao extends JpaRepository<Embarazo, Long> {
    
}
