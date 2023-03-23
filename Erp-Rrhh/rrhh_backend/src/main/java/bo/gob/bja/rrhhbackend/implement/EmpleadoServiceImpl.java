package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IEmpleadoDao;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.services.IEmpleadoService;

@Service
public class EmpleadoServiceImpl implements IEmpleadoService{
    
    @Autowired
    private IEmpleadoDao empleadoDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Empleado> findAll(){
        return (List<Empleado>) empleadoDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Empleado findById(Long id) {
        return empleadoDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Empleado save(Empleado empleado) {
        return empleadoDao.save(empleado);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        empleadoDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Empleado> findEmpleado(String nombre, Pageable pageable) {
        return empleadoDao.findEmpleado(nombre, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer findByNroDocumento(String nroDocumento) {
        return (Integer) empleadoDao.findByNroDocumento(nroDocumento);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer findByNroDocumentoAndComplemento(String nroDocumento, String complemento) {
        return (Integer) empleadoDao.findByNroDocumentoAndComplemento(nroDocumento, complemento);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer findByIdTipoDocumento(Integer idTipoDocumento) {
        return (Integer) empleadoDao.findByIdTipoDocumento(idTipoDocumento);
    }

    @Override
    public Empleado codigoSiguienteEmpleadoMedico(String nroDocumento) {
       return empleadoDao.codigoSiguienteEmpleadoMedico(nroDocumento);
    }

    @Override
    public Empleado codigoSiguienteEmpleadoAdministrativo(String nroDocumento) {
        return empleadoDao.codigoSiguienteEmpleadoAdministrativo(nroDocumento);
    }
    
    
}