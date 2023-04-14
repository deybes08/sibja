package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import java.sql.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPermisoEspecialService {

    public Page<PermisoEspecial> findAll(Integer mes, Long id, Pageable page);
    
    public List<PermisoEspecial> findAtendidos(Long id);

    public PermisoEspecial findById(Long id);

    public PermisoEspecial save(PermisoEspecial permisoEspecial);

    public void delete(Long id);
    
    public Page<PermisoEspecial> findByEstadoJustificacion(String estasdo, String inicio, String fin, Pageable page);

}
