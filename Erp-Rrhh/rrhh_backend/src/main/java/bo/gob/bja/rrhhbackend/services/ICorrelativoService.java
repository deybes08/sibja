package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.Correlativo;

public interface ICorrelativoService {

    public Correlativo save(Correlativo correlativo);

    public Integer obtenerContadorPorTipoNombre(String nombre);
}
