package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Titular;

public interface ITitularService {

    public Titular save(Titular titular);

    public Titular findTitularAssigned(Long idPersona);
}
