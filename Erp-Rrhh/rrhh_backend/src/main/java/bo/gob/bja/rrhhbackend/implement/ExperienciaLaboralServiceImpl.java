package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IExperienciaLaboralDao;
import bo.gob.bja.rrhhbackend.entities.ExperienciaLaboral;
import bo.gob.bja.rrhhbackend.services.IExperienciaLaboralService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;

@Service
public class ExperienciaLaboralServiceImpl implements IExperienciaLaboralService {

    @Autowired
    private IExperienciaLaboralDao experienciaLaboralDao;

    @Override
    @Transactional(readOnly = true)
    public List<ExperienciaLaboral> findAll() {
        return (List<ExperienciaLaboral>) experienciaLaboralDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ExperienciaLaboral findById(Long id) {
        return experienciaLaboralDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ExperienciaLaboral save(ExperienciaLaboral experienciaLaboral) {
        return experienciaLaboralDao.save(experienciaLaboral);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        experienciaLaboralDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ExperienciaLaboral> findByExperienciaLaboralAndFilePersonal(String nombreCargo, Long idFilePersonal, Pageable pageable) {
        return experienciaLaboralDao.findByExperienciaLaboralAndFilePersonal(nombreCargo, idFilePersonal, pageable);
    }

    @Override
    public BufferedImage redimension(BufferedImage imagen, int width, int height) {
        int w = imagen.getWidth();
        int h = imagen.getHeight();
        BufferedImage imagenRedimensionada = new BufferedImage(width, height, imagen.getType());
        Graphics2D g = imagenRedimensionada.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g.drawImage(imagen, 0, 0, width, height, 0, 0, w, h, null);
        g.dispose();
        return imagenRedimensionada;
    }

    @Override
    public List<ExperienciaLaboral> findByIdPersona(Long idPersona) {
        return experienciaLaboralDao.findByIdPersona(idPersona) ;
    }

}
