package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IPuntoDistribucionHistoricoDao;
import bo.gob.bja.suppv.entities.PuntoDistribucionHistorico;
import bo.gob.bja.suppv.services.IPuntoDistribucionHistoricoService;

@Service
public class PuntoDistribucionHistoricoServiceImpl implements IPuntoDistribucionHistoricoService{
    
    @Autowired
    private IPuntoDistribucionHistoricoDao productoDistribucionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PuntoDistribucionHistorico> findAll(){
        return (List<PuntoDistribucionHistorico>) productoDistribucionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PuntoDistribucionHistorico findById(Long id) {
        return productoDistribucionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PuntoDistribucionHistorico save(PuntoDistribucionHistorico puntoDistribucionHistorico) {
        return productoDistribucionDao.save(puntoDistribucionHistorico);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        productoDistribucionDao.deleteById(id);
    }
}
