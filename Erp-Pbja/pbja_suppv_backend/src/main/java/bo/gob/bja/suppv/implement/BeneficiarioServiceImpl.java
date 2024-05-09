package bo.gob.bja.suppv.implement;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv.dao.IBeneficiarioDao;
import bo.gob.bja.suppv.entities.Beneficiario;
import bo.gob.bja.suppv.services.IBeneficiarioService;

@Service
public class BeneficiarioServiceImpl implements IBeneficiarioService{
    
    @Autowired
    private IBeneficiarioDao beneficiarioDao;

    
    @Override
    @Transactional(readOnly = true)
    public List<Beneficiario> findAll(){
        return (List<Beneficiario>) beneficiarioDao.findAll();
    }

    @Override
    @Transactional
    public Beneficiario save(Beneficiario beneficario) {
        return beneficiarioDao.save(beneficario);
    }

    @Override
    @Transactional
    public List<Beneficiario> findByDocumentoAndFechaNacimiento(String nroDocumento, Date fechaNacimiento) {
        return beneficiarioDao.findByDocumentoAndFechaNacimiento(nroDocumento, fechaNacimiento);
    }

    @Override
    @Transactional
    public Beneficiario findById(Long id) {
        return beneficiarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        beneficiarioDao.deleteById(id);
    }

    @Override
    @Transactional
    public String  findByIdPersona(Long idPersona) {
        return beneficiarioDao.findByIdPersona(idPersona);
    }

    @Override
    public Beneficiario findPersonaBeneficiaria(String nroDocumento) {
        return beneficiarioDao.findPersonaBeneficiaria(nroDocumento);
    }

    @Override
    public Beneficiario findBeneficiarioRegistrado(String nroDocumento, String complemento,
            LocalDate fechaNacimiento) {
        return beneficiarioDao.findBeneficiarioRegistrado(nroDocumento, complemento, fechaNacimiento);
    }
}
