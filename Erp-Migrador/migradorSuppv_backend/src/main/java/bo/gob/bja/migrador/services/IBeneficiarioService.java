package bo.gob.bja.migrador.services;

import java.sql.Date;
import java.util.List;

import bo.gob.bja.migrador.entities.Beneficiario;

public interface IBeneficiarioService {

    public Beneficiario save(Beneficiario beneficario);

    public List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);

    public Beneficiario findById(Long id);

    public void delete(Long id);

    public List<Beneficiario> findAll();
}
