package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.Localidad;
import bo.gob.bja.registrarSistema.entities.Municipio;

public interface ILocalidadService {

    public List<Localidad> findAll();

    public Localidad findById(Long id);

    public Localidad save(Localidad municipio);

    public void delete(Long id);

    public Page<Localidad> findByDescripcionAndMunicipio(String descripcion, Municipio municipio, Pageable pageable);

    public List<Localidad> findByMunicipioAndEstadoTrue(Municipio municipio);
}
