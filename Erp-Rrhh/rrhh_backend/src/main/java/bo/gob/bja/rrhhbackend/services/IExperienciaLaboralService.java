package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.ExperienciaLaboral;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.awt.image.BufferedImage;
import java.util.List;

public interface IExperienciaLaboralService {

    public List<ExperienciaLaboral> findAll();

    public ExperienciaLaboral findById(Long id);

    public ExperienciaLaboral save(ExperienciaLaboral experienciaLaboral);

    public void delete(Long id);

    public Page<ExperienciaLaboral> findByExperienciaLaboralAndFilePersonal(String nombreCargo, Long idFilePersonal, Pageable pageable);

    public BufferedImage redimension(BufferedImage imagen, int width, int height);

    public List<ExperienciaLaboral> findByIdPersona(Long idPersona);

}
