package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IMunicipioDao;
import bo.gob.bja.servicios.entities.Municipio;
import bo.gob.bja.servicios.services.IMunicipioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MunicipioServiceImpl implements IMunicipioService {

    @Autowired
    private IMunicipioDao municipioDao;

    @Override
    public List<Municipio> findByIdDepartamento(Long idDepartamento) {
        return municipioDao.findByIdDepartamento(idDepartamento);
    }
}
