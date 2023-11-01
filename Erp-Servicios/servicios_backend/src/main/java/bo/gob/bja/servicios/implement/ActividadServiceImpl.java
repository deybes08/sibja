package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IActividadDao;
import bo.gob.bja.servicios.entitiesDtos.ActividadDTO;
import bo.gob.bja.servicios.services.IActividadService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ActividadServiceImpl implements IActividadService {
    
    @Autowired
    private IActividadDao actividadDao;
    
    @Override
    public List<ActividadDTO> listaActividades(String codigoMunicipio, Integer mes) {
        
        List<Object[]> datos = actividadDao.listaActividades(codigoMunicipio, mes);
        List<ActividadDTO> actividades = new ArrayList<>();
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        for (Object[] objeto : datos) {
            ActividadDTO actividad = new ActividadDTO();
            
            actividad.setId_actividad(Long.valueOf(objeto[0].toString()));
            actividad.setMedico(objeto[1].toString());
            actividad.setDepartamento(objeto[2].toString());
            actividad.setProvincia(objeto[3].toString());
            actividad.setMunicipio(objeto[4].toString());
            actividad.setDesde(LocalDate.parse(objeto[5].toString(), formatter));            
            actividad.setTotal_paquetes(Integer.valueOf(objeto[6].toString()));            
            
            actividades.add(actividad);
        }
        return actividades;
    }
    
}
