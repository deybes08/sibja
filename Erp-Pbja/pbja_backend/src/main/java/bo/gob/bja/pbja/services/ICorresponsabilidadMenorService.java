package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.CorresponsabilidadMenor;

public interface ICorresponsabilidadMenorService {

	public List<CorresponsabilidadMenor> findAll();

	public CorresponsabilidadMenor findById(Long id);

	public CorresponsabilidadMenor save(CorresponsabilidadMenor corresponsabilidadMenor);

	public void delete(Long id);

}
