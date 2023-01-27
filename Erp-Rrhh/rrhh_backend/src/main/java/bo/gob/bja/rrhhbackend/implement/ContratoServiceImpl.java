package bo.gob.bja.rrhhbackend.implement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IContratoDao;
import bo.gob.bja.rrhhbackend.entities.Contrato;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.TipoContrato;
import bo.gob.bja.rrhhbackend.services.IContratoService;

@Service
public class ContratoServiceImpl implements IContratoService{
    
    @Autowired
    private IContratoDao contratoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Contrato> findAll(){
        return (List<Contrato>) contratoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Contrato findById(Long id) {
        return contratoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Contrato save(Contrato contrato) {
        return contratoDao.save(contrato);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        contratoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Contrato> findByTipoContratoAndFilePersonal(TipoContrato tipoContrato, FilePersonal filePersonal, Pageable pageable) {
        return contratoDao.findByTipoContratoAndFilePersonalOrderByEstadoDesc(tipoContrato, filePersonal, pageable);
    }

    @Override
    public List<Contrato> findByRutaRespladoIsNullAndFilePersonal(FilePersonal filePersonal) {
        return contratoDao.findByRutaRespladoIsNotNullAndFilePersonal(filePersonal);
    }

    @Override
    public void actulaizarFechaVigencia(LocalDate fechaFin, Long idCondicionLaboral) {
        contratoDao.actulaizarFechaVigencia(fechaFin, idCondicionLaboral);
    }

    @Override
    public Contrato findByEstadoTrue() {
        return contratoDao.findByEstadoTrue();
    }

    @Override
    public List<Contrato> findByIdCondicionLaboralAndEstadoTrue(Long idCondidcionLaboral) {
        return contratoDao.findByIdCondicionLaboralAndEstadoTrue(idCondidcionLaboral);
    }
}
