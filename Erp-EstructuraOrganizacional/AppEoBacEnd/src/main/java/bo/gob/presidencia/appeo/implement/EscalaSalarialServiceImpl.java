package bo.gob.presidencia.appeo.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.appeo.dao.IEscalaSalarialDao;
import bo.gob.presidencia.appeo.entities.EscalaSalarial;
import bo.gob.presidencia.appeo.entities.OrganoFinanciador;
import bo.gob.presidencia.appeo.services.IEscalaSalarialService;

@Service
public class EscalaSalarialServiceImpl implements IEscalaSalarialService{
    
    @Autowired
    private IEscalaSalarialDao escalaSalarialDao;

    @Override
    @Transactional(readOnly = true)
    public Page<EscalaSalarial> findEscalaSalarial(String descripcion, Long idgestion, Pageable pageable) {
        return escalaSalarialDao.findEscalaSalarial(descripcion, idgestion, pageable);
    }

    @Override
    @Transactional
    public EscalaSalarial save(EscalaSalarial escalaSalarial) {
        return escalaSalarialDao.save(escalaSalarial);
    }

    @Override
    @Transactional(readOnly = true)
    public EscalaSalarial findById(Long id) {
        return escalaSalarialDao.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EscalaSalarial> findByGestionIdGestion(Long idGestion, Pageable pageable) {
        return escalaSalarialDao.findByGestionIdGestion(idGestion, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public EscalaSalarial findByEstadoAndOrganoFinanciador(OrganoFinanciador organoFinanciador) {
        return escalaSalarialDao.findByEstadoAndOrganoFinanciador("VIGENTE", organoFinanciador);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EscalaSalarial> findByGestionIdGestionAndOrganoFinanciador(Long idGestion, OrganoFinanciador organoFinanciador) {
        return (List<EscalaSalarial>) escalaSalarialDao.findByGestionIdGestionAndOrganoFinanciador(idGestion, organoFinanciador);
    }

    @Override
    public void actulaizarDetalleEscalaSalarial(String estado, Long idEscalaSalarial) {
        escalaSalarialDao.actulaizarDetalleEscalaSalarial(estado, idEscalaSalarial);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EscalaSalarial> findByEstado() {
        return escalaSalarialDao.findByEstado("VIGENTE");
    }
}
