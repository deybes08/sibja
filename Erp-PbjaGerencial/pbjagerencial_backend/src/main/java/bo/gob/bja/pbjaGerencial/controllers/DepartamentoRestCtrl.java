package bo.gob.bja.pbjaGerencial.controllers;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Departamento;
import bo.gob.bja.pbjaGerencial.services.IDepartamentoService;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

@RestController
@RequestMapping("/api")
public class DepartamentoRestCtrl {
    
    @Autowired
    @Qualifier("secondaryDataSource")
    private DataSource secondaryDataSource;
    
    @Autowired
    private IDepartamentoService departamentoService;
    
    @GetMapping("/departamento")
    public List<Departamento> index(){
        return departamentoService.listDepartamentos();
    }
    
    @GetMapping("/reporte/Departamentos/{tipo}")
    public void reporteDepartamentos(HttpServletResponse response, @PathVariable String tipo)throws JRException, IOException, SQLException {
        
    	//Path logo = Paths.get("logos").resolve("3.jpg").toAbsolutePath();  
        Path reporte = Paths.get("reportes").resolve("Waves.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();         
        //datos.put("dirlogo", logo.toString());
        datos.put("format", tipo);
            
        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, secondaryDataSource.getConnection());
        
        if(tipo.equals("pdf")){
            response.setContentType("application/x-pdf");
        }else{
            response.setContentType("application/vnd.ms-excel");
        }

        response.setHeader("Content-disposition", "inline; filename=departamentos."+tipo);

        OutputStream outStream = response.getOutputStream();

        if(tipo.equals("pdf")){
            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
        }
        if(tipo.equals("xlsx")){
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
            SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
            configuration.setOnePagePerSheet(true);
            configuration.setDetectCellType(true);
            exporter.setConfiguration(configuration);
            exporter.exportReport();
        }
            
    };
}
