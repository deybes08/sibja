package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.Administrativo;

import java.io.InputStream;
import java.util.List;

public interface IExcelAdminService {
     List<Administrativo> readDataExcel(InputStream inputStream);
     int saveExcelData(List<Administrativo> administrators);
}
