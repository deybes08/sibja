package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.entitiesDtos.ActividadBeneficiariaDTO;
import java.util.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import bo.gob.bja.servicios.services.IActividadBeneficiariaService;
import bo.gob.bja.servicios.dao.IActividadBeneficiariaDao;

@Service
public class ActividadBeneficiariaServiceImpl implements IActividadBeneficiariaService{
    
    @Autowired
    private IActividadBeneficiariaDao actividadBeneficiarioDao;
    
    @Override
    public List<ActividadBeneficiariaDTO> beneficiariasHabilitadasActividades(String codigoMunicipio,Date fechaBrigada) {

        List<Object[]> datos = actividadBeneficiarioDao.beneficiariasHabilitadasActividades(codigoMunicipio,fechaBrigada);
        List<ActividadBeneficiariaDTO> paqueteHabilitados = new ArrayList<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
         
        for (Object[] objeto : datos) {
            ActividadBeneficiariaDTO paqueteHabilitado = new ActividadBeneficiariaDTO();
            
            paqueteHabilitado.setCodigo_paquete_habilitado(Long.valueOf(objeto[0].toString()));
            paqueteHabilitado.setNro_cedula(objeto[1].toString());
            paqueteHabilitado.setId_expedido(objeto[2].toString());
            paqueteHabilitado.setExpedido(objeto[3].toString());
            paqueteHabilitado.setNombres(objeto[4].toString());
            paqueteHabilitado.setApellido_paterno(objeto[5].toString());
            paqueteHabilitado.setApellido_materno(objeto[6].toString());
            paqueteHabilitado.setTercer_ap(objeto[7].toString());            
            paqueteHabilitado.setFecha_nacimiento(LocalDate.parse(objeto[8].toString(), formatter));
            paqueteHabilitado.setFecha_control(LocalDate.parse(objeto[9].toString(), formatter));
            paqueteHabilitado.setMes_gestacion(Integer.valueOf(objeto[10].toString()));
            paqueteHabilitado.setNombre_medico(objeto[11].toString());
            paqueteHabilitado.setBoleta_control(objeto[12].toString());
            paqueteHabilitado.setTipo_subsidio(objeto[13].toString());

            paqueteHabilitados.add(paqueteHabilitado);
        }
        return paqueteHabilitados;
    }
    
}
