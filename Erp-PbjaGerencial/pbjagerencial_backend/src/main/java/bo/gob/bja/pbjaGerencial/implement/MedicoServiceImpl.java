package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.daoSecondary.IMedicoDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.Medico;
import bo.gob.bja.pbjaGerencial.services.IMedicoService;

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
    @Transactional(readOnly = true)
    public Medico medicoById(Long IdMedico) {
        return (Medico) medicoDao.medicoById(IdMedico);
    }

	@Override
    @Transactional(readOnly = true)
	public List<Medico> listMedicos() {
        return (List<Medico>) medicoDao.listMedicos();
	}

	@Override
    @Transactional(readOnly = true)
	public List<Medico> listMedicosEstableciemiento(Long idEstablecimientoSalud) {
        return (List<Medico>) medicoDao.listMedicosEstableciemiento(idEstablecimientoSalud);
	}
}
