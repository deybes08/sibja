package bo.gob.bja.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.registrarSistema.dao.ICentroSaludDao;
import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.services.ICentroSaludService;

@Service
public class CentroSaludServiceImpl implements ICentroSaludService {

    @Autowired
    private ICentroSaludDao centroSaludDao;

    @Override
    @Transactional(readOnly = true)
    public List<CentroSalud> findAll() {
        return (List<CentroSalud>) centroSaludDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CentroSalud findById(Long id) {
        return centroSaludDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CentroSalud save(CentroSalud centroSalud) {
        return centroSaludDao.save(centroSalud);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        centroSaludDao.deleteById(id);
    }

    @Override
    public Page<CentroSalud> findByDescripcionAndMunicipioOrderByCodigoDesc(String descripcion, Municipio municipio,
            Pageable pageable) {
        return centroSaludDao.findByDescripcionAndMunicipioOrderByCodigoDesc(descripcion, municipio, pageable);
    }

    @Override
    public Page<CentroSalud> findByDescripcionAndRedSaludAsignados(String descripcion, RedSalud redSalud,
            Pageable pageable) {
        return centroSaludDao.findByDescripcionAndRedSaludAsignados(descripcion, redSalud, pageable);
    }

    @Override
    public List<CentroSalud> findCentroSaludDisponiblesByMunicipio(Municipio municipio) {
        return centroSaludDao.findCentroSaludDisponiblesByMunicipio(municipio);
    }

    @Override
    public List<CentroSalud> findCentroSaludByDepartamento(Long idDepartamento) {
        return centroSaludDao.findCentroSaludByDepartamento(idDepartamento);
    }

    @Override
    public List<CentroSalud> findCentroSaludByMunicipioAndAsignacionMedico(Long idMunicipio, Long idPersona) {
        return centroSaludDao.findCentroSaludByMunicipioAndAsignacionMedico(idMunicipio, idPersona);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CentroSalud> findAllCentrosSaludAsignadosMedico(Long idPersona) {
        return centroSaludDao.findtodosCentrosSaludAsignadosMedico(idPersona);
    }

    @Override
    public List<CentroSalud> centrosAsignadosMedico(Long idPersona) {
        return centroSaludDao.centrosAsignadosMedico(idPersona);
    }

    @Override
    public List<CentroSalud> findAllCentrosSaludAsignadosMedicoMunicipio(Long idMunicipio, Long idPersona) {
        return centroSaludDao.findAllCentrosSaludAsignadosMedicoMunicipio(idMunicipio, idPersona);
    }

	@Override
	public List<CentroSalud> findAllHealthCenterAssignedDepartment(Long idDepartment) {
        return centroSaludDao.findAllHealthCenterAssignedDepartment(idDepartment);
	}

    @Override
    public List<CentroSalud> searchByDescripcion(String descripcion) {
        return centroSaludDao.searchByDescripcion(descripcion);
    }

    @Override
    public List<CentroSalud> findByIdList(Long id) {
        return centroSaludDao.findByIdList(id);
    }

	@Override
	public List<CentroSalud> findAllHealthCenterAssignedRedHealth(Long idRedSalud) {
		return centroSaludDao.findAllHealthCenterAssignedRedHealth(idRedSalud);
	}

	@Override
	public List<CentroSalud> findAllHealthCenterAssignedByCodeHealthNetwork(List<String> codeHealthNetwork) {
		return centroSaludDao.findAllHealthCenterAssignedByCodeHealthNetwork(codeHealthNetwork);
	}
    
    
}