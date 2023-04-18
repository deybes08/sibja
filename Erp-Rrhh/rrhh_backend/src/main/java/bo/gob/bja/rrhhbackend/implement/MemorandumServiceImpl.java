package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IMemorandumDao;
import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.services.IMemorandumService;

@Service
public class MemorandumServiceImpl implements IMemorandumService {

    @Autowired
    private IMemorandumDao memorandumDao;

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
    public List<Memorandum> listarMemorandumsByIdFilePersonal(Long idFilePersonal) {
        return memorandumDao.listarMemorandumsByIdFilePersonal(idFilePersonal);
    }

    @Override
    public List<Memorandum> getAllMemorandumsByIdFilePersonal(Long idFilePersonal) {
        return memorandumDao.getAllMemorandumsByIdFilePersonal(idFilePersonal);
    }

    @Override
    public Page<Memorandum> findByMemorandumsByFilePersonal(Long idFilePersonal, String nroMemorandum, Pageable pageable) {
        return memorandumDao.findByMemorandumsByFilePersonal(idFilePersonal, nroMemorandum, pageable);
    }

    @Override
    public Memorandum findByMemorandumActivoTrueAndEmpleadoIdpersona(Long IdPersona) {
        return memorandumDao.findByMemorandumActivoTrueAndEmpleadoIdpersona(IdPersona);
    }

    @Override
    public Memorandum findMemorandumGrupoActivo(Long idPersona) {
        return memorandumDao.findMemorandumGrupoActivo(idPersona);
    }

    @Override
    public Memorandum findUltimoMemorandum(Long idPersona) {
        return memorandumDao.findUltimoMemorandum(idPersona);
    }
}
