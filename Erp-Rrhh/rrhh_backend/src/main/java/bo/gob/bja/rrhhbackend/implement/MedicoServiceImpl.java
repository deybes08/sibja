package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IMedicoAsignacionDTODao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IMedicoDao;
import bo.gob.bja.rrhhbackend.dao.IMedicoDTODao;
import bo.gob.bja.rrhhbackend.dto.MedicoAsignacionDTO;
import bo.gob.bja.rrhhbackend.entities.Medico;
import bo.gob.bja.rrhhbackend.dto.MedicoDTO;
import bo.gob.bja.rrhhbackend.services.IMedicoService;

@Service
public class MedicoServiceImpl implements IMedicoService {

    @Autowired
    private IMedicoDao medicoDao;

    @Autowired
    private IMedicoDTODao medicoDTODao;

    @Autowired
    private IMedicoAsignacionDTODao medicoAsignacionDTODao;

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
    @Transactional(readOnly = true)
    public Page<MedicoDTO> listarMedicos(String nombre, Pageable pageable) {
        return medicoDTODao.listarMedicos(nombre, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MedicoAsignacionDTO> listarMedicosInfraestructuraAsignacion(String nombre, Pageable pageable, Long iduo) {
        return medicoAsignacionDTODao.listarMedicosInfraestructuraAsignacion(nombre, pageable, iduo);
    }

    @Override
    public Page<MedicoDTO> listarMedicosActivos(String nombre, Pageable pageable) {
        return medicoDTODao.listarMedicosActivos(nombre, pageable);
    }

    @Override
    public Page<MedicoDTO> listarMedicosPasivos(String nombre, Pageable pageable) {
        return medicoDTODao.listarMedicosPasivos(nombre, pageable);
    }

    @Override
    public Page<MedicoDTO> listarMedicosInfraestructura(String nombre, Pageable pageable, Long iduo) {
        return medicoDTODao.listarMedicosInfraestructura(nombre, pageable, iduo);
    }

    @Override
    public Page<MedicoDTO> listarMedicosInfraestructuraSinCondicion(String nombre, Pageable pageable) {
        return medicoDTODao.listarMedicosInfraestructuraSinCondicion(nombre, pageable);
    }
}
