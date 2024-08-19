package bo.gob.bja.rrhhbackend.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.MemorandumDesignacion;

public interface IMemorandumDesignacionService {

    public List<MemorandumDesignacion> findAll();

    public MemorandumDesignacion findById(Long id);

    public MemorandumDesignacion save(MemorandumDesignacion memorandumDesigancion);

    public Page<MemorandumDesignacion> findByTipoMemorandumDesignacionAndFilePersonal(Long idTipoMemorandum,
            Long idFilePersonal,
            String nroMemorandum, Pageable pageable);

    public MemorandumDesignacion findByEmpleadoIdpersonaAndActivoTrue(Long idPersona);

    public List<MemorandumDesignacion> bajaMemorandum(Long id_file_personal);

    public Page<MemorandumDesignacion> findByMemorandumsDesignacionByFilePersonal(Long idFilePersonal,
            String nroMemorandum,
            Pageable pageable);

    public void actulaizarBaja(Long IdMemorandum);

    public List<MemorandumDesignacion> memorandumsComision(LocalDate fechaFin);
}
