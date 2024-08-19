package bo.gob.bja.rrhhbackend.implement;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IMemorandumDesigancionDao;
import bo.gob.bja.rrhhbackend.entities.MemorandumDesignacion;
import bo.gob.bja.rrhhbackend.services.IMemorandumDesignacionService;

@Service
public class MemorandumDesignacionServiceImpl implements IMemorandumDesignacionService{
    
    @Autowired
    private IMemorandumDesigancionDao memorandumDesignacionDao;

    @Override
    @Transactional(readOnly = true)
    public List<MemorandumDesignacion> findAll() {
        return (List<MemorandumDesignacion>) memorandumDesignacionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public MemorandumDesignacion findById(Long id) {
        return memorandumDesignacionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public MemorandumDesignacion save(MemorandumDesignacion memorandumDesigancion) {
        return memorandumDesignacionDao.save(memorandumDesigancion);
    }

    @Override
    public Page<MemorandumDesignacion> findByTipoMemorandumDesignacionAndFilePersonal(Long idTipoMemorandum,
            Long idFilePersonal, String nroMemorandum, Pageable pageable) {
        return memorandumDesignacionDao.findByTipoMemorandumDesignacionAndFilePersonal(idTipoMemorandum, idFilePersonal,
                nroMemorandum, pageable);
    }

    @Override
    public MemorandumDesignacion findByEmpleadoIdpersonaAndActivoTrue(Long idPersona) {
        return memorandumDesignacionDao.findByEmpleadoIdpersonaAndMemorandumActivoTrue(idPersona);
    }
    
    @Override
    public List<MemorandumDesignacion> bajaMemorandum(Long id_file_personal) {
        return memorandumDesignacionDao.bajaMemorandum(id_file_personal);
    }

    @Override
    public Page<MemorandumDesignacion> findByMemorandumsDesignacionByFilePersonal(Long idFilePersonal, String nroMemorandum, Pageable pageable) {
        return memorandumDesignacionDao.findByMemorandumsDesignacionByFilePersonal(idFilePersonal, nroMemorandum, pageable);
    }

    @Override
    public void actulaizarBaja(Long IdMemorandum) {
        memorandumDesignacionDao.actulaizarBaja(IdMemorandum);
    }

    @Override
    public List<MemorandumDesignacion> memorandumsComision(LocalDate fechaFin) {
        return memorandumDesignacionDao.memorandumsComision(fechaFin);
    }
}
