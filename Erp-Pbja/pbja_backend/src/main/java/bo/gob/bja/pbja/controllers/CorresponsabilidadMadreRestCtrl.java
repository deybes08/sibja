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

import bo.gob.bja.pbja.entities.CorresponsabilidadMadre;
import bo.gob.bja.pbja.services.ICorresponsabilidadMadreService;

@RestController
@RequestMapping("/api")
public class CorresponsabilidadMadreRestCtrl {

    @Autowired
    private ICorresponsabilidadMadreService corresponsabilidadMadreService;
    
    @GetMapping("/corresponsabilidadMadre/listapaginada/{page}")
	public List<CorresponsabilidadMadre> listar(@PathVariable Integer page) {
		return (List<CorresponsabilidadMadre>) corresponsabilidadMadreService.findAll();
	}

	@GetMapping("/corresponsabilidadMadre/{id}")
	public ResponseEntity<?> show(@PathVariable Long id) {

		CorresponsabilidadMadre corresponsabilidadMadre = null;
		Map<String, Object> response = new HashMap<>();

		try {
			corresponsabilidadMadre = (CorresponsabilidadMadre) corresponsabilidadMadreService.findById(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (corresponsabilidadMadre == null) {
			response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		response.put("mensaje", "Se ha obtenido los datos correctamente");
		response.put("corresponsabilidadMadre", corresponsabilidadMadre);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}

	@PostMapping("/corresponsabilidadMadre")
	public ResponseEntity<?> create(@RequestBody CorresponsabilidadMadre corresponsabilidadMadre) {

		CorresponsabilidadMadre corresponsabilidadMadrenew = null;
		Map<String, Object> response = new HashMap<>();

		try { 
			corresponsabilidadMadrenew = (CorresponsabilidadMadre) corresponsabilidadMadreService.save(corresponsabilidadMadre);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
		response.put("corresponsabilidadMadre", corresponsabilidadMadrenew);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@PutMapping("/corresponsabilidadMadre/{id}")
	public ResponseEntity<?> update(@RequestBody CorresponsabilidadMadre corresponsabilidadMadre, @PathVariable Long id) {

		CorresponsabilidadMadre corresponsabilidadMadreActual = (CorresponsabilidadMadre) corresponsabilidadMadreService.findById(id);
		CorresponsabilidadMadre corresponsabilidadMadreUpdate = null;
		Map<String, Object> response = new HashMap<>();

		if (corresponsabilidadMadreActual == null) {
			response.put("mensaje",
					"Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		try {
			corresponsabilidadMadreActual.setDiscapacidad(corresponsabilidadMadre.getDiscapacidad());
			corresponsabilidadMadreActual.setTrabajoCentroSalud(corresponsabilidadMadre.getTrabajoCentroSalud());
			//corresponsabilidad madre
			corresponsabilidadMadreActual.setNumeroEmbarazo(corresponsabilidadMadre.getNumeroEmbarazo());
			corresponsabilidadMadreActual.setFechaUltimaMenstruacion(corresponsabilidadMadre.getFechaUltimaMenstruacion());
			corresponsabilidadMadreActual.setFechaUltimoParto(corresponsabilidadMadre.getFechaUltimoParto());
			corresponsabilidadMadreActual.setDiagnosticoCie10(corresponsabilidadMadre.getDiagnosticoCie10());
			corresponsabilidadMadreActual.setAro(corresponsabilidadMadre.getAro());

			corresponsabilidadMadreUpdate = (CorresponsabilidadMadre) corresponsabilidadMadreService.save(corresponsabilidadMadreActual);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("corresponsabilidadMadre", corresponsabilidadMadreUpdate);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@DeleteMapping("/corresponsabilidadMadre/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		Map<String, Object> response = new HashMap<>();
		try {
			corresponsabilidadMadreService.delete(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al eliminar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}
}
