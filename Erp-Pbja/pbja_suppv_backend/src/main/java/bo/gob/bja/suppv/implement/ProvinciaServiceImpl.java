package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IProvinciaDao;
import bo.gob.bja.suppv.entities.Provincia;
import bo.gob.bja.suppv.services.IProvinciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProvinciaServiceImpl implements IProvinciaService {

    @Autowired
    private IProvinciaDao provinciaDao;

    @Override
    public Provincia findById(Long id) {
        return provinciaDao.findById(id).orElse(null);
    }

}
