package bo.gob.pbja.subsidio.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.pbja.subsidio.entities.ConvenioSedem;

public interface IConvenioSedemDao extends JpaRepository<ConvenioSedem, Long> {
    
}
