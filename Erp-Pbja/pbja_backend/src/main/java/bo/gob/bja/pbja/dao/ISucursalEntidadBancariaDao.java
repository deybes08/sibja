package bo.gob.bja.pbja.dao;

import bo.gob.bja.pbja.entities.SucursalEntidadBancaria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISucursalEntidadBancariaDao extends JpaRepository<SucursalEntidadBancaria, Long>{
    
    public List<SucursalEntidadBancaria> findByMunicipioIdMunicipio(Long idMunicipio);
    
}
