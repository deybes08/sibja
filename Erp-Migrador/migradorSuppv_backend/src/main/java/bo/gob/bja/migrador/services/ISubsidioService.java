package bo.gob.bja.migrador.services;

import java.util.List;

import bo.gob.bja.migrador.entities.Subsidio;

public interface ISubsidioService {

    public Subsidio findById(Long id);

    public List<Subsidio> verificarSubsidiosActivos(Long idPersona);

    public Subsidio save(Subsidio subsidio);

    public List<Subsidio> subsidiosAsignados(Long idPersona);

    public Subsidio getNroUltimoFormulario();
    
    public List<Subsidio> verificarSubsidioEnProceso(Long id);
    
    public Subsidio findByIdSubsidioAndEstadoSubsidio(Long idSubsidio, String estadoSubsidio);
    
    public List<Subsidio> findSubsidiosByCorresponsabilidad(Long id);
    
    public void updateNroFormularioSUPPV(String nroFormulario, Long idSubsidio);
}
