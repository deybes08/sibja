package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Adenda;
import bo.gob.bja.rrhhbackend.entities.Contrato;

public interface IAdendaDao extends JpaRepository<Adenda, Long> {
    
    Adenda findByEstadoTrue();

    List<Adenda> findByContrato(Contrato contrato);

    List<Adenda> findByContratoAndEstadoTrue(Contrato contrato);
}
