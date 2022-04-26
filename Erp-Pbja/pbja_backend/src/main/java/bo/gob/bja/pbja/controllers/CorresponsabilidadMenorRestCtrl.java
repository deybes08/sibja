package bo.gob.bja.pbja.controllers;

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

import bo.gob.bja.pbja.entities.CorresponsabilidadMenor;
import bo.gob.bja.pbja.services.ICorresponsabilidadMenorService;

@RestController
@RequestMapping("/api")
public class CorresponsabilidadMenorRestCtrl {

    @Autowired
    private ICorresponsabilidadMenorService corresponsabilidadMenorService;
    
    @GetMapping("/corresponsabilidadMenor/listapaginada/{page}")
	public List<CorresponsabilidadMenor> listar(@PathVariable Integer page) {
		return (List<CorresponsabilidadMenor>) corresponsabilidadMenorService.findAll();
	}

	@GetMapping("/corresponsabilidadMenor/{id}")
	public ResponseEntity<?> show(@PathVariable Long id) {

		CorresponsabilidadMenor corresponsabilidadMenor = null;
		Map<String, Object> response = new HashMap<>();

		try {
			corresponsabilidadMenor = (CorresponsabilidadMenor) corresponsabilidadMenorService.findById(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (corresponsabilidadMenor == null) {
			response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		response.put("mensaje", "Se ha obtenido los datos correctamente");
		response.put("corresponsabilidadMenor", corresponsabilidadMenor);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/corresponsabilidadMenor")
	public ResponseEntity<?> create(@RequestBody CorresponsabilidadMenor corresponsabilidadMenor) {

		CorresponsabilidadMenor corresponsabilidadMenornew = null;
		Map<String, Object> response = new HashMap<>();

		try { 
			corresponsabilidadMenornew = (CorresponsabilidadMenor) corresponsabilidadMenorService.save(corresponsabilidadMenor);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
		response.put("corresponsabilidadMenor", corresponsabilidadMenornew);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@PutMapping("/corresponsabilidadMenor/{id}")
	public ResponseEntity<?> update(@RequestBody CorresponsabilidadMenor corresponsabilidadMenor, @PathVariable Long id) {

		CorresponsabilidadMenor corresponsabilidadMenorActual = (CorresponsabilidadMenor) corresponsabilidadMenorService.findById(id);
		CorresponsabilidadMenor corresponsabilidadMenorUpdate = null;
		Map<String, Object> response = new HashMap<>();

		if (corresponsabilidadMenorActual == null) {
			response.put("mensaje",
					"Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		try {
			corresponsabilidadMenorActual.setDiscapacidad(corresponsabilidadMenor.getDiscapacidad());
			corresponsabilidadMenorActual.setTrabajoCentroSalud(corresponsabilidadMenor.getTrabajoCentroSalud());
			//corresponsabilidad menor

			corresponsabilidadMenorUpdate = (CorresponsabilidadMenor) corresponsabilidadMenorService.save(corresponsabilidadMenorActual);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("corresponsabilidadMenor", corresponsabilidadMenorUpdate);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@DeleteMapping("/corresponsabilidadMenor/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			corresponsabilidadMenorService.delete(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al eliminar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}
}
