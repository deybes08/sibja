package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.Medico;

public interface IMedicoService {
    
    public List<Medico> listMedicosActivos();

    public Medico medicoById(Long IdMedico);
}
