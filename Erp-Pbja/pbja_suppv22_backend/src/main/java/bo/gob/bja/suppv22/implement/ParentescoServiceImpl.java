package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IParentescoDao;
import bo.gob.bja.suppv22.entities.Parentesco;
import bo.gob.bja.suppv22.services.IParentescoService;

@Service
public class ParentescoServiceImpl implements IParentescoService{
    
    @Autowired
    private IParentescoDao parentescoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Parentesco> findAll(){
        return (List<Parentesco>) parentescoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Parentesco findById(Long id) {
        return parentescoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Parentesco save(Parentesco parentesco) {
        return parentescoDao.save(parentesco);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        parentescoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Parentesco> findParentescos(String descripcion,Pageable pageable) {
        return parentescoDao.findParentescos(descripcion,pageable);
    }
}
