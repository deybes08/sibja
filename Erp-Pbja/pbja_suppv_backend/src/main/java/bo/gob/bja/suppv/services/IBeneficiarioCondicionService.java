package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.BeneficiarioCondicion;

public interface IBeneficiarioCondicionService {
    
    public BeneficiarioCondicion save(BeneficiarioCondicion beneficarioCondicion);

    public BeneficiarioCondicion findBeneficiarioCondicionActive(Long idPersona);
}
