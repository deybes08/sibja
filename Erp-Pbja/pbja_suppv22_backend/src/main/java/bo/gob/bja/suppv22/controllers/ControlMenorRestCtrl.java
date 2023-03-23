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

import bo.gob.bja.suppv22.entities.ControlMenor;
import bo.gob.bja.suppv22.services.IControlMenorService;

@RestController
@RequestMapping("/api")
public class ControlMenorRestCtrl {
	
	@Autowired
    private IControlMenorService controlMenorService;
    
    @GetMapping("/controlMenor/listapaginada/{page}")
	public List<ControlMenor> listar(@PathVariable Integer page) {
		return (List<ControlMenor>) controlMenorService.findAll();
	}

	@GetMapping("/controlMenor/{id}")
	public ResponseEntity<?> show(@PathVariable Long id) {

		ControlMenor controlMenor = null;
		Map<String, Object> response = new HashMap<>();

		try {
			controlMenor = (ControlMenor) controlMenorService.findById(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (controlMenor == null) {
			response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		response.put("mensaje", "Se ha obtenido los datos correctamente");
		response.put("controlMenor", controlMenor);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/controlMenor")
	public ResponseEntity<?> create(@RequestBody ControlMenor controlMenor) {

		ControlMenor controlMenornew = null;
		Map<String, Object> response = new HashMap<>();

		try { 
			controlMenornew = (ControlMenor) controlMenorService.save(controlMenor);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
		response.put("controlMenor", controlMenornew);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@PutMapping("/controlMenor/{id}")
	public ResponseEntity<?> update(@RequestBody ControlMenor controlMenor, @PathVariable Long id) {

		ControlMenor controlMenorActual = (ControlMenor) controlMenorService.findById(id);
		ControlMenor controlMenorUpdate = null;
		Map<String, Object> response = new HashMap<>();

		if (controlMenorActual == null) {
			response.put("mensaje",
					"Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		try {
			controlMenorActual.setFechaControl(controlMenor.getFechaControl());
			controlMenorActual.setFecha_programada(controlMenor.getFecha_programada());
			controlMenorActual.setObservaciones(controlMenor.getObservaciones());
			controlMenorActual.setTalla(controlMenor.getTalla());
			controlMenorActual.setPeso(controlMenor.getPeso());
			controlMenorActual.setNumeroControl(controlMenor.getNumeroControl());
			controlMenorActual.setTrabajoCentroSalud(controlMenor.getTrabajoCentroSalud());
			//corresponsabilidad madre
			

			controlMenorUpdate = (ControlMenor) controlMenorService.save(controlMenorActual);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("controlMenor", controlMenorUpdate);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@DeleteMapping("/controlMenor/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			controlMenorService.delete(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al eliminar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}
}
