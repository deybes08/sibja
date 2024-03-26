package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.ISubsidioDao;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entitiesDtos.FormularioDTO;
import bo.gob.bja.suppv.services.ISubsidioService;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    @Override
    public List<FormularioDTO> findFormularioByIdPersona(Long idPersona) {
   
    List<Object[]> listformularioDTO = subsidioDao.findFormularioByIdPersona(idPersona);
        List<FormularioDTO> formularioDTO = new ArrayList<FormularioDTO>(); 
        for( Object[] formulario : listformularioDTO ) {	
          FormularioDTO formularios = new FormularioDTO();
           
          formularios.setIdSuppv(Long.parseLong(formulario[0].toString()));
          formularios.setIdPersona(Long.parseLong(formulario[1].toString()));
          formularios.setNroDocumento(formulario[2].toString());
          formularios.setNumeroEmbarazo(Integer.parseInt(formulario[3].toString()));
          formularios.setNumeroFormularioSuppv(formulario[4].toString());
          formularioDTO.add(formularios);   					
      }	
          return formularioDTO;	
    }
  
}
