package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IDocumentoAsignacionDao;
import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.services.IDocumentoAsignacionService;

@Service
public class DocumentoAsignacionServiceImpl implements IDocumentoAsignacionService {

    @Autowired
    private IDocumentoAsignacionDao documentoAsignacionDao;

    @Override
    @Transactional(readOnly = true)
    public List<DocumentoAsignacion> findAll() {
        return (List<DocumentoAsignacion>) documentoAsignacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DocumentoAsignacion findById(Long id) {
        return documentoAsignacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DocumentoAsignacion save(DocumentoAsignacion asignacionCentroSalud) {
        return documentoAsignacionDao.save(asignacionCentroSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        documentoAsignacionDao.deleteById(id);
    }

    @Override
    public Page<DocumentoAsignacion> findAsignacionByMemorandum(Long idPersona,
            String nroDocumentoAsignacion, Pageable pageable) {
        return documentoAsignacionDao.findAsignacionByMemorandum(idPersona, nroDocumentoAsignacion, pageable);
    }

    @Override
    public DocumentoAsignacion findByActivoTrueAndMedico(Medico medico) {
        return documentoAsignacionDao.findByActivoTrueAndMedico(medico);
    }

    @Override
    public List<DocumentoAsignacion> bajaCentrosSalud(Long idDocumentoAsignacion) {
        return documentoAsignacionDao.bajaCentrosSalud(idDocumentoAsignacion);
    }

    @Override
    public DocumentoAsignacion findByMemorandumIdMemorandumAndActivoTrue(Long idMemorandum) {
        return documentoAsignacionDao.findByMemorandumIdMemorandumAndActivoTrue(idMemorandum);
    }

    @Override
    public DocumentoAsignacion findByMemorandumIdMemorandum(Long idMemorandum) {
        return documentoAsignacionDao.findByMemorandumIdMemorandum(idMemorandum);
    }

    @Override
    public DocumentoAsignacion findUltimoDocumentoAsignacion(Long idMemorandum) {
        return documentoAsignacionDao.findUltimoDocumentoAsignacion(idMemorandum);
    }
}
