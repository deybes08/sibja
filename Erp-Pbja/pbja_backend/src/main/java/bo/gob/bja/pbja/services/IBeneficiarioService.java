package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Beneficiario;

public interface IBeneficiarioService {
    
    public List<Beneficiario> findAll();

    public Beneficiario findById(Long id);

    public Beneficiario save(Beneficiario beneficiario);

    public void delete(Long id);
}
