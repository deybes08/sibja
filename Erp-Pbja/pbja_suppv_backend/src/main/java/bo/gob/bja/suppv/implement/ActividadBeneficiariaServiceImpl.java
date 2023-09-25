package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IActividadBeneficiariaDao;
import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import bo.gob.bja.suppv.services.IActividadBeneficiariaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ActividadBeneficiariaServiceImpl implements IActividadBeneficiariaService{
    
    @Autowired
    private IActividadBeneficiariaDao actividadBeneficiariaDao;

    @Override
    public List<ActividadBeneficiaria> findByIdActividad(Integer idActividad) {
        return actividadBeneficiariaDao.findByIdActividad(idActividad);
    }
}
