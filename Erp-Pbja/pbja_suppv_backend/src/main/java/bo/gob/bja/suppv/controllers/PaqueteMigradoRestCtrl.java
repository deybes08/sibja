package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.entities.PaqueteMigrado;
import bo.gob.bja.suppv.services.IPaqueteMigradoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api")
public class PaqueteMigradoRestCtrl {
	
    @Autowired
    private IPaqueteMigradoService paqueteMigradoService;
    
	@PostMapping("/paqueteMigrado")
	public ResponseEntity<?> create(@RequestBody PaqueteMigrado paqueteMigrado) {

		PaqueteMigrado paqueteMigradoNew = null;
		Map<String, Object> response = new HashMap<>();
		System.out.println(paqueteMigrado.getControlSubsidio());
		try {
			//paqueteMigrado.setDatosMigracion(paqueteMigrado.getDatosMigracion());
			//paqueteMigrado.setControlSubsidio(paqueteMigrado.getControlSubsidio());
			paqueteMigradoNew = paqueteMigradoService.save(paqueteMigrado);

		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
		response.put("PaqueteMigrado", paqueteMigradoNew);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
        
        @GetMapping("/paqueteMigrado/{id}")
        public ResponseEntity<?> show(@PathVariable Long id){
            PaqueteMigrado paqueteMigrado = null;
            Map<String, Object> response = new HashMap<>();

            try {
                paqueteMigrado = paqueteMigradoService.findByid(id);
            } catch (DataAccessException e) {
                response.put("mensaje", "Error al realizar la consulta en la base de datos");
                response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
            }
            if (paqueteMigrado == null) {
                response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
                return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
            } 

            return new ResponseEntity<>(paqueteMigrado, HttpStatus.OK);
        }
}
