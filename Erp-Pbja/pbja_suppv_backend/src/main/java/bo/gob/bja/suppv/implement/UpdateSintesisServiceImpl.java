package bo.gob.bja.suppv.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.daoSecondary.IUpdateSintesisDao;
import bo.gob.bja.suppv.entitiesSecondary.UpdateSintesis;
import bo.gob.bja.suppv.services.IUpdateSintesisService;

@Service
public class UpdateSintesisServiceImpl implements IUpdateSintesisService{
    
    @Autowired
    private IUpdateSintesisDao updateSintesisDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<UpdateSintesis> findAll(){
        return (List<UpdateSintesis>) updateSintesisDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public UpdateSintesis findById(Long id) {
        return updateSintesisDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public UpdateSintesis save(UpdateSintesis updateSintesis) {
        return updateSintesisDao.save(updateSintesis);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        updateSintesisDao.deleteById(id);
    }

    @Override
    public void updateGenerate() {
        updateSintesisDao.updateGenerate();
    }

    @Override
    public List<UpdateSintesis> beneficiarioActualizados(Long id) {
        return updateSintesisDao.beneficiarioActualizados(id);
    }
}
