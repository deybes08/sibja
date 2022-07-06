package bo.gob.bja.pbja.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.pbja.entities.TipoBeneficiario;

public interface ITipoBeneficiarioService {
    
    public List<TipoBeneficiario> findAll();

    public TipoBeneficiario findById(Long id);

    public TipoBeneficiario save(TipoBeneficiario tipoBeneficiario);

    public void delete(Long id); 

    public Page<TipoBeneficiario> findTipoBeneficiarioByDescripcion(String descripcion, Pageable pageable);
}
