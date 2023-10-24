package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IEntregaPaqueteDao;
import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import java.util.List;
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

    @Override
    public EntregaPaquete findByIdPaqueteHabilitado(Long idPaqueteHabilitado) {
        return entregaPaqueteDao.findByIdPaqueteHabilitado(idPaqueteHabilitado);
    }

    @Override
    public List<EntregaPaquete> verificarPaquete(Long idPaqueteHabilitado) {
        return entregaPaqueteDao.verificarPaquete(idPaqueteHabilitado);
    }

    @Override
    public List<EntregaPaquete> verificarTiempoEntregaPaquete(Long idPaqueteHabilitado) {
        return entregaPaqueteDao.verificarTiempoEntregaPaquete(idPaqueteHabilitado);
    }

}
