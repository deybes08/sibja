package bo.gob.bja.buzon.implement;

import bo.gob.bja.buzon.entities.ReclamoBancaria;
import bo.gob.bja.buzon.services.IReclamoBancariaService;
import bo.gob.bja.buzon.dao.IReclamoBancariaDao;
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
public class ReclamoBancariaServiceImpl implements IReclamoBancariaService {

    @Autowired
    private IReclamoBancariaDao reclamobancariaDao;

    @Override
    @Transactional(readOnly = true)
    public Page<ReclamoBancaria> findAll(Pageable page) {
        return (Page<ReclamoBancaria>) reclamobancariaDao.findAll(page);
    }

    @Override
    @Transactional(readOnly = true)
    public ReclamoBancaria findById(Long id) {
        return reclamobancariaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ReclamoBancaria save(ReclamoBancaria reclamobancaria) {
        return reclamobancariaDao.save(reclamobancaria);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        reclamobancariaDao.deleteById(id);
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
    public List<ReclamoBancaria> buscarReclamoBancaria(String carnet, Date fechanacimiento) {
        return reclamobancariaDao.buscarReclamoBancaria(carnet, fechanacimiento);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ReclamoBancaria> listarReclamoBancaria(Pageable pageable, Long idDepartamento) {
        return reclamobancariaDao.listarReclamoBancaria(pageable, idDepartamento);
    }

}
