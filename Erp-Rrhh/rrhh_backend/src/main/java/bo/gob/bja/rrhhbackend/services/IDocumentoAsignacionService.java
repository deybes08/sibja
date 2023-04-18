package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Medico;

public interface IDocumentoAsignacionService {
    
    public List<DocumentoAsignacion> findAll();

    public DocumentoAsignacion findById(Long id);

    public DocumentoAsignacion save(DocumentoAsignacion asignacionCentroSalud);

    public void delete(Long id);

    public Page<DocumentoAsignacion> findAsignacionByMemorandum(Long idPersona,
    String nroDocumentoAsignacion, Pageable pageable);

    public DocumentoAsignacion findByActivoTrueAndMedico(Medico medico);
    
    public List<DocumentoAsignacion> bajaCentrosSalud(Long idDocumentoAsignacion);

    public DocumentoAsignacion findByMemorandumIdMemorandumAndActivoTrue(Long idMemorandum);

    public DocumentoAsignacion findByMemorandumIdMemorandum(Long idMemorandum);

    public DocumentoAsignacion findUltimoDocumentoAsignacion(Long idMemorandum);
}
