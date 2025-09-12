package bo.gob.bja.pbjaGerencial.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bo.gob.bja.pbjaGerencial.daoSecondary.ICataActividadDao;
import bo.gob.bja.pbjaGerencial.entitiesSecondary.CataActividad;
import bo.gob.bja.pbjaGerencial.services.ICataActividadService;

@Service
public class CataActividadServiceImpl implements ICataActividadService{
    
    @Autowired
	private ICataActividadDao cataActividadDao;

    @Override
    public List<CataActividad> listActividadActivos() {
        return cataActividadDao.listActividadActivos();
    }
}
