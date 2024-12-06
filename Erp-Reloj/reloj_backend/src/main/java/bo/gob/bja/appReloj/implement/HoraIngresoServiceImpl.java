package bo.gob.bja.appReloj.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appReloj.daoSecondary.IHoraIngresoDao;
import bo.gob.bja.appReloj.entitiesSecondary.HoraIngreso;
import bo.gob.bja.appReloj.services.IHoraIngresoService;

@Service
public class HoraIngresoServiceImpl implements IHoraIngresoService{
    
    @Autowired
    private IHoraIngresoDao horaIngresoDao;

    @Override
    @Transactional(readOnly = true)
    public List<HoraIngreso> findAll() {
        return (List<HoraIngreso>) horaIngresoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public HoraIngreso findById(Long id) {
        return horaIngresoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public HoraIngreso save(HoraIngreso horaIngreso) {
        return horaIngresoDao.save(horaIngreso);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        horaIngresoDao.deleteById(id);
    }

    @Override
    public List<HoraIngreso> listHoraIngresoActivo() {
        return horaIngresoDao.listHoraIngresoActivo();
    }
}
