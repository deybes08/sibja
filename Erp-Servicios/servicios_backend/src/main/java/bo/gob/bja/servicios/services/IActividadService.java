package bo.gob.bja.servicios.services;

import bo.gob.bja.servicios.entities.Actividad;
import bo.gob.bja.servicios.entitiesDtos.ActividadDTO;
import java.util.List;

public interface IActividadService {

    public List<ActividadDTO> listaActividades(String codigoMunicipio, Integer mes, Integer gestion);

    public Actividad findByIdActividad(Long idActividad);
}
