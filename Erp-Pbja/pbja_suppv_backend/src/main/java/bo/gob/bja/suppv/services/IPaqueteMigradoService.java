package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.PaqueteMigrado;

public interface IPaqueteMigradoService {
	
    public PaqueteMigrado findByControlSubsidioIdControlSubsidio(Long id);

    public PaqueteMigrado findByid(Long id);
    
    public PaqueteMigrado save(PaqueteMigrado paqueteMigrado);
    
}
