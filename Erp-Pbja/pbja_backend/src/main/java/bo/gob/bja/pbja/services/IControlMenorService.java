package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.ControlMenor;

public interface IControlMenorService {

	public List<ControlMenor> findAll();

	public ControlMenor findById(Long id);

	public ControlMenor save(ControlMenor controlMenor);

	public void delete(Long id);

}
