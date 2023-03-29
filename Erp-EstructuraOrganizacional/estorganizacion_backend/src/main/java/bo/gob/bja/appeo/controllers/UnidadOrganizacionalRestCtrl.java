package bo.gob.bja.appeo.controllers;

import bo.gob.bja.appeo.entities.UnidadOrganizacional;
import bo.gob.bja.appeo.services.IUnidadOrganizacionalService;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;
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
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UnidadOrganizacionalRestCtrl {
    
    @Autowired
    private IUnidadOrganizacionalService uoService;
        
    @Autowired
    @Qualifier("dataSource")
    private DataSource primaryDataSource;

    @Value("${ruta.logo}")
    private String rutalogo;

    @Value("${ruta.reporte}")
    private String rutareporte;

    private static org.slf4j.Logger logger = LoggerFactory.getLogger(UnidadOrganizacionalRestCtrl.class);
    
    @GetMapping("/uo")
    public List<UnidadOrganizacional> index(){
        return uoService.findByEstadoRegistro();
    }

    @GetMapping("/uo/byInfraestructura/{idInfraestructura}")
    public UnidadOrganizacional unidadOrganizacionalByInfraestructura(@PathVariable Long idInfraestructura){
        return uoService.findByInfraestructura(idInfraestructura);
    }

    @GetMapping("/uo/data/{idMemorandum}")
    public UnidadOrganizacional unidadOrganizacionalByMemorandum(@PathVariable Long idMemorandum){
        return uoService.unidadOrganizacionalByMemorandum(idMemorandum);
    }
    
    @GetMapping("uo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        UnidadOrganizacional uo = null;
        Map<String, Object> response = new HashMap<>();
        try {
            uo = uoService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (uo == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<UnidadOrganizacional>(uo, HttpStatus.OK);
    }
    
    @GetMapping("uo/da/{idda}")
    public List<UnidadOrganizacional> findByDirecccionAdministrativa(@PathVariable Long idda){         
        return uoService.findByDirecccionAdministrativa(idda);        
    }       
    
    @GetMapping("uo/page/{idda}/{page}/{descripcion}")
    public Page<UnidadOrganizacional> index(@PathVariable Long idda, @PathVariable Integer page, @PathVariable String descripcion){
        if(descripcion.isEmpty()){
            descripcion="";
        }        
        return uoService.findUnidadOrganizacional(idda, descripcion, PageRequest.of(page, 10));
    }
    
    @PostMapping("/uo")
    public ResponseEntity<?> create(@RequestBody UnidadOrganizacional uo) {
        UnidadOrganizacional uonew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            uonew = uoService.save(uo);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("unidadOrganizacional", uonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/uo/{id}")
    public ResponseEntity<?> update (@RequestBody UnidadOrganizacional uo, @PathVariable Long id){
        
        UnidadOrganizacional uoActual = uoService.findById(id);
        UnidadOrganizacional uodUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (uoActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {            
            uoActual.setDescripcion(uo.getDescripcion());
            uoActual.setFuncion(uo.getFuncion());
            uoActual.setFechaInicio(uo.getFechaInicio());
            uoActual.setFechaFin(uo.getFechaFin());
            uoActual.setEstado(uo.getEstado());
            uoActual.setEstadoRegistro(uo.getEstadoRegistro());            
            uoActual.setDireccionAdministrativa(uo.getDireccionAdministrativa());
            uoActual.setSigla(uo.getSigla());
            uoActual.setInfraestructura(uo.getInfraestructura());
            
            uodUpdate = uoService.save(uoActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("unidadOrganizacional", uodUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/uo/inf/{id}")
    public List<UnidadOrganizacional> findByIdInfraestructura(@PathVariable Long id){         
        return uoService.findByIdInfraestructura(id);
    }
    
    ///////
    @GetMapping("/uo/reporte/{tipo}/{idda}")
    public void reporteUO(HttpServletResponse response, @PathVariable String tipo, @PathVariable Long idda) throws JRException, IOException, SQLException {
                
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        //Usuario usuario = usuarioService.findByUsuario(auth.getName());
        
        Path dirlogo = Paths.get(rutalogo).resolve("logo.png").toAbsolutePath();
        Path dirmagua = Paths.get(rutalogo).resolve("marcaagua.png").toAbsolutePath();
        Path dirlogopie = Paths.get(rutalogo).resolve("pie.png").toAbsolutePath();
        
        Path reporte = Paths.get(rutareporte + "/unidad_organizacional").resolve("reporteUO.jrxml").toAbsolutePath();  

        File file = ResourceUtils.getFile(reporte.toString());
        JasperReport jasperReport = JasperCompileManager.compileReport(file.getAbsolutePath());

        Map<String, Object> datos = new HashMap<>();
        datos.put("dirlogo", dirlogo.toString());
        datos.put("dirmagua", dirmagua.toString());
        datos.put("dirlogopie", dirlogopie.toString());
        datos.put("format", tipo);
        datos.put("usuario", auth.getName());
        datos.put("idda", idda);

        System.out.println("datos" + datos);

        try ( Connection conexion = primaryDataSource.getConnection();) {

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, datos, conexion);

            if (tipo.equals("pdf")) {
                response.setContentType("application/x-pdf");
            } else {
                response.setContentType("application/vnd.ms-excel");
            }
            
            response.setHeader("Content-disposition", "inline; filename=reporteUO." + tipo);            

            OutputStream outStream = response.getOutputStream();

            if (tipo.equals("pdf")) {
                JasperExportManager.exportReportToPdfStream(jasperPrint, outStream);
            }
            if (tipo.equals("xlsx")) {
                JRXlsxExporter exporter = new JRXlsxExporter();
                exporter.setExporterInput(new SimpleExporterInput(jasperPrint));
                exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(outStream));
                SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
                configuration.setOnePagePerSheet(true);
                configuration.setDetectCellType(true);
                exporter.setConfiguration(configuration);
                exporter.exportReport();
            }

        } catch (JRException | SQLException e) {
            e.printStackTrace();
            logger.error("Error");
            logger.error(e.toString());
        }
    }       
    
    @GetMapping("uo/asignados/porDepto")
    public List<UnidadOrganizacional> uoAsignados(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();   
        return uoService.infraestructuraPorUsuario(auth.getName());        
    }
    
     @GetMapping("uo/asignados/porDeptoCompleto")
    public List<UnidadOrganizacional> uoAsignadosCompleto(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();   
        return uoService.infraestructuraPorUsuarioCompleto(auth.getName());        
    }
    
}
