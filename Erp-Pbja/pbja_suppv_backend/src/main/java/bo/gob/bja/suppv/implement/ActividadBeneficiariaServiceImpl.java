package bo.gob.bja.suppv.implement;

import bo.gob.bja.suppv.dao.IActividadBeneficiariaDao;
import bo.gob.bja.suppv.entities.ActividadBeneficiaria;
import bo.gob.bja.suppv.services.IActividadBeneficiariaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ActividadBeneficiariaServiceImpl implements IActividadBeneficiariaService {

    @Autowired
    private IActividadBeneficiariaDao actividadBeneficiariaDao;

    @Override
    public List<ActividadBeneficiaria> findByActividadIdActividad(Long idActividad) {
        return actividadBeneficiariaDao.findByActividadIdActividad(idActividad);
    }

    @Override
    @Transactional
    public ActividadBeneficiaria save(ActividadBeneficiaria actividadBeneficiaria) {
        return actividadBeneficiariaDao.save(actividadBeneficiaria);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        actividadBeneficiariaDao.deleteById(id);
    }

    @Override
    public ActividadBeneficiaria findByPersonaIdpersonaAndActividadIdActividad(Long idpersona, Long idActividad) {
        return actividadBeneficiariaDao.findByPersonaIdpersonaAndActividadIdActividad(idpersona, idActividad);
    }
}
