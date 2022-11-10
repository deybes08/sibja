package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.ICorrelativoDao;
import bo.gob.bja.rrhhbackend.entities.Correlativo;
import bo.gob.bja.rrhhbackend.services.ICorrelativoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CorrelativoServiceImpl implements ICorrelativoService {

    @Autowired
    private ICorrelativoDao correlativoDao;

    @Override
    public Correlativo save(Correlativo correlativo) {
        return correlativoDao.save(correlativo);
    }

    @Override
    public Integer obtenerContadorPorTipoNombre(String nombre) {
        return correlativoDao.obtenerContadorPorTipoNombre(nombre);
    }
}
