package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.entities.BeneficiarioCondicion;

public interface IBeneficiarioCondicionService {
    
    public List<BeneficiarioCondicion> findAll();

    public BeneficiarioCondicion findById(Long id);

    public BeneficiarioCondicion save(BeneficiarioCondicion beneficiarioCondicion);

    public void delete(Long id);

    public BeneficiarioCondicion devBeneficiarioCondicionIdpersona(Long idpersona);

}
