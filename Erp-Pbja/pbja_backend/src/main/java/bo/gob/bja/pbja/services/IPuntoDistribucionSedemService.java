package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.PuntoDistribucionSedem;

public interface IPuntoDistribucionSedemService {

    public List<PuntoDistribucionSedem> findAll();

    public PuntoDistribucionSedem findById(Long id);

    public PuntoDistribucionSedem save(PuntoDistribucionSedem puntoDistribucionSedem);

    public void delete(Long id);
}
