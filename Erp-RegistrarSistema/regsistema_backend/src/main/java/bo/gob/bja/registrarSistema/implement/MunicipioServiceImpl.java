package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.IMunicipioDao;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.services.IMunicipioService;

@Service
public class MunicipioServiceImpl implements IMunicipioService{
    
    @Autowired
    private IMunicipioDao municipioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Municipio> findAll(){
        return (List<Municipio>) municipioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Municipio findById(Long id) {
        return municipioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Municipio save(Municipio municipio) {
        return municipioDao.save(municipio);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        municipioDao.deleteById(id);
    }

    @Override
    public Page<Municipio> findByDescripcionAndProvinciaOrderByDescripcionDesc(String descripcion, Provincia provincia,
            Pageable pageable) {
        return municipioDao.findByDescripcionAndProvinciaOrderByDescripcionDesc(descripcion, provincia, pageable);
    }

    @Override
    public List<Municipio> findByProvinciaAndEstadoTrue(Provincia provincia) {
        return municipioDao.findByProvinciaAndEstadoTrue(provincia);
    }

    @Override
    public List<Municipio> findMunicipiosLibrePorMemorandumAndProvincia(Long idMemorandum, Long idProvincia) {
        return municipioDao.findMunicipiosLibrePorMemorandumAndProvincia(idMemorandum, idProvincia);
    }

    @Override
    public List<Municipio> findMunicipiosAsignadosAllMedico(Long idPersona) {
        return municipioDao.findMunicipiosAsignadosAllMedico(idPersona);
    }

    @Override
    public List<Municipio> findMunicipiosLibresByRedSaludAndProvincia(Long idProvincia, Long idRedSalud) {
        return municipioDao.findMunicipiosLibresByRedSaludAndProvincia(idProvincia, idRedSalud);
    }

    @Override
    public Municipio findByCodigoAndEstadoTrue(String codigoMunicipio) {
        return municipioDao.findByCodigoAndEstadoTrue(codigoMunicipio);
    }
    
    @Override
    public List<Municipio> findMunicipiosSinAsignar(Long idDepartamento, Long idOrganigramaDetalle) {
        return municipioDao.findMunicipiosSinAsignar(idDepartamento, idOrganigramaDetalle);
    }

    @Override
    public List<Municipio> findMunicipiosPorDepartamento(Long idDepartamento) {
        return municipioDao.findMunicipiosPorDepartamento(idDepartamento);
    }

    @Override
    public List<Municipio> findMunicipiosByDepartamento(Long idDepartamento) {
        return municipioDao.findMunicipiosByDepartamento(idDepartamento);
    }

    @Override
    public List<Municipio> findAllMunicipiosActivos() {
        return municipioDao.findAllMunicipiosActivos();
    }

	@Override
	public List<Municipio> findAllMunicipalityAssignedByCodeDepartamento(List<String> codeDepartment) {
		return municipioDao.findAllMunicipalityAssignedByCodeDepartamento(codeDepartment);
	}

}
