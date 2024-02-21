package bo.gob.bja.suppv.services;

import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.suppv.entities.PaqueteEliminado;

public interface IPaqueteEliminadoService {
	
	public List<PaqueteEliminado> getAllPaqueteEliminado(String nroDocumento, LocalDate fechaNacimiento);
	
    public PaqueteEliminado save(PaqueteEliminado paqueteEliminado);
	
}
