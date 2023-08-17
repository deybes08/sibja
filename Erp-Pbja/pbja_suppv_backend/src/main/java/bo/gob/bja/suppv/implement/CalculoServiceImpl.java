package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.ICalculoDao;
import bo.gob.bja.suppv.entities.Calculo;
import bo.gob.bja.suppv.services.ICalculoService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CalculoServiceImpl implements ICalculoService {

    @Autowired
    private ICalculoDao calculoDao;

    @Override
    @Transactional(readOnly = true)
    public List<Calculo> findAll() {
        return (List<Calculo>) calculoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Calculo findById(Long id) {
        return calculoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Calculo save(Calculo calculo) {
        return calculoDao.save(calculo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        calculoDao.deleteById(id);
    }

    @Override
    public Page<Calculo> findCalculos(String fum, Pageable pageable, String usuario) {
        return calculoDao.findCalculos(fum, pageable, usuario);
    }

}
