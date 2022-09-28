package bo.gob.bja.pbja.implement;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.joda.time.LocalDate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.dao.IPaqueteHabilitadoDao;
import bo.gob.bja.pbja.dto.BeneficiarioHabilitado;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;
import bo.gob.bja.pbja.services.IPaqueteHabilitadoService;

@Service
public class PaqueteHabilitadoServiceImpl implements IPaqueteHabilitadoService{
    
    @Autowired
    private IPaqueteHabilitadoDao paqueteHabilitadoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<PaqueteHabilitado> findAll(){
        return (List<PaqueteHabilitado>) paqueteHabilitadoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public PaqueteHabilitado findById(Long id) {
        return paqueteHabilitadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado) {
        return paqueteHabilitadoDao.save(paqueteHabilitado);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        paqueteHabilitadoDao.deleteById(id);
    }

    // @Override
    // public List<Paquete> findByPaquete(Paquete paquete) {
    //     return paqueteHabilitadoDao.findByPaquete(paquete);
    // }

    @Override
    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio) {
        return paqueteHabilitadoDao.findByControlSubsidio(controlSubsidio);
    }

    @Override
    public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario) {
        return paqueteHabilitadoDao.devPaqueteHabilitado(idBeneficiario);
    }

    @Override
    public List<BeneficiarioHabilitado> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento) {

        List<Object[]> datos = paqueteHabilitadoDao.paqueteHabilitadoASedem(nroDocumento, fechaNacimiento);
        List<BeneficiarioHabilitado> beneficiariosHabilitados = new ArrayList<BeneficiarioHabilitado>();

        for (Object[] objeto: datos) {
            BeneficiarioHabilitado beneficiarioHabilitado = new BeneficiarioHabilitado();

            beneficiarioHabilitado.setNro_ticket(Long.parseLong(objeto[0].toString()));
            beneficiarioHabilitado.setNro_celuda(objeto[1].toString());
            beneficiarioHabilitado.setComplemento(objeto[2].toString());
            beneficiarioHabilitado.setExtension(objeto[3].toString());
            beneficiarioHabilitado.setNombres(objeto[4].toString());
            beneficiarioHabilitado.setPrimer_apellido(objeto[5].toString());
            beneficiarioHabilitado.setSegundo_apellido(objeto[6].toString());
            beneficiarioHabilitado.setFecha_nacimiento(objeto[7].toString());
            beneficiarioHabilitado.setFecha_control_medico(objeto[8].toString());
            beneficiarioHabilitado.setNro_paquete(Integer.parseInt(objeto[9].toString()));
            beneficiarioHabilitado.setCi_titular(objeto[10].toString());
            beneficiarioHabilitado.setFecha_nacimiento_titular(objeto[11].toString());
            beneficiarioHabilitado.setNombre_completo_titular(objeto[12].toString());

            beneficiariosHabilitados.add(beneficiarioHabilitado);
        }
        return beneficiariosHabilitados;
    }
}
