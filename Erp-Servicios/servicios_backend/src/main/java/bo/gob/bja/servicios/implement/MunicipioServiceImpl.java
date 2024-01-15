package bo.gob.bja.servicios.implement;

import bo.gob.bja.servicios.dao.IMunicipioDao;
import bo.gob.bja.servicios.entities.Municipio;
import bo.gob.bja.servicios.entitiesDtos.MunicipioDTO;
import bo.gob.bja.servicios.services.IMunicipioService;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MunicipioServiceImpl implements IMunicipioService {

    @Autowired
    private IMunicipioDao municipioDao;

    @Override
    public List<MunicipioDTO> findByIdDepartamento(Long idDepartamento) {
        List<Object[]> datos = municipioDao.findByIdDepartamento(idDepartamento);
        List<MunicipioDTO> municipios = new ArrayList<>();

        for (Object[] objeto : datos) {
            MunicipioDTO municipio = new MunicipioDTO();
                      
            municipio.setIdMunicipio(Long.valueOf(objeto[0].toString()));
            municipio.setIdDepartamento(Long.valueOf(objeto[1].toString()));
            municipio.setDescripcion(objeto[2].toString());
            municipio.setCodigo(objeto[3].toString());
            municipio.setIdProvincia(Long.valueOf(objeto[4].toString()));
            municipio.setProvincia(objeto[5].toString());

            municipios.add(municipio);
        }
        return municipios;
    }

    @Override
    public Municipio findById(Long idMunicipio) {
        return municipioDao.findById(idMunicipio).orElse(null);
    }

    @Override
    public List<Municipio> findByCodigo(String codigo) {
        return municipioDao.findByCodigo(codigo);
    }
}
