package bo.gob.presidencia.appeo.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.appeo.dao.IOrganoFinanciadorDao;
import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;
import bo.gob.presidencia.appeo.services.IOrganoFinanciadorService;

@Service
public class OrganoFinanciadorServiceImpl implements IOrganoFinanciadorService {
    
    @Autowired
    private IOrganoFinanciadorDao organoFinanciadorDao;

    @Override
    @Transactional(readOnly = true)
    public List<OrganoFinanciador> findByAll() {
        return (List<OrganoFinanciador>) organoFinanciadorDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public OrganoFinanciador findById(Long id) {
        return organoFinanciadorDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public OrganoFinanciador save(OrganoFinanciador organoFinanciador) {
        return organoFinanciadorDao.save(organoFinanciador);
    }

    @Override
    @Transactional(readOnly = true)
    public Page <OrganoFinanciador> findByFuenteFinanciamiento(FuenteFinanciamiento fuenteFinanciamiento, Pageable pageable){
        return organoFinanciadorDao.findByFuenteFinanciamiento(fuenteFinanciamiento, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<OrganoFinanciador> findByFuenteFinanciamiento(FuenteFinanciamiento fuenteFinanciamiento) {
        return (List<OrganoFinanciador>) organoFinanciadorDao.findByFuenteFinanciamiento(fuenteFinanciamiento);
    }
}
