package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.PaqueteMigrado;

public interface IPaqueteMigradoDao  extends JpaRepository<PaqueteMigrado, Long> {

    PaqueteMigrado findByControlSubsidioIdControlSubsidio(Long id);
}
