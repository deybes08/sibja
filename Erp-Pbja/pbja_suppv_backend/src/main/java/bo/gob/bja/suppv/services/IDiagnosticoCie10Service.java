package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.DiagnosticoCie10;

public interface IDiagnosticoCie10Service {
    
    public List<DiagnosticoCie10> findAll();

    public DiagnosticoCie10 findById(Long id);

    public DiagnosticoCie10 save(DiagnosticoCie10 diagnosticoCie10);

    public void delete(Long id);
}
