package bo.gob.bja.bancarizacion.services;

import java.awt.image.BufferedImage;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.bancarizacion.entities.Beneficiario;

public interface IBeneficiarioService {

	public List<Beneficiario> findAll();

	public Beneficiario findById(Long id);

	public Beneficiario save(Beneficiario beneficiario);

	public void delete(Long id);

	public Page<Beneficiario> findAllBeneficiarios(Pageable pageable, String busqueda, Boolean verificado, String departamento, Long idusuario);
		
    public Beneficiario findByIdAndCodigoUnico(Long id,Long codigoUnico);
    
    public Page<Beneficiario> findAllBeneficiariosObservados(Pageable pageable, String busqueda);
    
    public BufferedImage redimension(BufferedImage imagen, int width, int height);

	public Beneficiario findBeneficiaria(String nroDocumento); 
}
