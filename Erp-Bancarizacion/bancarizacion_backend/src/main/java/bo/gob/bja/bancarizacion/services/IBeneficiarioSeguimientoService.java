package bo.gob.bja.bancarizacion.services;

import java.util.List;

import bo.gob.bja.bancarizacion.entities.BeneficiarioSeguimiento;

public interface IBeneficiarioSeguimientoService {
    
    public List<BeneficiarioSeguimiento> findAll();

	public BeneficiarioSeguimiento findById(Long id);

	public BeneficiarioSeguimiento save(BeneficiarioSeguimiento beneficiarioSeguimiento);

	public void delete(Long id);
}
