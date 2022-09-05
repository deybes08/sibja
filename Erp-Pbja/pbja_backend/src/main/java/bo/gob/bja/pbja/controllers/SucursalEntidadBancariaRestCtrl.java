package bo.gob.bja.pbja.controllers;

import bo.gob.bja.pbja.entities.Municipio;
import bo.gob.bja.pbja.entities.SucursalEntidadBancaria;
import bo.gob.bja.pbja.services.ISucursalEntidadBancariaService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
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

@RestController
@RequestMapping("/api")
public class SucursalEntidadBancariaRestCtrl {

    @Autowired
    private ISucursalEntidadBancariaService sucursalentidadbancariaService;

    //private IMunicipioService municipiosService;
    @GetMapping("/sucursalentidadbancaria/page/{page}")
    public Page<SucursalEntidadBancaria> index(@PathVariable Integer page) {
        return sucursalentidadbancariaService.findAll(PageRequest.of(page, 10));
    }

    @GetMapping("/sucursalentidadbancaria/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        SucursalEntidadBancaria sucursalentidadbancaria = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sucursalentidadbancaria = sucursalentidadbancariaService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (sucursalentidadbancaria == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(sucursalentidadbancaria, HttpStatus.OK);
    }

    @PostMapping("/sucursalentidadbancaria")
    public ResponseEntity<?> create(@RequestBody SucursalEntidadBancaria sucursalentidadbancaria) {

        SucursalEntidadBancaria sucursalentidadbancariaNew = null;
        Map<String, Object> response = new HashMap<>();

        try {

            sucursalentidadbancariaNew = sucursalentidadbancariaService.save(sucursalentidadbancaria);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("sucursalentidadbancaria", sucursalentidadbancariaNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/sucursalentidadbancaria/{id}")
    public ResponseEntity<?> update(@RequestBody SucursalEntidadBancaria sucursalentidadbancaria, @PathVariable Long id) {

        SucursalEntidadBancaria sucursalentidadbancariaActual = sucursalentidadbancariaService.findById(id);
        SucursalEntidadBancaria sucursalentidadbancariaUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (sucursalentidadbancariaActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        try {
            sucursalentidadbancariaActual.setDireccion(sucursalentidadbancaria.getDireccion());
            sucursalentidadbancariaActual.setTelefono(sucursalentidadbancaria.getTelefono());

            sucursalentidadbancariaUpdate = sucursalentidadbancariaService.save(sucursalentidadbancariaActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("sucursalentidadbancaria", sucursalentidadbancariaUpdate);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/sucursalentidadbancaria/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            sucursalentidadbancariaService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/sucursalentidadbancaria/buscar/municipio/{idMunicipio}")
    public ResponseEntity<?> buscarmunicipio(@PathVariable Long idMunicipio) {

        List<SucursalEntidadBancaria> sucursalentidadbancaria = null;
        Map<String, Object> response = new HashMap<>();

        try {
            sucursalentidadbancaria = sucursalentidadbancariaService.findByMunicipioIdMunicipio(idMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (sucursalentidadbancaria == null) {
            response.put("mensaje", "El ID: ".concat(idMunicipio.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(sucursalentidadbancaria, HttpStatus.OK);
    }

}
