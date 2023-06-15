package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.dto.BirtDayEmpleadoDTO;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IEmpleadoService {
    
    public List<Empleado> findAll();

    public Empleado findById(Long id);

    public Empleado save(Empleado empleado);

    public void delete(Long id);

    public Page<Empleado> findEmpleado(String nombre, Pageable pageable);

    public Integer findByNroDocumento(String nroDocumento);

    public Integer findByNroDocumentoAndComplemento(String nroDocumento, String complemento);

    public Integer findByIdTipoDocumento(Integer idTipoDocumento);
    
    public Empleado codigoSiguienteEmpleadoMedico(String nroDocumento);
    
    public Empleado codigoSiguienteEmpleadoAdministrativo(String nroDocumento);

    public List<BirtDayEmpleadoDTO> birtDayEmpleado(Long idInfraestructura);
}