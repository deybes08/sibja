package bo.gob.bja.rrhhbackend.services;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalTime;

import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;

public interface IFilePersonalService {
    
    public FilePersonal save(FilePersonal filePersonal);
    
    public FilePersonal findById(Long idFilePersonal);

    public FilePersonal findByEmpleado(Empleado empleado);

    public List<FilePersonal> findFilePersonal(Long idusuario2);
}
