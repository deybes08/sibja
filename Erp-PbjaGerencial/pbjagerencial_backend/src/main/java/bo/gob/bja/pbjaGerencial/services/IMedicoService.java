package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Medico;

public interface IMedicoService {
    
    public List<Medico> listMedicosActivos();

    public Medico medicoById(Long IdMedico);
    
    public List<Medico> listMedicos();
    
    public List<Medico> listMedicosEstableciemiento(Long idEstablecimientoSalud);
}
