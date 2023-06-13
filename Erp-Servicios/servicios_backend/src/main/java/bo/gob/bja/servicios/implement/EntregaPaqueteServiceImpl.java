package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IEntregaPaqueteDao;
import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntregaPaqueteServiceImpl implements IEntregaPaqueteService {

    @Autowired
    private IEntregaPaqueteDao entregaPaqueteDao;

    @Override
    @Transactional
    public EntregaPaquete save(EntregaPaquete entregaPaquete) {
        return entregaPaqueteDao.save(entregaPaquete);
    }

}
