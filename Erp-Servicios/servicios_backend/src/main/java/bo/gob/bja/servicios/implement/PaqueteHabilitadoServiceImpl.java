package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IPaqueteHabilitadoDao;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entitiesDtos.PaqueteHabilitadosDTO;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaqueteHabilitadoServiceImpl implements IPaqueteHabilitadoService {

    @Autowired
    private IPaqueteHabilitadoDao paqueteHabilitadoDao;

    @Override
    public List<PaqueteHabilitadosDTO> paqueteHabilitadoASedem(String nroDocumento, Date fechaNacimiento) {

        List<Object[]> datos = paqueteHabilitadoDao.paqueteHabilitadoASedem(nroDocumento, fechaNacimiento);
        List<PaqueteHabilitadosDTO> paqueteHabilitados = new ArrayList<>();

        for (Object[] objeto : datos) {
            PaqueteHabilitadosDTO paqueteHabilitado = new PaqueteHabilitadosDTO();

            paqueteHabilitado.setCodigo_paquete_habilitado(Long.valueOf(objeto[0].toString()));
            paqueteHabilitado.setTipo_paquete(objeto[1].toString());
            paqueteHabilitado.setNumero_formulario(objeto[2].toString());
            paqueteHabilitado.setMes_gestacion(Integer.valueOf(objeto[3].toString()));
            paqueteHabilitado.setFecha_control_medico(objeto[4].toString());
            paqueteHabilitado.setFecha_limite_del(objeto[5].toString());
            paqueteHabilitado.setFecha_limite_al(objeto[6].toString());
            paqueteHabilitado.setCodigo_municipio(objeto[7].toString());
            paqueteHabilitado.setMunicipio(objeto[8].toString());
            paqueteHabilitado.setBeneficiario_documento_identidad(objeto[9].toString());
            paqueteHabilitado.setBeneficiario_complemento(objeto[10].toString());
            paqueteHabilitado.setBeneficiario_expedido(objeto[11].toString());
            paqueteHabilitado.setBeneficiario_nombres(objeto[12].toString());
            paqueteHabilitado.setBeneficiario_primer_apellido(objeto[13].toString());
            paqueteHabilitado.setBeneficiario_segundo_apellido(objeto[14].toString());
            paqueteHabilitado.setBeneficiario_tercer_apellido(objeto[15].toString());
            paqueteHabilitado.setBeneficiario_fecha_nacimiento(objeto[16].toString());
            paqueteHabilitado.setPersona_autorizada_documento_identidad(objeto[17].toString());
            paqueteHabilitado.setPersona_autorizada_fecha_nacimiento(objeto[18].toString());
            paqueteHabilitado.setPersona_autorizada_nombre_completo(objeto[19].toString());
            paqueteHabilitado.setMedico_nombre_completo(objeto[20].toString());
            paqueteHabilitado.setNumero_paquete(Integer.valueOf(objeto[21].toString()));

            paqueteHabilitados.add(paqueteHabilitado);
        }
        return paqueteHabilitados;
    }

    @Override
    public PaqueteHabilitado findById(Long id) {
        return paqueteHabilitadoDao.findById(id).orElse(null);
    }

    @Override
    public PaqueteHabilitado save(PaqueteHabilitado paqueteHabilitado) {
        return paqueteHabilitadoDao.save(paqueteHabilitado);
    }

    @Override
    public PaqueteHabilitado verificarPaqueteEntregado(Long id) {
        return paqueteHabilitadoDao.verificarPaqueteEntregado(id);
    }

    @Override
    public List<PaqueteHabilitadosDTO> paqueteHabilitadoBrigada(Long idActividad) {
        
        List<Object[]> datos = paqueteHabilitadoDao.paqueteHabilitadoBrigada(idActividad);
        List<PaqueteHabilitadosDTO> paqueteHabilitados = new ArrayList<>();

        for (Object[] objeto : datos) {
            PaqueteHabilitadosDTO paqueteHabilitado = new PaqueteHabilitadosDTO();

            paqueteHabilitado.setCodigo_paquete_habilitado(Long.valueOf(objeto[0].toString()));
            paqueteHabilitado.setTipo_paquete(objeto[1].toString());
            paqueteHabilitado.setNumero_formulario(objeto[2].toString());
            paqueteHabilitado.setMes_gestacion(Integer.valueOf(objeto[3].toString()));
            paqueteHabilitado.setFecha_control_medico(objeto[4].toString());
            paqueteHabilitado.setFecha_limite_del(objeto[5].toString());
            paqueteHabilitado.setFecha_limite_al(objeto[6].toString());
            paqueteHabilitado.setCodigo_municipio(objeto[7].toString());
            paqueteHabilitado.setMunicipio(objeto[8].toString());
            paqueteHabilitado.setBeneficiario_documento_identidad(objeto[9].toString());
            paqueteHabilitado.setBeneficiario_complemento(objeto[10].toString());
            paqueteHabilitado.setBeneficiario_expedido(objeto[11].toString());
            paqueteHabilitado.setBeneficiario_nombres(objeto[12].toString());
            paqueteHabilitado.setBeneficiario_primer_apellido(objeto[13].toString());
            paqueteHabilitado.setBeneficiario_segundo_apellido(objeto[14].toString());
            paqueteHabilitado.setBeneficiario_tercer_apellido(objeto[15].toString());
            paqueteHabilitado.setBeneficiario_fecha_nacimiento(objeto[16].toString());
            paqueteHabilitado.setPersona_autorizada_documento_identidad(objeto[17].toString());
            paqueteHabilitado.setPersona_autorizada_fecha_nacimiento(objeto[18].toString());
            paqueteHabilitado.setPersona_autorizada_nombre_completo(objeto[19].toString());
            paqueteHabilitado.setMedico_nombre_completo(objeto[20].toString());
            paqueteHabilitado.setNumero_paquete(Integer.valueOf(objeto[21].toString()));

            paqueteHabilitados.add(paqueteHabilitado);
        }
        return paqueteHabilitados;
    }

    @Override
    public List<PaqueteHabilitado> verificarBrigada(Long idPaquete) {
        return paqueteHabilitadoDao.verificarBrigada(idPaquete);
    }

    @Override
    public List<PaqueteHabilitadosDTO> allPaquetesHabilitados(String nroDocumento, Date fechaNacimiento) {
        List<Object[]> datos = paqueteHabilitadoDao.allPaquetesHabilitados(nroDocumento, fechaNacimiento);
        
        List<PaqueteHabilitadosDTO> paqueteHabilitados = new ArrayList<>();

        for (Object[] objeto : datos) {
            PaqueteHabilitadosDTO paqueteHabilitado = new PaqueteHabilitadosDTO();

            paqueteHabilitado.setCodigo_paquete_habilitado(Long.valueOf(objeto[0].toString()));
            paqueteHabilitado.setTipo_paquete(objeto[1].toString());
            paqueteHabilitado.setNumero_formulario(objeto[2].toString());
            paqueteHabilitado.setMes_gestacion(Integer.valueOf(objeto[3].toString()));
            paqueteHabilitado.setFecha_control_medico(objeto[4].toString());
            paqueteHabilitado.setFecha_limite_del(objeto[5].toString());
            paqueteHabilitado.setFecha_limite_al(objeto[6].toString());
            paqueteHabilitado.setCodigo_municipio(objeto[7].toString());
            paqueteHabilitado.setMunicipio(objeto[8].toString());
            paqueteHabilitado.setBeneficiario_documento_identidad(objeto[9].toString());
            paqueteHabilitado.setBeneficiario_complemento(objeto[10].toString());
            paqueteHabilitado.setBeneficiario_expedido(objeto[11].toString());
            paqueteHabilitado.setBeneficiario_nombres(objeto[12].toString());
            paqueteHabilitado.setBeneficiario_primer_apellido(objeto[13].toString());
            paqueteHabilitado.setBeneficiario_segundo_apellido(objeto[14].toString());
            paqueteHabilitado.setBeneficiario_tercer_apellido(objeto[15].toString());
            paqueteHabilitado.setBeneficiario_fecha_nacimiento(objeto[16].toString());
            paqueteHabilitado.setPersona_autorizada_documento_identidad(objeto[17].toString());
            paqueteHabilitado.setPersona_autorizada_fecha_nacimiento(objeto[18].toString());
            paqueteHabilitado.setPersona_autorizada_nombre_completo(objeto[19].toString());
            paqueteHabilitado.setMedico_nombre_completo(objeto[20].toString());
            paqueteHabilitado.setNumero_paquete(Integer.valueOf(objeto[21].toString()));

            paqueteHabilitados.add(paqueteHabilitado);
        }
        return paqueteHabilitados;
    }

    @Override
    public List<PaqueteHabilitado> verificarBrigadaActualParaEntrega(LocalDate fechaEntrega, Long idPaquete) {
        return paqueteHabilitadoDao.verificarBrigadaActualParaEntrega(fechaEntrega, idPaquete);
    }

}
