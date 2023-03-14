package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.ControlMenor;

public interface IControlMenorService {

	public List<ControlMenor> findAll();

	public ControlMenor findById(Long id);

	public ControlMenor save(ControlMenor controlMenor);

	public void delete(Long id);

}
