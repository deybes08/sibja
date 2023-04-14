package bo.gob.bja.suppv22.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.Persona;

public interface IPersonaDao extends JpaRepository<Persona, Long>{
    
    @Query(
    value = "SELECT persona.* FROM nucleo.persona  \n" 
    + "WHERE nro_documento = :nroDocumento and fecha_nacimiento = :fechaNacimiento \n"    
    + "and complemento like '%' || replace(:complemento, '*', '%') || '%'", nativeQuery = true)
    List<Persona> findPersonaBusqueda(String nroDocumento, String complemento, Date fechaNacimiento);

}
