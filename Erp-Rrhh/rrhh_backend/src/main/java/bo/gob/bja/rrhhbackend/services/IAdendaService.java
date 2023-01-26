package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Adenda;
import bo.gob.bja.rrhhbackend.entities.Contrato;

public interface IAdendaService {
    
    public List<Adenda> findAll();

    public Adenda findById(Long id);

    public Adenda save(Adenda adenda);

    public void delete(Long id);

    public Adenda findByEstadoTrue();

    public List<Adenda> findByContrato(Contrato contrato);

    public List<Adenda> findByContratoAndEstadoTrue(Contrato contrato);
}
