package bo.gob.bja.pbja.implement;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IBeneficiarioBancarizacionDao;
import bo.gob.bja.pbja.entities.BeneficiarioBancarizacion;
import bo.gob.bja.pbja.services.IBeneficiarioBancarizacionService;

@Service
public class BeneficiarioBancarizacionServiceImpl implements IBeneficiarioBancarizacionService{
/*	
	@Autowired
	private IBeneficiarioBancarizacionDao beneficiarioDao;

    @Override
    @Transactional(readOnly = true)
	public List<BeneficiarioBancarizacion> findAll() {
        return (List<BeneficiarioBancarizacion>) beneficiarioDao.findAll();
	}

    @Override
    @Transactional
	public BeneficiarioBancarizacion findById(Long id) {
        return beneficiarioDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public BeneficiarioBancarizacion save(BeneficiarioBancarizacion beneficiarioBancarizacion) {
        return beneficiarioDao.save(beneficiarioBancarizacion);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	beneficiarioDao.deleteById(id);		
	}

    @Override
    @Transactional(readOnly = true)
	public Page<BeneficiarioBancarizacion> findAllBeneficiarios(Pageable pageable, String busqueda, Boolean verificado, String departamento) {
    	return beneficiarioDao.findAllBeneficiarios(pageable,busqueda,verificado,departamento);
	}

	@Override
    @Transactional(readOnly = true)
	public BeneficiarioBancarizacion findByIdAndCodigoUnico(Long id,Long codigoUnico) {
		return beneficiarioDao.findByIdAndCodigoUnico(id, codigoUnico);
	}

    @Override
    @Transactional(readOnly = true)
	public Page<BeneficiarioBancarizacion> findAllBeneficiariosObservados(Pageable pageable, String busqueda) {
    	return beneficiarioDao.findAllBeneficiariosObservados(pageable, busqueda);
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
*/
}
