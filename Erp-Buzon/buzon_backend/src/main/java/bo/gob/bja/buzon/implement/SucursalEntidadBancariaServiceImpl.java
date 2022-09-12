package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.entities.SucursalEntidadBancaria;
import bo.gob.bja.buzon.services.ISucursalEntidadBancariaService;
import bo.gob.bja.buzon.dao.ISucursalEntidadBancariaDao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SucursalEntidadBancariaServiceImpl implements ISucursalEntidadBancariaService {

    @Autowired
    private ISucursalEntidadBancariaDao sucursalentidadbancariaDao;

    @Override
    @Transactional(readOnly = true)
    public Page<SucursalEntidadBancaria> findAll(Pageable page) {
        return (Page<SucursalEntidadBancaria>) sucursalentidadbancariaDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public SucursalEntidadBancaria findById(Long id) {
        return sucursalentidadbancariaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public SucursalEntidadBancaria save(SucursalEntidadBancaria sucursalentidadbancaria) {
        return sucursalentidadbancariaDao.save(sucursalentidadbancaria);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        sucursalentidadbancariaDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SucursalEntidadBancaria> findSucursal(Long idDepartamento, Long idEntidadBancaria) {
        return (List<SucursalEntidadBancaria>) sucursalentidadbancariaDao.findSucursal(idDepartamento, idEntidadBancaria);
    }

}
