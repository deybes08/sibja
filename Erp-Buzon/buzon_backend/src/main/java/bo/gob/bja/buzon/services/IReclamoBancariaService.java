package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.ReclamoBancaria;
import java.awt.image.BufferedImage;
import java.sql.Date;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IReclamoBancariaService {
    
    public Page<ReclamoBancaria> findAll(Pageable pageable);

    public ReclamoBancaria findById(Long id);

    public ReclamoBancaria save(ReclamoBancaria reclamobancaria);

    public void delete(Long id);
    
    public BufferedImage redimension(BufferedImage imagen, int width, int height);
    
    public List<ReclamoBancaria> buscarReclamoBancaria(String carnet, Date fechanacimiento);
    
    public Page<ReclamoBancaria> listarReclamoBancaria(Pageable pageable, Long idDepartamento);
    
}
