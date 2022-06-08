package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IDetalleRequisitoDao;
import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;
import bo.gob.bja.rrhhbackend.entities.Gestion;
import bo.gob.bja.rrhhbackend.services.IDetalleRequisitoService;

@Service
public class DetalleRequisitoServiceImpl implements IDetalleRequisitoService{
    
    @Autowired
    private IDetalleRequisitoDao detalleRequisitoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<DetalleRequisito> findAll(){
        return (List<DetalleRequisito>) detalleRequisitoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleRequisito findById(Long id) {
        return detalleRequisitoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleRequisito save(DetalleRequisito detalleRequisito) {
        return detalleRequisitoDao.save(detalleRequisito);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleRequisitoDao.deleteById(id);
    }

    @Override
    public Page<DetalleRequisito> findByGestion(Gestion gestion, Pageable page) {
        return detalleRequisitoDao.findByGestion(gestion, page);
    }

    @Override
    public List<DetalleRequisito> findByGestion(Gestion gestion) {
        return detalleRequisitoDao.findByGestion(gestion);
    }

    @Override
    public List<DetalleRequisito> findRequisitosDisponibles(Long idGestion, Long idFilePersonal) {
        return detalleRequisitoDao.findRequisitosDisponibles(idGestion, idFilePersonal);
    }
}
