package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.rrhhbackend.entities.Contrato;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.entities.TipoContrato;

public interface IContratoService {
    
    public List<Contrato> findAll();

    public Contrato findById(Long id);

    public Contrato save(Contrato contrato);

    public void delete(Long id);

    public Page<Contrato> findByTipoContratoAndFilePersonal(TipoContrato tipoContrato, FilePersonal filePersonal, Pageable pageable);
}
