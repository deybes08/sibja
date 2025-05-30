package bo.gob.bja.rrhhbackend.implement;

import bo.gob.bja.rrhhbackend.dao.IAdministrativoDao;
import bo.gob.bja.rrhhbackend.entities.Administrativo;
import bo.gob.bja.rrhhbackend.entities.Empleado;
import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.services.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class ExcelAdminServiceImp implements IExcelAdminService {

    @Autowired
    IAdministrativoDao repo;

    @Autowired
    IEmpleadoService empleadoService;

    @Autowired
    ITipoDocumentoService tipoDocumentoService;

    @Autowired
    IGeneroService generoService;

    @Autowired
    private IFilePersonalService filePersonalService;

    @Transactional
    public List<Administrativo> readDataExcel(InputStream inputStream) {
        List<Administrativo> personas = new ArrayList<>();

        try (Workbook workbook = new XSSFWorkbook(inputStream)) {
            Sheet hoja = workbook.getSheet("administrativo");

            if (hoja == null) {
                throw new RuntimeException("La hoja 'administrativo' no se encuentra en el archivo.");
            }

            for (Row fila : hoja) {
                if (fila.getRowNum() == 0) continue; // Saltar encabezado

                Administrativo administrativo = new Administrativo();

                try {

                    administrativo.setFechaNacimiento(fila.getCell(0).getLocalDateTimeCellValue().toLocalDate());
                    // Tipo de documento
                    administrativo.setTipoDocumento(tipoDocumentoService.findById(Long.valueOf(getCellIntValue(fila.getCell(1)))));
                    administrativo.setNroDocumento(getCellStringValue(fila.getCell(2)));
                    administrativo.setComplemento(getCellStringValue(fila.getCell(3)));
                    administrativo.setExtension(getCellStringValue(fila.getCell(4)));

                    administrativo.setGenero(generoService.findById(Long.valueOf(getCellIntValue(fila.getCell(5)))));
                    administrativo.setNombres(getCellStringValue(fila.getCell(6)));
                    administrativo.setPrimerApellido(getCellStringValue(fila.getCell(7)));
                    administrativo.setSegundoApellido(getCellStringValue(fila.getCell(8)));
                    administrativo.setTipoSangre(getCellStringValue(fila.getCell(9)));
                    administrativo.setCorreoElectronico(getCellStringValue(fila.getCell(10)));
                    administrativo.setDireccion(getCellStringValue(fila.getCell(11)));
                    administrativo.setTelefono(getCellIntValue(fila.getCell(12)));
                    administrativo.setCelular(getCellIntValue(fila.getCell(13)));
                    administrativo.setCodigo(getCellIntValue(fila.getCell(2)));


                } catch (Exception e) {
                    System.err.println("Error al procesar fila " + fila.getRowNum() + ": " + e.getMessage());
                    // continue; // Salta esta fila con error
                }

                personas.add(administrativo);
            }

        } catch (Exception e) {
            System.err.println("Error al leer el archivo Excel: " + e.getMessage());
            // Puedes lanzar la excepción si quieres que llegue al controlador
            //throw new RuntimeException("No se pudo leer el archivo Excel: " + e.getMessage());
        }

        return personas;
    }

    @Transactional
    public int saveExcelData(List<Administrativo> administrators) {
        administrators = repo.saveAll(administrators);

        // AGREGANDO A FILE PERSONAL
        for (Administrativo administrativo : administrators) {
            //Obteniendo datos de empleado
            Empleado empleadoActual = empleadoService.findById(administrativo.getIdpersona());
            FilePersonal filePersonal = new FilePersonal();
            filePersonal.setEmpleado(empleadoActual);
            filePersonalService.save(filePersonal);
        }
        return administrators.size();
    }

    // cadenas
    private String getCellStringValue(Cell cell) {
        if (cell == null) return ""; // null
        if (cell.getCellType() == CellType.STRING) return cell.getStringCellValue();
        if (cell.getCellType() == CellType.NUMERIC) return String.valueOf((int) cell.getNumericCellValue());
        return cell.toString();
    }

    // enteros
    private int getCellIntValue(Cell cell) {
        if (cell == null) return 0; // null
        if (cell.getCellType() == CellType.NUMERIC) return (int) cell.getNumericCellValue();
        if (cell.getCellType() == CellType.STRING) {
            try {
                return Integer.parseInt(cell.getStringCellValue());
            } catch (NumberFormatException e) {
                throw new RuntimeException("Formato inválido para número entero: " + cell.getStringCellValue());
            }
        }
        throw new RuntimeException("Tipo de celda no válido para número entero: " + cell.getCellType());
    }

}
