package bo.gob.bja.bancarizacion.implement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.bancarizacion.dao.ISeguimientoDao;
import bo.gob.bja.bancarizacion.entities.Seguimiento;
import bo.gob.bja.bancarizacion.entitiesDtos.DataDesbancarizadosDTO;
import bo.gob.bja.bancarizacion.services.ISeguimientoService;

@Service
public class SeguimientoServiceImpl implements ISeguimientoService{
    
    @Autowired
    private ISeguimientoDao seguimientoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Seguimiento> findAll(){
        return (List<Seguimiento>) seguimientoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Seguimiento findById(Long id) {
        return seguimientoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Seguimiento save(Seguimiento seguimiento) {
        return seguimientoDao.save(seguimiento);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        seguimientoDao.deleteById(id);
    }

    @Override
    public List<DataDesbancarizadosDTO> desbancarizados(String usuario) {

        List<Object[]> datos = seguimientoDao.desbancarizados(usuario);
        
        List<DataDesbancarizadosDTO> dataDesbancarizados = new ArrayList<>();

        for (Object[] objeto : datos) {
            DataDesbancarizadosDTO desbancarizado = new DataDesbancarizadosDTO();

            desbancarizado.setNombreCompleto(objeto[0].toString());
            desbancarizado.setDocumentoIdentidad(objeto[1].toString());
            desbancarizado.setFechaNacimiento(LocalDate.parse(objeto[2].toString()));
            desbancarizado.setObservacion(objeto[3].toString());
            desbancarizado.setFechaRegistro(LocalDate.parse(objeto[4].toString()));
            desbancarizado.setUsuario(objeto[5].toString());
            desbancarizado.setMotivo(objeto[6].toString());
            desbancarizado.setDepartamento(objeto[7].toString());
            desbancarizado.setFechaSolicitud(LocalDate.parse(objeto[8].toString()));

            dataDesbancarizados.add(desbancarizado);
        }
        return dataDesbancarizados;
    }

    @Override
    public Seguimiento findByObservacion(String nroDocumento, String observacion) {
        return seguimientoDao.findByObservacion(nroDocumento, observacion);
    }
}
