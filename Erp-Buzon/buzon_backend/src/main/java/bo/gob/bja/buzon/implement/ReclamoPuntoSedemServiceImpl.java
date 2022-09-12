package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.entities.ReclamoBancaria;
import bo.gob.bja.buzon.entities.ReclamoPuntoSedem;
import bo.gob.bja.buzon.services.IReclamoPuntoSedemService;
import bo.gob.bja.buzon.dao.IReclamoPuntoSedemDao;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.sql.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReclamoPuntoSedemServiceImpl implements IReclamoPuntoSedemService {

    @Autowired
    private IReclamoPuntoSedemDao reclamopuntosedemDao;

    @Override
    @Transactional(readOnly = true)
    public Page<ReclamoPuntoSedem> findAll(Pageable page) {
        return (Page<ReclamoPuntoSedem>) reclamopuntosedemDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public ReclamoPuntoSedem findById(Long id) {
        return reclamopuntosedemDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ReclamoPuntoSedem save(ReclamoPuntoSedem reclamo) {
        return reclamopuntosedemDao.save(reclamo);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        reclamopuntosedemDao.deleteById(id);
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
    @Transactional(readOnly = true)
    public List<ReclamoPuntoSedem> buscarReclamo(String carnet, Date fechanacimiento) {
        return reclamopuntosedemDao.buscarReclamo(carnet, fechanacimiento);
    }

    @Override
    public Page<ReclamoPuntoSedem> listarReclamoPuntoSedem(Pageable pageable, Long idDepartamento) {
        return reclamopuntosedemDao.listarReclamoPuntoSedem(pageable, idDepartamento);
    }
}
