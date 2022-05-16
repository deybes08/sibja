package bo.gob.bja.rrhhbackend.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Medico;

public interface IMedicoService {

    public Medico findById(Long id);

    public Medico save(Medico medico);
    
    public Page<Medico> findEmpleadoMedico(String nombre, Pageable pageable);
}
