package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;

public interface IFilePersonalService {
    
    public FilePersonal save(FilePersonal filePersonal);
    
    public FilePersonal findById(Long idFilePersonal);

    public FilePersonal findByEmpleado(Empleado empleado);

    public List<FilePersonal> findFilePersonal(Long idusuario2);
    
    public FilePersonal findbyIdUsuario(Long idusuario);

    public FilePersonal findByIdPersona(Long idPersona);
}
