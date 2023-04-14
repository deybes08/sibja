package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;
import bo.gob.bja.rrhhbackend.entities.Gestion;

public interface IDetalleRequisitoService {

    public List<DetalleRequisito> findAll();

    public DetalleRequisito findById(Long id);

    public DetalleRequisito save(DetalleRequisito detalleRequisito);

    public void delete(Long id);

    public Page<DetalleRequisito> findByGestion(Gestion gestion, Pageable page);

    public List<DetalleRequisito> findByGestion(Gestion gestion);

    public List<DetalleRequisito> findRequisitosDisponibles(Long idGestion, Long idFilePersonal);
}
