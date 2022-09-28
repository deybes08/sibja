package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.SucursalEntidadBancaria;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ISucursalEntidadBancariaService {

    public Page<SucursalEntidadBancaria> findAll(Pageable page);

    public SucursalEntidadBancaria findById(Long id);

    public SucursalEntidadBancaria save(SucursalEntidadBancaria sucursalentidadbancaria);

    public void delete(Long id);

    public List<SucursalEntidadBancaria> findSucursal(Long idDepartamento, Long idEntidadBancaria );
}
