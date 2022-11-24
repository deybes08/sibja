package bo.gob.bja.rrhhbackend.implement;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IFilePersonalDao;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;

@Service
public class FilePersonalServiceImpl implements IFilePersonalService {
    
    @Autowired
    private IFilePersonalDao filePersonalDao;

    @Override
    @Transactional(readOnly = true)
    public FilePersonal findByEmpleado(Empleado empleado) {
        return filePersonalDao.findByEmpleado(empleado);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FilePersonal> findFilePersonal(Long idusuario2) {
        return filePersonalDao.findFilePersonal(idusuario2);
    }
    
    @Override
    @Transactional(readOnly = true)
    public FilePersonal findById(Long id) {
        return filePersonalDao.findById(id).orElse(null);
    }

    @Transactional
    public FilePersonal save(FilePersonal filePersonal) {
        return filePersonalDao.save(filePersonal);
    }

    @Override
    @Transactional(readOnly = true)
    public FilePersonal findbyIdUsuario(Long idusuario) {
        return filePersonalDao.findbyIdUsuario(idusuario);
    }

    @Override
    @Transactional(readOnly = true)
    public FilePersonal findByIdPersona(Long idPersona) {
        return filePersonalDao.findByIdPersona(idPersona);
    }
}
