package bo.gob.presidencia.rrhhbackend.controllers;

import java.io.IOException;
import java.net.MalformedURLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.format.annotation.DateTimeFormat;

import bo.gob.presidencia.rrhhbackend.entities.Licencia;
import bo.gob.presidencia.rrhhbackend.services.ILicenciaService;
import bo.gob.presidencia.rrhhbackend.services.IUploadFileService;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/api")
public class LicenciaRestCtrl {
    
    @Autowired
    private ILicenciaService licenciaService;

    @Autowired
    private IUploadFileService uploadService;
    
    @GetMapping("/licencia")
    public List<Licencia> index(){
        return licenciaService.findAll();
    }

    @GetMapping("/licencia/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Licencia licencia = null;
        Map<String, Object> response = new HashMap<>();

        try {
            licencia = licenciaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (licencia==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Licencia>(licencia, HttpStatus.OK);
    }
    
    /****************************************************************/
    @GetMapping("/licencia/filepersonal/{page}/{idusuario}/{fechaInicio}/{fechaTermino}/{horaInicio}/{horaTermino}")
    public Page<Licencia> buscarFilePersonalFechasHoras(@PathVariable Integer page, @PathVariable Long idusuario,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTermino,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaTermino){
        return licenciaService.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, "Eliminado", fechaInicio, fechaTermino, horaInicio, horaTermino, PageRequest.of(page, 10));
    }
    
    @GetMapping("/licencia/filepersonal/{page}/{idusuario}/{estado}/{fechaInicio}/{fechaTermino}/{horaInicio}/{horaTermino}")
    public Page<Licencia> buscarFilePersonalEstadoFechasHoras(@PathVariable Integer page, @PathVariable Long idusuario, @PathVariable String estado,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaInicio,
        @PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechaTermino,
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaInicio, 
        @PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime horaTermino){
        return licenciaService.findByFilePersonalEmpleadoIdpersonaAndEstadoJustificacionAndEstadoJustificacionNotAndFechaInicioGreaterThanEqualAndFechaTerminoLessThanEqualAndHoraInicioGreaterThanEqualAndHoraTerminoLessThanEqual(idusuario, estado, "Eliminado", fechaInicio, fechaTermino, horaInicio, horaTermino, PageRequest.of(page, 10));
    }
    /****************************************************************/

    @GetMapping("/uploads/archivos/{rutaArchivo:.+}")
    public ResponseEntity<Resource> verArchivo(@PathVariable String rutaArchivo){

		Resource recurso = null;
		
		try {
			recurso = uploadService.cargarArchivo(rutaArchivo);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		HttpHeaders cabecera = new HttpHeaders();
		cabecera.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + recurso.getFilename() + "\"");
		
		return new ResponseEntity<Resource>(recurso, cabecera, HttpStatus.OK);
    }

    @PostMapping("/licencia")
    public ResponseEntity<?> create(@RequestBody Licencia licencia) {
        Licencia licencianew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            licencianew = licenciaService.save(licencia);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("licencia", licencianew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PostMapping("/licencia/upload")
    public ResponseEntity<?> upload(@RequestParam("archivo") MultipartFile archivo){
		Map<String, Object> response = new HashMap<>();
        
		//Licencia licencia = licenciaService.findById(id);
		
		if(!archivo.isEmpty()) {

			String nombreArchivo = null;
			try {
				nombreArchivo = uploadService.copiarArchivo(archivo);
			} catch (IOException e) {
				response.put("mensaje", "Error el archivo adjunto");
				response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
			/*String nombreFotoAnterior = licencia.getFoto();
			uploadService.eliminar(nombreFotoAnterior);*/
            //licencia.setFoto(nombreArchivo);
            
			//licenciaService.save(licencia);
			
            //response.put("Licencia", licencia);

            //response.put("mensaje", "Has subido correctamente el archivo: " + nombreArchivo);
            response.put("mensaje", nombreArchivo);
			
		}
		
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/licencia/{id}")
    public ResponseEntity<?> update(@RequestBody Licencia licencia, @PathVariable Long id) {
        
        Licencia licenciaActual = licenciaService.findById(id);
        Licencia licenciaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (licenciaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            licenciaActual.setAdjunto(licencia.getAdjunto());
            licenciaActual.setConcepto(licencia.getConcepto());
            licenciaActual.setEstadoJustificacion(licencia.getEstadoJustificacion());
            licenciaActual.setFechaInicio(licencia.getFechaInicio());
            licenciaActual.setFechaSolicitud(licencia.getFechaSolicitud());
            licenciaActual.setFechaTermino(licencia.getFechaTermino());
            licenciaActual.setHoraInicio(licencia.getHoraInicio());
            licenciaActual.setHoraTermino(licencia.getHoraTermino());
            licenciaUpdate = licenciaService.save(licenciaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("licencia", licenciaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/licencia/eliminar/{id}")
    public ResponseEntity<?> eliminadoLogico(@PathVariable Long id, @RequestBody Licencia licencia) {
        
        Licencia licenciaActual = licenciaService.findById(id);
        Licencia licenciaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (licenciaActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            licenciaActual.setEstadoJustificacion("Eliminado");
            licenciaUpdate = licenciaService.save(licenciaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("licencia", licenciaUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/licencia/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            licenciaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
