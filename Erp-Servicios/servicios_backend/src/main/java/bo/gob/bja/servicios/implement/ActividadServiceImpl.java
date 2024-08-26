package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IActividadDao;
import bo.gob.bja.servicios.entities.Actividad;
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
    public List<ActividadDTO> listaActividades(String codigoMunicipio, Integer mes, Integer gestion) {

        List<Object[]> datos = actividadDao.listaActividades(codigoMunicipio, mes, gestion);
        List<ActividadDTO> actividades = new ArrayList<>();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (Object[] objeto : datos) {
            ActividadDTO actividad = new ActividadDTO();

            actividad.setId_brigada(Long.valueOf(objeto[0].toString()));
            actividad.setMedico(objeto[1].toString());
            actividad.setDepartamento(objeto[2].toString());
            actividad.setProvincia(objeto[3].toString());
            actividad.setMunicipio(objeto[4].toString());
            actividad.setFecha_brigada(LocalDate.parse(objeto[5].toString(), formatter));

            actividad.setCodigo_departamento(objeto[6].toString());
            actividad.setCodigo_provincia(objeto[7].toString());
            actividad.setCodigo_municipio(objeto[8].toString());

            actividad.setTotal_beneficiarias(Integer.valueOf(objeto[9].toString()));
            actividad.setTipo_brigada(objeto[10].toString());

            actividades.add(actividad);
        }
        return actividades;
    }

    @Override
    public Actividad findByIdActividad(Long idActividad) {
        return actividadDao.findByIdActividad(idActividad);
    }

}
