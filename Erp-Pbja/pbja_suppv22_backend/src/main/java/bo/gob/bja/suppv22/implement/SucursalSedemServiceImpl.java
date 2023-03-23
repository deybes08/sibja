package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ISucursalSedemDao;
import bo.gob.bja.suppv22.entities.SucursalSedem;
import bo.gob.bja.suppv22.services.ISucursalSedemService;

@Service
public class SucursalSedemServiceImpl implements ISucursalSedemService{

    @Autowired
    private ISucursalSedemDao sucursalSedemDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<SucursalSedem> findAll(){
        return (List<SucursalSedem>) sucursalSedemDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public SucursalSedem findById(Long id) {
        return sucursalSedemDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public SucursalSedem save(SucursalSedem sucursalSedem) {
        return sucursalSedemDao.save(sucursalSedem);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        sucursalSedemDao.deleteById(id);
    }

    @Override
    public SucursalSedem findByCodigoPuntoDistribucion(String codigo) {
        return sucursalSedemDao.findByCodigoPuntoDistribucion(codigo);
    }
}
