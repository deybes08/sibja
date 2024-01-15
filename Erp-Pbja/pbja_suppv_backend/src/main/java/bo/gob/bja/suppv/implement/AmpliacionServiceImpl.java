package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IAmpliacionDao;
import bo.gob.bja.suppv.entities.Ampliacion;
import bo.gob.bja.suppv.services.IAmpliacionService;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AmpliacionServiceImpl implements IAmpliacionService {

    @Autowired
    private IAmpliacionDao ampliacionDao;

    @Override
    public List<Ampliacion> findAll() {
        return ampliacionDao.findAll();
    }

    @Override
    public Ampliacion findById(Long id) {
        return ampliacionDao.findById(id).orElse(null);
    }

    @Override
    public Ampliacion save(Ampliacion ampliacion) {
        return ampliacionDao.save(ampliacion);
    }

    @Override
    public void delete(Long id) {
        ampliacionDao.deleteById(id);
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
    public List<Ampliacion> findByIdPaquete(Long id) {
        return ampliacionDao.findByIdPaquete(id);
    }

}
