package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.dto.BirtDayEmpleadoDTO;
import bo.gob.bja.rrhhbackend.dto.MunicipioAsignadoDTO;
import bo.gob.bja.rrhhbackend.entities.AsignacionMunicipio;

public interface IAsignacionMunicipioService {
    
    public AsignacionMunicipio findById(Long id);

    public AsignacionMunicipio save(AsignacionMunicipio asignacion_municipio);

    public List<AsignacionMunicipio> findMunicipiosAsignadosMemorandum(Long idMemorandum);

    public void actulaizarItemMunicipio(Long idMunicipio, Long idMemorandum, Long idDetalleOrganigrama);

    public List<AsignacionMunicipio> getMunicipiosActivos(Long idMemorandum);

    public List<MunicipioAsignadoDTO> findMunicipiosAsignados(Long idMemorandum);
}
