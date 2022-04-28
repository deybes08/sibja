package bo.gob.bja.pbja.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbja.daoSecondary.IMedicoDao;
import bo.gob.bja.pbja.entitiesSecondary.Medico;
import bo.gob.bja.pbja.services.IMedicoService;

@Service
public class MedicoServiceImpl implements IMedicoService{
    
    @Autowired
    private IMedicoDao medicoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Medico> listMedicosActivos(){
        return (List<Medico>) medicoDao.listMedicosActivos();
    }

    @Override
    public Medico medicoById(Long IdMedico) {
        return (Medico) medicoDao.medicoById(IdMedico);
    }
}
