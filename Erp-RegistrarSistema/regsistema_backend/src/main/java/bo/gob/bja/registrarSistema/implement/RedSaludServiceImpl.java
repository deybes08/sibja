package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IRedSaludDao;
import bo.gob.bja.registrarSistema.entities.Departamento;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.IRedSaludService;

@Service
public class RedSaludServiceImpl implements IRedSaludService{
    
    @Autowired
    private IRedSaludDao redSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<RedSalud> findAll(){
        return (List<RedSalud>) redSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public RedSalud findById(Long id) {
        return redSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public RedSalud save(RedSalud redSalud) {
        return redSaludDao.save(redSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        redSaludDao.deleteById(id);
    }

    @Override
    public List<RedSalud> findNoAsignados(Long idMunicipio, Long idCentroSalud) {
        return redSaludDao.findNoAsignados(idMunicipio, idCentroSalud);
    }

    @Override
    public List<RedSalud> findByMunicipioAndEstadoTrue(Municipio municipio) {
        return redSaludDao.findByMunicipioAndEstadoTrue(municipio);
    }

    @Override
    public Page<RedSalud> findByNombreRedSaludAndMunicipioOrderByNombreRedSaludDesc(String descripcion,
            Municipio municipio, Pageable pageable) {
        return redSaludDao.findByNombreRedSaludAndMunicipioOrderByNombreRedSaludDesc(descripcion, municipio, pageable);
    }

    @Override
    public Page<RedSalud> findByNombreRedSaludAndDepartamentoOrderByNombreRedSaludDesc(String descripcion,
            Departamento departamento, Pageable pageable) {
        return redSaludDao.findByNombreRedSaludAndDepartamentoOrderByNombreRedSaludDesc(descripcion, departamento, pageable);
    }

    @Override
    public Page<RedSalud> findByNombreRedSaludAndDepartamentoProvincia(String descripcion, Departamento departamento,
            Provincia provincia, Pageable pageable) {
        return redSaludDao.findByNombreRedSaludAndDepartamentoProvincia(descripcion, departamento, provincia, pageable);
    }

    @Override
    public Page<RedSalud> findByNombreRedSaludAndDepartamentoProvinciaMunicipio(String descripcion,
            Departamento departamento, Provincia provincia, Municipio municipio, Pageable pageable) {
        return redSaludDao.findByNombreRedSaludAndDepartamentoProvinciaMunicipio(descripcion, departamento, provincia, municipio, pageable);
    }
}
