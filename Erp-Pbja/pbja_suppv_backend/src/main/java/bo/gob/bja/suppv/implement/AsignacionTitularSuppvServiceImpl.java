package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IAsignacionTitularSuppvDao;
import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import bo.gob.bja.suppv.services.IAsignacionTitularSuppvService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AsignacionTitularSuppvServiceImpl implements IAsignacionTitularSuppvService {

    @Autowired
    private IAsignacionTitularSuppvDao asignacionTitularSuppvDao;

    @Override
    @Transactional
    public AsignacionTitularSuppv save(AsignacionTitularSuppv asignacionTitularSuppv) {
        return asignacionTitularSuppvDao.save(asignacionTitularSuppv);
    }

    @Override
    public AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id) {
        return asignacionTitularSuppvDao.findAsignacionTitularSuppvByIdSubsidio(id);
    }

    @Override
    public List<AsignacionTitularSuppv> listarAnterioresTitulares(Long id) {
        return asignacionTitularSuppvDao.listarAnterioresTitulares(id);
    }
}
