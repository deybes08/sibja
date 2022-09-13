package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IAsignacionCentroSaludDao;
import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.services.IAsignacionCentroSaludService;

@Service
public class AsignacionCentroSaludServiceImpl implements IAsignacionCentroSaludService{
    
    @Autowired
    private IAsignacionCentroSaludDao asignacionCentroSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<AsignacionCentroSalud> findAll(){
        return (List<AsignacionCentroSalud>) asignacionCentroSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionCentroSalud findById(Long id) {
        return asignacionCentroSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionCentroSalud save(AsignacionCentroSalud asignacionCentroSalud) {
        return asignacionCentroSaludDao.save(asignacionCentroSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionCentroSaludDao.deleteById(id);
    }

    @Override
    public Page<AsignacionCentroSalud> findAsignacionByMemorandum(Long idPersona,
            String nroDocumentoAsignacion, Pageable pageable) {
        return asignacionCentroSaludDao.findAsignacionByMemorandum(idPersona, nroDocumentoAsignacion, pageable);
    }

    @Override
    public AsignacionCentroSalud findByActivoTrueAndMedico(Medico medico) {
        return asignacionCentroSaludDao.findByActivoTrueAndMedico(medico);
    }
}
