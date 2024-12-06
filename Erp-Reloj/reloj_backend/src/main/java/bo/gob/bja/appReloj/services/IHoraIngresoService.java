package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.HoraIngreso;

public interface IHoraIngresoService {
    
    public List<HoraIngreso> findAll();

    public HoraIngreso findById(Long id);

    public HoraIngreso save(HoraIngreso horaIngreso);

    public void delete(Long id);

    public List<HoraIngreso> listHoraIngresoActivo();
}
