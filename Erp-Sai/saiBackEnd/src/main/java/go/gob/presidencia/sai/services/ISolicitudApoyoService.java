package go.gob.presidencia.sai.services;

import java.util.List;

import go.gob.presidencia.sai.entities.SolicitudApoyo;

public interface ISolicitudApoyoService {
    
    public List<SolicitudApoyo> findAll();

    public SolicitudApoyo findById(Long id);

    public SolicitudApoyo save(SolicitudApoyo solicitudApoyo);

    public void delete(Long id);
}
