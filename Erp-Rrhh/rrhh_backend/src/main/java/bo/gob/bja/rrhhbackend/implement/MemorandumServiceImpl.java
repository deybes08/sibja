package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IMemorandumDao;
import bo.gob.bja.rrhhbackend.dao.IMemorandumDesigancionDao;
import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.entities.MemorandumDesigancion;
import bo.gob.bja.rrhhbackend.services.IMemorandumService;

@Service
public class MemorandumServiceImpl implements IMemorandumService {

    @Autowired
    private IMemorandumDao memorandumDao;

    @Autowired
    private IMemorandumDesigancionDao memorandumDesignacionDao;

    @Override
    @Transactional(readOnly = true)
    public List<Memorandum> findAll() {
        return (List<Memorandum>) memorandumDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Memorandum findById(Long id) {
        return memorandumDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Memorandum save(Memorandum memorandum) {
        return memorandumDao.save(memorandum);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        memorandumDao.deleteById(id);
    }

    @Override
    public Page<Memorandum> findByTipoMemorandumAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal,
            String nroMemorandum, Pageable pageable) {
        return memorandumDao.findByTipoMemorandumAndFilePersonal(idTipoMemorandum, idFilePersonal, nroMemorandum,
                pageable);
    }

    @Override
    public Page<MemorandumDesigancion> findByTipoMemorandumDesignacionAndFilePersonal(Long idTipoMemorandum,
            Long idFilePersonal, String nroMemorandum, Pageable pageable) {
        return memorandumDesignacionDao.findByTipoMemorandumDesignacionAndFilePersonal(idTipoMemorandum, idFilePersonal,
                nroMemorandum, pageable);
    }
}
