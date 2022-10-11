package bo.gob.bja.rrhhbackend.implement;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IMedicoDao;
import bo.gob.bja.rrhhbackend.daoSecondary.IMedicoDTODao;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.entitiesSecondary.MedicoDTO;
import bo.gob.bja.rrhhbackend.services.IMedicoService;

@Service
public class MedicoServiceImpl implements IMedicoService {

    @Autowired
    private IMedicoDao medicoDao;

    @Autowired
    private IMedicoDTODao medicoDTODao;

    @Override
    @Transactional(readOnly = true)
    public Page<Medico> findEmpleadoMedico(String nombre, Pageable pageable) {
        return medicoDao.findEmpleadoMedico(nombre, pageable);
    }

    @Override
    public Medico save(Medico medico) {
        return medicoDao.save(medico);
    }

    @Override
    public Medico findById(Long id) {
        return medicoDao.findById(id).orElse(null);
    }

    @Override
    public Page<MedicoDTO> listarMedicos(String nombre, Pageable pageable) {
        return medicoDTODao.listarMedicos(nombre, pageable);
    }
}
