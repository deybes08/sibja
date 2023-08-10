package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.DetalleCalculo;
import java.util.List;

public interface IDetalleCalculoService {

    public List<DetalleCalculo> findAll();

    public DetalleCalculo findById(Long id);

    public DetalleCalculo save(DetalleCalculo detalleCalculo);

    public void delete(Long id);
    
    public List<DetalleCalculo> findDetalleByIdCalculo(Long id);
}
