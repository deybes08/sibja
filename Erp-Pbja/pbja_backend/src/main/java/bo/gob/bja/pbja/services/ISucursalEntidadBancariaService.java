package bo.gob.bja.pbja.services;

import bo.gob.bja.pbja.entities.Municipio;
import bo.gob.bja.pbja.entities.SucursalEntidadBancaria;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ISucursalEntidadBancariaService {
    
    public Page<SucursalEntidadBancaria> findAll(Pageable page);

    public SucursalEntidadBancaria findById(Long id);

    public SucursalEntidadBancaria save(SucursalEntidadBancaria sucursalentidadbancaria);

    public void delete(Long id);
    
    public List<SucursalEntidadBancaria> findByMunicipioIdMunicipio(Long idMunicipio);
}
