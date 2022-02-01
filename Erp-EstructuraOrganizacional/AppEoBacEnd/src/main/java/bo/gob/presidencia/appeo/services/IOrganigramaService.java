package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.Organigrama;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IOrganigramaService {
    
    public List<Organigrama> findByAll();
    
    public Organigrama findById(Long id);
    
    public Organigrama save(Organigrama organigrama);
    
    public Page<Organigrama> findByEstadoRegistro(boolean b, Pageable pageable);
    
    public List<Organigrama> findByEstadoRegistro(boolean estadoRegistro);

    public Integer clonarOrganigrama(Integer idorganigrama);
    
    public Page<Organigrama> findOrganigrama(String descripcion, Pageable pageable);

    public Organigrama findByEstado(String estado);

}
