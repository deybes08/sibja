package bo.gob.bja.suppv22.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv22.entities.ControlMadre;
import bo.gob.bja.suppv22.services.IControlMadreService;

@RestController
@RequestMapping("/api")
public class ControlMadreRestCtrl {
	
	@Autowired
    private IControlMadreService controlMadreService;
    
    @GetMapping("/controlMadre/listapaginada/{page}")
	public List<ControlMadre> listar(@PathVariable Integer page) {
		return (List<ControlMadre>) controlMadreService.findAll();
	}

	@GetMapping("/controlMadre/{id}")
	public ResponseEntity<?> show(@PathVariable Long id) {

		ControlMadre controlMadre = null;
		Map<String, Object> response = new HashMap<>();

		try {
			controlMadre = (ControlMadre) controlMadreService.findById(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (controlMadre == null) {
			response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		response.put("mensaje", "Se ha obtenido los datos correctamente");
		response.put("controlMadre", controlMadre);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/controlMadre")
	public ResponseEntity<?> create(@RequestBody ControlMadre controlMadre) {

		ControlMadre controlMadrenew = null;
		Map<String, Object> response = new HashMap<>();

		try { 
			controlMadrenew = (ControlMadre) controlMadreService.save(controlMadre);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
		response.put("controlMadre", controlMadrenew);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@PutMapping("/controlMadre/{id}")
	public ResponseEntity<?> update(@RequestBody ControlMadre controlMadre, @PathVariable Long id) {

		ControlMadre controlMadreActual = (ControlMadre) controlMadreService.findById(id);
		ControlMadre controlMadreUpdate = null;
		Map<String, Object> response = new HashMap<>();

		if (controlMadreActual == null) {
			response.put("mensaje",
					"Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		try {
			controlMadreActual.setFechaControl(controlMadre.getFechaControl());
			controlMadreActual.setFecha_programada(controlMadre.getFecha_programada());
			controlMadreActual.setObservaciones(controlMadre.getObservaciones());
			controlMadreActual.setTalla(controlMadre.getTalla());
			controlMadreActual.setPeso(controlMadre.getPeso());
			controlMadreActual.setNumeroControl(controlMadre.getNumeroControl());
			controlMadreActual.setTrabajoCentroSalud(controlMadre.getTrabajoCentroSalud());
			//corresponsabilidad madre
			

			controlMadreUpdate = (ControlMadre) controlMadreService.save(controlMadreActual);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("controlMadre", controlMadreUpdate);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@DeleteMapping("/controlMadre/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			controlMadreService.delete(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al eliminar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}
}
