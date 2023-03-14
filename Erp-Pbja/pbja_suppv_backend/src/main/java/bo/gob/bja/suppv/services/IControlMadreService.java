package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.ControlMadre;

public interface IControlMadreService {

	public List<ControlMadre> findAll();

	public ControlMadre findById(Long id);

	public ControlMadre save(ControlMadre controlMadre);

	public void delete(Long id);

}
