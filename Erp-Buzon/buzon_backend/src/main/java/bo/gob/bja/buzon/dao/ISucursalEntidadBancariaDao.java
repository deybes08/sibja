package bo.gob.bja.buzon.dao;

import bo.gob.bja.buzon.entities.SucursalEntidadBancaria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ISucursalEntidadBancariaDao extends JpaRepository<SucursalEntidadBancaria, Long>{
        
    @Query(value = "select * from nucleo_bono.sucursal_entidad_bancaria where id_departamento= ?1 and identidadbancaria=?2 ", nativeQuery = true)
    public List<SucursalEntidadBancaria> findSucursal(Long idDepartamento, Long idEntidadBancaria);
    
}
