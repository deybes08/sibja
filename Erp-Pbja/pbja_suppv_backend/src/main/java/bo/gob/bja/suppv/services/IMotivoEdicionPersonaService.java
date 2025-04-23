package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.MotivoEdicionPersona;

public interface IMotivoEdicionPersonaService {

    public List<MotivoEdicionPersona> findAll();

    public MotivoEdicionPersona findById(Long id);

    public MotivoEdicionPersona save(MotivoEdicionPersona motivoEdicionPersona);

    public void delete(Long id);
}
