package bo.gob.bja.pbja.implement;

import bo.gob.bja.pbja.dao.ISucursalEntidadBancariaDao;
import bo.gob.bja.pbja.entities.Municipio;
import bo.gob.bja.pbja.entities.SucursalEntidadBancaria;
import bo.gob.bja.pbja.services.ISucursalEntidadBancariaService;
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
    public List<SucursalEntidadBancaria> findByMunicipioIdMunicipio(Long idMunicipio) {
        return (List<SucursalEntidadBancaria>) sucursalentidadbancariaDao.findByMunicipioIdMunicipio(idMunicipio);
    }
    
    
}
