package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.ReclamoPuntoSedem;
import java.awt.image.BufferedImage;
import java.sql.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IReclamoPuntoSedemService {
    
    public Page<ReclamoPuntoSedem> findAll(Pageable pageable);

    public ReclamoPuntoSedem findById(Long id);

    public ReclamoPuntoSedem save(ReclamoPuntoSedem reclamopuntosedem);

    public void delete(Long id);
    
    public BufferedImage redimension(BufferedImage imagen, int width, int height);
    
    public List<ReclamoPuntoSedem> buscarReclamo(String carnet, Date fechanacimiento);

    public Page<ReclamoPuntoSedem> listarReclamoPuntoSedem(Pageable pageable, Long idDepartamento);
}
