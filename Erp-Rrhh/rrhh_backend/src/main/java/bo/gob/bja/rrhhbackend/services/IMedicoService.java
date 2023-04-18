package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.dto.MedicoAsignacionDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.dto.MedicoDTO;

public interface IMedicoService {

    public Medico findById(Long id);

    public Medico save(Medico medico);
    
    public Page<Medico> findEmpleadoMedico(String nombre, Pageable pageable);
    
    public Page<MedicoDTO> listarMedicos(String nombre, Pageable pageable);
    
    public Page<MedicoDTO> listarMedicosActivos(String nombre, Pageable pageable);
    
    public Page<MedicoDTO> listarMedicosPasivos(String nombre, Pageable pageable);
        
    public Page<MedicoAsignacionDTO> listarMedicosInfraestructuraAsignacion(String nombre, Pageable pageable, Long iduo);
    
    public Page<MedicoDTO> listarMedicosInfraestructura(String nombre, Pageable pageable, Long iduo);
    
    public Page<MedicoDTO> listarMedicosInfraestructuraSinCondicion(String nombre, Pageable pageable);
    
}
