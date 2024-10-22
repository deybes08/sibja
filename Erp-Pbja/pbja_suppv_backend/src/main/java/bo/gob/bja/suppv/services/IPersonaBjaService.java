package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entitiesDtos.PersonaTitularDto;
import bo.gob.bja.suppv.entitiesDtos.SintesisTitularesModificadosDTO;
import bo.gob.bja.suppv.entitiesSecondary.Persona;

public interface IPersonaBjaService {
    
    public Persona findByPersonaBja(String busqueda);

    public List<SintesisTitularesModificadosDTO> datosModificadosSintesis();

    public List<SintesisTitularesModificadosDTO> datosModificadosByUsuario(String usuario);

    public List<PersonaTitularDto> findPersonaDto(String busqueda);
}
