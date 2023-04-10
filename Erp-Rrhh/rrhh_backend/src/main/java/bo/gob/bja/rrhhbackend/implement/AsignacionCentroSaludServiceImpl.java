package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IAsignacionCentroSaludDao;
import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.CentroSalud;
import bo.gob.bja.rrhhbackend.services.IAsignacionCentroSaludService;
import org.springframework.data.jpa.repository.Modifying;

@Service
public class AsignacionCentroSaludServiceImpl implements IAsignacionCentroSaludService {
    
    @Autowired
    private IAsignacionCentroSaludDao asignacionCentroSaludSaludDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<AsignacionCentroSalud> findAll() {
        return (List<AsignacionCentroSalud>) asignacionCentroSaludSaludDao.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public AsignacionCentroSalud findById(Long id) {
        return asignacionCentroSaludSaludDao.findById(id).orElse(null);
    }
    
    @Override
    @Transactional
    public AsignacionCentroSalud save(AsignacionCentroSalud trabajoCentroSalud) {
        return asignacionCentroSaludSaludDao.save(trabajoCentroSalud);
    }
    
    @Override
    @Transactional
    public void delete(Long id) {
        asignacionCentroSaludSaludDao.deleteById(id);
    }
    
    @Override
    public List<AsignacionCentroSalud> findCentroSaludAsignados(Long idDocumentoAsignacion) {
        return asignacionCentroSaludSaludDao.findCentroSaludAsignados(idDocumentoAsignacion);
    }
    
    @Override
    public List<AsignacionCentroSalud> findCentrosSaludAsignadosMedico(Long idPersona) {
        return asignacionCentroSaludSaludDao.findCentrosSaludAsignadosMedico(idPersona);
    }
    
    @Override
    @Modifying
    public List<AsignacionCentroSalud> bajaCentrosDeSaludPorIdMunicipio(Long idMunicipio, Long idPersona) {
        return asignacionCentroSaludSaludDao.bajaCentrosDeSaludPorIdMunicipio(idMunicipio, idPersona);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AsignacionCentroSalud> findMedicoCentrosSalud(String documentoMedico, String codigoEstablecimiento) {
        return asignacionCentroSaludSaludDao.findMedicoCentrosSalud(documentoMedico, codigoEstablecimiento);
    }

	@Override
	public List<CentroSalud> findAllCentrosSaludAsignadosMedico(Long idPersona) {
		return asignacionCentroSaludSaludDao.findtodosCentrosSaludAsignadosMedico(idPersona);
	}
}
