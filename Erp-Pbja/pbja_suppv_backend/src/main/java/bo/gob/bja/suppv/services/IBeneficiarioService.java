package bo.gob.bja.suppv.services;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import bo.gob.bja.suppv.entities.Beneficiario;

public interface IBeneficiarioService {

    public Beneficiario save(Beneficiario beneficario);

    public List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento);

    public Beneficiario findById(Long id);

    public void delete(Long id);

    public List<Beneficiario> findAll();

    public String findByIdPersona(Long idPersona);

    public Beneficiario findPersonaBeneficiaria(String nroDocumento);

    public Beneficiario findBeneficiarioRegistrado(String nroDocumento, String complemento, LocalDate fechaNacimiento);
}
