package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoDocumento;
import java.util.List;

public interface ITipoDocumentoDao extends JpaRepository<TipoDocumento, Long> {
    
    List<TipoDocumento> findByEstadoRegistro(Boolean estado_registro);

    
}
