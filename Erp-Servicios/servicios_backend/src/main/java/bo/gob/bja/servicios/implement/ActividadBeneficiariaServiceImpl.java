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
    public List<ActividadBeneficiariaDTO> beneficiariasHabilitadasActividades(Long idDoctor,Long idMunicipio,Date fechaBrigada) {

        List<Object[]> datos = actividadBeneficiarioDao.beneficiariasHabilitadasActividades(idDoctor,idMunicipio,fechaBrigada);
        List<ActividadBeneficiariaDTO> paqueteHabilitados = new ArrayList<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
         
        for (Object[] objeto : datos) {
            ActividadBeneficiariaDTO paqueteHabilitado = new ActividadBeneficiariaDTO();

            paqueteHabilitado.setNro_cedula(objeto[0].toString());
            paqueteHabilitado.setId_expedido(objeto[1].toString());
            paqueteHabilitado.setExpedido(objeto[2].toString());
            paqueteHabilitado.setNombres(objeto[3].toString());
            paqueteHabilitado.setApellido_paterno(objeto[4].toString());
            paqueteHabilitado.setApellido_materno(objeto[5].toString());
            paqueteHabilitado.setTercer_ap(objeto[6].toString());            
            paqueteHabilitado.setFecha_nacimiento(LocalDate.parse(objeto[7].toString(), formatter));
            paqueteHabilitado.setFecha_control(LocalDate.parse(objeto[8].toString(), formatter));
            paqueteHabilitado.setMes_gestacion(Integer.valueOf(objeto[9].toString()));
            paqueteHabilitado.setNombre_medico(objeto[10].toString());
            paqueteHabilitado.setBoleta_control(objeto[11].toString());
            paqueteHabilitado.setId_tiposubsidio(Long.valueOf(objeto[12].toString()));

            paqueteHabilitados.add(paqueteHabilitado);
        }
        return paqueteHabilitados;
    }
    
}
