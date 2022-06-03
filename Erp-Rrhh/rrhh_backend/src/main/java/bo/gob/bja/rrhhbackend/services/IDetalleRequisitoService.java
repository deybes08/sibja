package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.DetalleRequisito;

public interface IDetalleRequisitoService {

    public List<DetalleRequisito> findAll();

    public DetalleRequisito findById(Long id);

    public DetalleRequisito save(DetalleRequisito detalleRequisito);

    public void delete(Long id);
}
