package bo.gob.bja.suppv22.implement;

import java.util.List;
import java.sql.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ITitularDao;
import bo.gob.bja.suppv22.entities.Titular;
import bo.gob.bja.suppv22.services.ITitularService;

@Service
public class TitularServiceImpl implements ITitularService{
    
    @Autowired
    private ITitularDao titularDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Titular> findAll(){
        return (List<Titular>) titularDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Titular findById(Long id) {
        return titularDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Titular save(Titular titular) {
        return titularDao.save(titular);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        titularDao.deleteById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Page<Titular> findAllTitularesWithPagination(String descripcion,Pageable pageable) {
        return titularDao.findAllTitularesWithPagination(descripcion,pageable);
    }

    @Override
    @Transactional
    public List<Titular> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento) {
        return titularDao.findByDocumentoAndFechaNacimiento(nroDocumento, fechaNacimiento);
    }
}
