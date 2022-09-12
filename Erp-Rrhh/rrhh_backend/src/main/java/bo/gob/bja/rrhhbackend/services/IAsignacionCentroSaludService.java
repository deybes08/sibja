package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.Medico;

public interface IAsignacionCentroSaludService {
    
    public List<AsignacionCentroSalud> findAll();

    public AsignacionCentroSalud findById(Long id);

    public AsignacionCentroSalud save(AsignacionCentroSalud asignacionCentroSalud);

    public void delete(Long id);

    public Page<AsignacionCentroSalud> findAsignacionByMemorandum(Long idPersona,
    String nroDocumentoAsignacion, Pageable pageable);

    public AsignacionCentroSalud findByActivoTrueAndMedico(Medico medico);
}
