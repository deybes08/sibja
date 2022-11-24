package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IPlantaDao;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Planta;
import bo.gob.bja.rrhhbackend.services.IPlantaService;

@Service
public class PlantaServiceImpl implements IPlantaService{
    
    @Autowired
    private IPlantaDao plantaDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Planta> findAll(){
        return (List<Planta>) plantaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Planta findById(Long id) {
        return plantaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Planta save(Planta planta) {
        return plantaDao.save(planta);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        plantaDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Planta> findByFilePersonalOrderByEstadoDesc(FilePersonal filePersonal, Pageable pageable) {
        return plantaDao.findByFilePersonalOrderByEstadoDesc(filePersonal, pageable);
    }

    @Override
    public List<Planta> findByRutaRespladoIsNotNullAndFilePersonal(FilePersonal filePersonal) {
        return plantaDao.findByRutaRespladoIsNotNullAndFilePersonal(filePersonal);
    }
}
