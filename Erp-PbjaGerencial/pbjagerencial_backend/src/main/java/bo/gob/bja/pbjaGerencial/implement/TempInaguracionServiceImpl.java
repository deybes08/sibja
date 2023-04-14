package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.pbjaGerencial.dao.ITempInaguracionDao;
import bo.gob.bja.pbjaGerencial.entities.TempInaguracion;
import bo.gob.bja.pbjaGerencial.services.ITempInaguracionService;

@Service
public class TempInaguracionServiceImpl implements ITempInaguracionService{
    
    @Autowired
    private ITempInaguracionDao tempInaguracionDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TempInaguracion> findAll(){
        return (List<TempInaguracion>) tempInaguracionDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TempInaguracion findById(Long id) {
        return tempInaguracionDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TempInaguracion save(TempInaguracion tempInaguracion) {
        return tempInaguracionDao.save(tempInaguracion);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tempInaguracionDao.deleteById(id);
    }

    @Override
    public void actulaizaInaguracion(Boolean estado, Long idTempInaguracion) {
        tempInaguracionDao.actulaizaInaguracion(estado, idTempInaguracion);
    }

    @Override
    public List<TempInaguracion> findByGestionAndEstadoTrue(String gestion) {
        return tempInaguracionDao.findByGestionAndEstadoTrue(gestion);
    }

}
