package bo.gob.bja.appeo.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appeo.dao.IDetalleEscalaSalarialDao;
import bo.gob.bja.appeo.entities.DetalleEscalaSalarial;
import bo.gob.bja.appeo.entities.EscalaSalarial;
import bo.gob.bja.appeo.services.IDetalleEscalaSalarialService;

@Service
public class DetalleEscalaSalarialServiceImpl implements IDetalleEscalaSalarialService {
    
    @Autowired
    private IDetalleEscalaSalarialDao detalleEscalaSalarialDao;

    @Override
    @Transactional(readOnly = true)
    public List<DetalleEscalaSalarial> findByAll() {
        return (List<DetalleEscalaSalarial>) detalleEscalaSalarialDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleEscalaSalarial findById(Long id) {
        return detalleEscalaSalarialDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleEscalaSalarial save(DetalleEscalaSalarial detalleEscalaSalarial) {
        return detalleEscalaSalarialDao.save(detalleEscalaSalarial);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DetalleEscalaSalarial> findByEscalaSalarialOrderByIdDetalleEscalaSalarialDesc(EscalaSalarial escalaSalarial, Pageable pageable) {
        return detalleEscalaSalarialDao.findByEscalaSalarialOrderByIdDetalleEscalaSalarialDesc(escalaSalarial, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleEscalaSalarial> findByDetalleEscalaSalarialDisponible(Long idEscalaSalarial) {
        return (List<DetalleEscalaSalarial>) detalleEscalaSalarialDao.findByDetalleEscalaSalarialDisponible(idEscalaSalarial);
    }
}
