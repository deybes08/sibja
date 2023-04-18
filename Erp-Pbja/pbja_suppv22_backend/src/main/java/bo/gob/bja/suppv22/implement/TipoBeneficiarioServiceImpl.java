package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITipoBeneficiarioDao;
import bo.gob.bja.suppv22.entities.TipoBeneficiario;
import bo.gob.bja.suppv22.services.ITipoBeneficiarioService;

@Service
public class TipoBeneficiarioServiceImpl implements ITipoBeneficiarioService{

    @Autowired
    private ITipoBeneficiarioDao tipoBeneficiarioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoBeneficiario> findAll(){
        return (List<TipoBeneficiario>) tipoBeneficiarioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoBeneficiario findById(Long id) {
        return tipoBeneficiarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoBeneficiario save(TipoBeneficiario tipoBeneficiario) {
        return tipoBeneficiarioDao.save(tipoBeneficiario);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoBeneficiarioDao.deleteById(id);
    }

    @Override
    public Page<TipoBeneficiario> findTipoBeneficiarioByDescripcion(String descripcion, Pageable pageable) {
        return tipoBeneficiarioDao.findTipoBeneficiarioByDescripcion(descripcion, pageable);
    }
}
