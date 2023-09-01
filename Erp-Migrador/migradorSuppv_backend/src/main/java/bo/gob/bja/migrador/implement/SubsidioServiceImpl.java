package bo.gob.bja.migrador.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.migrador.dao.ISubsidioDao;
import bo.gob.bja.migrador.entities.Subsidio;
import bo.gob.bja.migrador.services.ISubsidioService;

@Service
public class SubsidioServiceImpl implements ISubsidioService {

    @Autowired
    private ISubsidioDao subsidioDao;

    @Override
    public List<Subsidio> verificarSubsidiosActivos(Long idPersona) {
        return (List<Subsidio>) subsidioDao.verificarSubsidiosActivos(idPersona);
    }

    @Override
    @Transactional
    public Subsidio save(Subsidio subsidio) {
        return subsidioDao.save(subsidio);
    }

    @Override
    @Transactional(readOnly = true)
    public Subsidio findById(Long id) {
        return subsidioDao.findById(id).orElse(null);
    }

    @Override
    public List<Subsidio> subsidiosAsignados(Long idPersona) {
        return subsidioDao.subsidiosAsignados(idPersona);
    }

    @Override
    @Transactional(readOnly = true)
    public Subsidio getNroUltimoFormulario() {
        return subsidioDao.getNroUltimoFormulario();
    }

    @Override
    public List<Subsidio> verificarSubsidioEnProceso(Long id) {
        return subsidioDao.verificarSubsidioEnProceso(id);
    }

    @Override
    public Subsidio findByIdSubsidioAndEstadoSubsidio(Long idSubsidio, String estadoSubsidio) {
        return subsidioDao.findByIdSubsidioAndEstadoSubsidio(idSubsidio, estadoSubsidio);
    }

    @Override
    public List<Subsidio> findSubsidiosByCorresponsabilidad(Long id) {
        return subsidioDao.findSubsidiosByCorresponsabilidad(id);
    }

    @Override
    @Transactional
	public void updateNroFormularioSUPPV(String nroFormulario, Long idSubsidio) {
		subsidioDao.updateNroFormularioSUPPV(nroFormulario, idSubsidio);
	}

}
