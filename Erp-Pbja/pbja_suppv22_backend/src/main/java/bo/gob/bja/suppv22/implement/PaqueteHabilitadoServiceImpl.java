package bo.gob.bja.suppv22.implement;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.IPaqueteHabilitadoDao;
import bo.gob.bja.suppv22.dto.BeneficiarioHabilitado;
import bo.gob.bja.suppv22.entities.ControlSubsidio;
import bo.gob.bja.suppv22.entities.PaqueteHabilitado;
import bo.gob.bja.suppv22.services.IPaqueteHabilitadoService;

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

            beneficiarioHabilitado.setCodigo_paquete_habilitado(Long.parseLong(objeto[0].toString()));
            beneficiarioHabilitado.setTipo_paquete(objeto[1].toString());
            beneficiarioHabilitado.setNumero_formulario(objeto[2].toString());
            beneficiarioHabilitado.setMes_gestacion(Integer.parseInt(objeto[3].toString()));
            beneficiarioHabilitado.setFecha_control_medico(objeto[4].toString());
            beneficiarioHabilitado.setFecha_limite_del(objeto[5].toString());
            beneficiarioHabilitado.setFecha_limite_al(objeto[6].toString());
            beneficiarioHabilitado.setMunicipio(objeto[7].toString());
            beneficiarioHabilitado.setBeneficiario_documento_identidad(objeto[8].toString());
            beneficiarioHabilitado.setBeneficiario_complemento(objeto[9].toString());
            beneficiarioHabilitado.setBeneficiario_expedido(objeto[10].toString());
            beneficiarioHabilitado.setBeneficiario_nombres(objeto[11].toString());
            beneficiarioHabilitado.setBeneficiario_primer_apellido(objeto[12].toString());
            beneficiarioHabilitado.setBeneficiario_segundo_apellido(objeto[13].toString());
            beneficiarioHabilitado.setBeneficiario_tercer_apellido(objeto[14].toString());
            beneficiarioHabilitado.setBeneficiario_fecha_nacimiento(objeto[15].toString());
            beneficiarioHabilitado.setPersona_autorizada_documento_identidad(objeto[16].toString());
            beneficiarioHabilitado.setPersona_autorizada_fecha_nacimiento(objeto[17].toString());
            beneficiarioHabilitado.setPersona_autorizada_nombre_completo(objeto[18].toString());
            beneficiarioHabilitado.setMedico_nombre_completo(objeto[19].toString());


            beneficiariosHabilitados.add(beneficiarioHabilitado);
        }
        return beneficiariosHabilitados;
    }
}
