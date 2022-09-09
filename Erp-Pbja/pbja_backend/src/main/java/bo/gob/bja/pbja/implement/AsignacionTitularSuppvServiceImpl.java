package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IAsignacionTitularSuppvDao;
import bo.gob.bja.pbja.entities.AsignacionTitularSuppv;
import bo.gob.bja.pbja.services.IAsignacionTitularSuppvService;

@Service
public class AsignacionTitularSuppvServiceImpl implements IAsignacionTitularSuppvService{
    
    @Autowired
    private IAsignacionTitularSuppvDao asignacionTitularSuppvDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<AsignacionTitularSuppv> findAll(){
        return (List<AsignacionTitularSuppv>) asignacionTitularSuppvDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public AsignacionTitularSuppv findById(Long id) {
        return asignacionTitularSuppvDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public AsignacionTitularSuppv save(AsignacionTitularSuppv asignacionTitularSuppv) {
        return asignacionTitularSuppvDao.save(asignacionTitularSuppv);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        asignacionTitularSuppvDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionTitularSuppv> devAsignacionTitularSuppvIdsubsidio(Long idsubsidio) {
        return asignacionTitularSuppvDao.devAsignacionTitularSuppvIdsubsidio(idsubsidio);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionTitularSuppv> devAsignacionTitularSuppvIdBeneficiario(Long idbeneficiario) {
        return asignacionTitularSuppvDao.devAsignacionTitularSuppvIdBeneficiario(idbeneficiario);
    }
}
