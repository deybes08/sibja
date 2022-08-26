package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Memorandum;
import bo.gob.bja.rrhhbackend.entities.MemorandumDesigancion;

public interface IMemorandumService {
    
    public List<Memorandum> findAll();

    public Memorandum findById(Long id);

    public Memorandum save(Memorandum memorandum);

    public void delete(Long id);

    public Page<Memorandum> findByTipoMemorandumAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal, String nroMemorandum, Pageable pageable);

    public Page<MemorandumDesigancion> findByTipoMemorandumDesignacionAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal,
    String nroMemorandum, Pageable pageable);
}
