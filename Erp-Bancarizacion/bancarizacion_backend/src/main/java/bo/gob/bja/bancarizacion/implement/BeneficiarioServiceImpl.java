package bo.gob.bja.bancarizacion.implement;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.dao.IBeneficiarioDao;
import bo.gob.bja.bancarizacion.entities.Beneficiario;
import bo.gob.bja.bancarizacion.services.IBeneficiarioService;

@Service
public class BeneficiarioServiceImpl  implements IBeneficiarioService{
	
	@Autowired
	private IBeneficiarioDao beneficiarioDao;

    @Override
    @Transactional(readOnly = true)
	public List<Beneficiario> findAll() {
        return (List<Beneficiario>) beneficiarioDao.findAll();
	}

    @Override
    @Transactional
	public Beneficiario findById(Long id) {
        return beneficiarioDao.findById(id).orElse(null);
	}

    @Override
    @Transactional
	public Beneficiario save(Beneficiario beneficiario) {
        return beneficiarioDao.save(beneficiario);
	}

    @Override
    @Transactional
	public void delete(Long id) {
    	beneficiarioDao.deleteById(id);		
	}

    @Override
    @Transactional(readOnly = true)
	public Page<Beneficiario> findAllBeneficiarios(Pageable pageable, String busqueda, Boolean verificado,String departamento, Long idusuario) {
    	return beneficiarioDao.findAllBeneficiarios(pageable, busqueda, verificado, departamento, idusuario);
	}

	@Override
    @Transactional(readOnly = true)
	public Beneficiario findByIdAndCodigoUnico(Long id,Long codigoUnico) {
		return beneficiarioDao.findByIdAndCodigoUnico(id, codigoUnico);
	}

    @Override
    @Transactional(readOnly = true)
	public Page<Beneficiario> findAllBeneficiariosObservados(Pageable pageable, String busqueda) {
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

    @Override
    public Beneficiario findBeneficiaria(String nroDocumento) {
        return beneficiarioDao.findBeneficiaria(nroDocumento);
    }
}
