package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IDetalleCalculoDao;
import bo.gob.bja.suppv.entities.DetalleCalculo;
import bo.gob.bja.suppv.services.IDetalleCalculoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DetalleCalculoServiceImpl implements IDetalleCalculoService {

    @Autowired
    private IDetalleCalculoDao detalleCalculoDao;

    @Override
    @Transactional(readOnly = true)
    public List<DetalleCalculo> findAll() {
        return (List<DetalleCalculo>) detalleCalculoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public DetalleCalculo findById(Long id) {
        return detalleCalculoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public DetalleCalculo save(DetalleCalculo detalleCalculo) {
        return detalleCalculoDao.save(detalleCalculo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        detalleCalculoDao.deleteById(id);
    }

    @Override
    public List<DetalleCalculo> findDetalleByIdCalculo(Long id) {
        return detalleCalculoDao.findDetalleByIdCalculo(id);
    }
}
