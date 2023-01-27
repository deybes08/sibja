package bo.gob.bja.rrhhbackend.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;

public interface IContratoService {
    
    public List<Contrato> findAll();

    public Contrato findById(Long id);

    public Contrato save(Contrato contrato);

    public void delete(Long id);

    public Page<Contrato> findByTipoContratoAndFilePersonal(TipoContrato tipoContrato, FilePersonal filePersonal, Pageable pageable);

    public List<Contrato> findByRutaRespladoIsNullAndFilePersonal(FilePersonal filePersonal);

    public void actulaizarFechaVigencia(LocalDate fechaFin, Long idCondicionLaboral);

    public Contrato findByEstadoTrue();

    public List<Contrato> findByIdCondicionLaboralAndEstadoTrue(Long idCondidcionLaboral);
}
