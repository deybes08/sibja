package bo.gob.bja.suppv22.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entitiesSecondary.PersonaMadres;

public interface IPersonaMadresService {

	public Page<PersonaMadres> findAllPersonasSinAbonoCuenta(Pageable pageable, String busqueda, String estado);
	
	public void updatePersonaAbonoCuenta(Long id, Long codigoUnico, String estado, String departamentoBancarizacion);
	
    public List<PersonaMadres> observacionPersona(String carnet, Long codigoUnico);
    
    public void updatePersonaDatosCuenta(Long id, Long codigoUnico, String cuentabancaria, String email, String celular, String tipoCuenta, LocalDate fechaBancarizacion);

	public Page<PersonaMadres> findAllPersonasSinAbonoCuentaDepartamento(Pageable pageable, String busqueda, String estado, String departamento);    
}
