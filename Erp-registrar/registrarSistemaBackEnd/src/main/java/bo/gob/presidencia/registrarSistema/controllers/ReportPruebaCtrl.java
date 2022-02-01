/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bo.gob.presidencia.registrarSistema.controllers;



import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.util.ResourceUtils;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 *
 * @author Alejandro
 */
@RestController
@RequestMapping("/api")
public class ReportPruebaCtrl {
    
    @Autowired
    DataSource localDataSource;
    
    @GetMapping("/persona/Asistencia/{tipo}")
    public void reporteAsistencia(HttpServletResponse response, @PathVariable String tipo)throws JRException, IOException, SQLException {
        //Path logo = Paths.get("logos").resolve("3.jpg").toAbsolutePath();  
        System.err.println("Ingreso al Reporte");
        Path reporte = Paths.get("reportes").resolve("ejemplo1.jrxml").toAbsolutePath();

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());
        //JasperReport jasperReport2 = (JasperReport) JRLoader.loadObject(file);

        Map<String, Object> datos = new HashMap<>();         
            //datos.put("dirlogo", logo.toString());
            //datos.put("format", tipo);
            
            System.err.println("Ingreso La conexion a la base de datos");
            Connection connection =localDataSource.getConnection(); 
        
            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, connection);
           // Path rutaArchivo = Paths.get("uploads/documentos").resolve("report.pdf").toAbsolutePath();
           //JasperExportManager.exportReportToPdfFile(jasperPrint,rutaArchivo.toString());

           response.setContentType("application/x-pdf");
            response.setHeader("Content-disposition", "inline; filename=ejemplo1.pdf");
            OutputStream outStream = response.getOutputStream();
            JasperExportManager.exportReportToPdfStream(jasperPrint,outStream);
            
    };
}
