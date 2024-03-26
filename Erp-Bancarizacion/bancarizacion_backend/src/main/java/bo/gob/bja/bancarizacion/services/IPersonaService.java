package bo.gob.bja.bancarizacion.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.bancarizacion.entitiesSecondary.Persona;

public interface IPersonaService {

	public Page<Persona> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda, String estado);
	
	public void updatePersonaAbonoCuenta(Long id, Long codigoUnico, String estado);
	
    public List<Persona> observacionPersona(String carnet, Long codigoUnico);
    
    public void updatePersonaDatosCuenta(Long id, Long codigoUnico, String cuentabancaria, String email, String celular, String tipoCuenta, LocalDate fechaBancarizacion);

	public Page<Persona> findAllPersonasSinAbonoCuentaDepartamento(Pageable pageable, String busqueda, String estado, String departamento);    

	public Persona findByPersonaBja(String busqueda);
	
    public Page<Persona> findAllPersonasBja(Pageable pageable, String busqueda);

	public Persona findByPersonaBancarizacion(String busqueda);

	public void updateMadre(String nroDocumento);

	void updateTutor(String nroDocumento);
}
