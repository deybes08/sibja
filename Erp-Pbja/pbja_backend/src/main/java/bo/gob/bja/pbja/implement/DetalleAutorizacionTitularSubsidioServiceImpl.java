package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IDetalleAutorizacionTitularSubsidioDao;
import bo.gob.bja.pbja.entities.DetalleAutorizacionTitularSubsidio;
import bo.gob.bja.pbja.services.IDetalleAutorizacionTitularSubsidioService;

@Service
public class DetalleAutorizacionTitularSubsidioServiceImpl implements IDetalleAutorizacionTitularSubsidioService{
    
    @Autowired
    private IDetalleAutorizacionTitularSubsidioDao detalleAutorizacionTitularSubsidioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DetalleAutorizacionTitularSubsidio> findAll(){
        return (List<DetalleAutorizacionTitularSubsidio>) detalleAutorizacionTitularSubsidioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleAutorizacionTitularSubsidio findById(Long id) {
        return detalleAutorizacionTitularSubsidioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleAutorizacionTitularSubsidio save(DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidio) {
        return detalleAutorizacionTitularSubsidioDao.save(detalleAutorizacionTitularSubsidio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleAutorizacionTitularSubsidioDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleAutorizacionTitularSubsidio findByIdSubsidioAndIdTitular(Long idsubsidio, Long idtitular) {
        return detalleAutorizacionTitularSubsidioDao.findByIdSubsidioAndIdTitular(idsubsidio,idtitular);
    }
}
