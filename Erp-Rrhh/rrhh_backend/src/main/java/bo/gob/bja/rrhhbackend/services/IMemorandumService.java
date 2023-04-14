package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Memorandum;

public interface IMemorandumService {
    
    public List<Memorandum> findAll();

    public Memorandum findById(Long id);

    public Memorandum save(Memorandum memorandum);

    public void delete(Long id);

    public Page<Memorandum> findByTipoMemorandumAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal, String nroMemorandum, Pageable pageable);

    public List<Memorandum> listarMemorandumsByIdFilePersonal(Long idFilePersonal);

    public List<Memorandum> getAllMemorandumsByIdFilePersonal(Long idFilePersonal);

    public Page<Memorandum> findByMemorandumsByFilePersonal(Long idFilePersonal, String nroMemorandum, Pageable pageable);

    public Memorandum findByMemorandumActivoTrueAndEmpleadoIdpersona(Long IdPersona);

    public Memorandum findMemorandumGrupoActivo(Long idPersona);

    public Memorandum findUltimoMemorandum(Long idPersona);
}
