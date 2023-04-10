package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.CentroSalud;

public interface IAsignacionCentroSaludService {
    
    public List<AsignacionCentroSalud> findAll();

    public AsignacionCentroSalud findById(Long id);

    public AsignacionCentroSalud save(AsignacionCentroSalud trabajoCentroSalud);

    public void delete(Long id);

    public List<AsignacionCentroSalud> findCentroSaludAsignados(Long idDocumentoAsignacion);

    public List<AsignacionCentroSalud> findCentrosSaludAsignadosMedico(Long idPersona);
    
    public List<AsignacionCentroSalud> bajaCentrosDeSaludPorIdMunicipio(Long idMunicipio, Long idPersona);

    public List<AsignacionCentroSalud> findMedicoCentrosSalud(String documentoMedico, String codigoEstablecimiento);
    
    public List<CentroSalud> findAllCentrosSaludAsignadosMedico(Long idPersona);
}
