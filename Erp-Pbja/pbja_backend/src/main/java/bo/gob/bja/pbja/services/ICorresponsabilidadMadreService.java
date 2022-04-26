package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.CorresponsabilidadMadre;

public interface ICorresponsabilidadMadreService {

	public List<CorresponsabilidadMadre> findAll();

	public CorresponsabilidadMadre findById(Long id);

	public CorresponsabilidadMadre save(CorresponsabilidadMadre corresponsabilidadMadre);

	public void delete(Long id);
}
