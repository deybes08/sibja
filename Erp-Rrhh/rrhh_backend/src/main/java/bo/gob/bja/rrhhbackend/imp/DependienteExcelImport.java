package bo.gob.bja.rrhhbackend.imp;

import bo.gob.bja.rrhhbackend.entities.Dependiente;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DependienteExcelImport {
    public static String TYPE = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
    static String[] HEADERS = {
            "APELLIDOS",
            "FECHA",
            "NOMBRES",
            "PARENTESCO"
    };
    static String SHEET = "Dependientes";

    public static boolean hasExcelFormat(MultipartFile file) {

        System.out.println("==================");
        System.out.println(file.getContentType());

        if (!TYPE.equals(file.getContentType())) {
            return false;
        }

        return true;
    }

    public static List<Dependiente> excelPersonas(InputStream is) {
        try {

            Workbook workbook = new XSSFWorkbook(is);

            Sheet sheet = workbook.getSheet(SHEET);
            Iterator<Row> rows = sheet.iterator();
            System.out.println("***************************");
            System.out.println(rows);
            System.out.println("***************************");
            List<Dependiente> personas = new ArrayList<>();

            int rowNumber = 0;
            while (rows.hasNext()) {
                Row currentRow = rows.next();

                // skip header
                if (rowNumber == 0) {
                    rowNumber++;
                    continue;
                }

                Iterator<Cell> cellsInRow = currentRow.iterator();

                Dependiente persona = new Dependiente();

                int cellIdx = 0;
                while (cellsInRow.hasNext()) {
                    Cell currentCell = cellsInRow.next();
                    System.out.println("------>" + cellIdx);
                    System.out.println(currentCell);
                    switch (cellIdx) {

                        case 0:
                            persona.setApellidos(currentCell.getStringCellValue());
                            break;

                        case 1:
                            //persona.setFechaNacimiento(LocalDate.of(1995, 5, 13));
                            persona.setFechaNacimiento(LocalDate.of(1995, 5, 13));
                          //  persona.setFechaNacimiento(LocalDate.parse(currentCell.getStringCellValue()));
                            break;

                        case 2:
                            persona.setNombres(currentCell.getStringCellValue());
                            break;
                        case 3:
                            persona.setParentesco(currentCell.getStringCellValue());
                            break;
                        default:
                            break;
                    }

                    cellIdx++;
                }

                personas.add(persona);
            }

            System.out.println(".......");
            System.out.println(personas.size());

            workbook.close();

            return personas;
        } catch (IOException e) {
            throw new RuntimeException("fail to parse Excel file: " + e.getMessage());
        }
    }
}
