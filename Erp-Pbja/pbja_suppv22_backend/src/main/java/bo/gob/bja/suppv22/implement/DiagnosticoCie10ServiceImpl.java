package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IDiagnosticoCie10Dao;
import bo.gob.bja.suppv22.entities.DiagnosticoCie10;
import bo.gob.bja.suppv22.services.IDiagnosticoCie10Service;

@Service
public class DiagnosticoCie10ServiceImpl implements IDiagnosticoCie10Service{
    
    @Autowired
    private IDiagnosticoCie10Dao diagnosticoCie10Dao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DiagnosticoCie10> findAll(){
        return (List<DiagnosticoCie10>) diagnosticoCie10Dao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DiagnosticoCie10 findById(Long id) {
        return diagnosticoCie10Dao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DiagnosticoCie10 save(DiagnosticoCie10 diagnosticoCie10) {
        return diagnosticoCie10Dao.save(diagnosticoCie10);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        diagnosticoCie10Dao.deleteById(id);
    }
}
