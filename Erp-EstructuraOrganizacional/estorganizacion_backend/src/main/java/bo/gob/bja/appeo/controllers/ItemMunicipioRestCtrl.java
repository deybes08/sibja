package bo.gob.bja.appeo.controllers;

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

import bo.gob.bja.appeo.entities.ItemMunicipio;
import bo.gob.bja.appeo.entities.Memorandum;
import bo.gob.bja.appeo.entities.Municipio;
import bo.gob.bja.appeo.services.IItemMunicipioService;

@RestController
@RequestMapping("/api")
public class ItemMunicipioRestCtrl {

    @Autowired
    private IItemMunicipioService itemMunicipioService;

    @GetMapping("/itemMunicipio")
    public List<ItemMunicipio> index() {
        return itemMunicipioService.findAll();
    }

    @GetMapping("/itemMunicipio/memorandum/{idMemorandum}")
    public ItemMunicipio findItemMemorandumByMemorandum(@PathVariable Long idMemorandum) {
        return itemMunicipioService.findByMemorandumIdMemorandum(idMemorandum);
    }

    @GetMapping("/itemMunicipio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        ItemMunicipio itemMunicipio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            itemMunicipio = itemMunicipioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (itemMunicipio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<ItemMunicipio>(itemMunicipio, HttpStatus.OK);
    }

    @PostMapping("/itemMunicipio")
    public ResponseEntity<?> create(@RequestBody ItemMunicipio itemMunicipio) {

        ItemMunicipio itemMunicipioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            itemMunicipioNew = itemMunicipioService.save(itemMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("itemMunicipio", itemMunicipioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/itemMunicipio/{id}")
    public ResponseEntity<?> update(@RequestBody ItemMunicipio itemMunicipio, @PathVariable Long id) {

        ItemMunicipio itemMunicipioActual = itemMunicipioService.findById(id);
        ItemMunicipio itemMunicipioUpdate = null;

        Map<String, Object> response = new HashMap<>();

        if (itemMunicipioActual == null) {
            response.put("mensaje",
                    "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            itemMunicipioActual.setEstado(itemMunicipio.getEstado());

            itemMunicipioUpdate = itemMunicipioService.save(itemMunicipioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("itemMunicipio", itemMunicipioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/itemMunicipio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            itemMunicipioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

    @PutMapping("/itemMunicipio/baja/{idMemorandum}/{idMunicipio}")
    public ResponseEntity<?> updateBaja(@PathVariable Long idMemorandum, @PathVariable Long idMunicipio) {

        Map<String, Object> response = new HashMap<>();

        try {

            itemMunicipioService.bajaItemMunicipio(idMemorandum, idMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/itemMunicipio/alta/{idMemorandum}/{idMunicipio}")
    public ResponseEntity<?> updateAlta(@PathVariable Long idMemorandum, @PathVariable Long idMunicipio) {

        Map<String, Object> response = new HashMap<>();

        try {

            itemMunicipioService.altaItemMunicipio(idMemorandum, idMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");

        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
}
