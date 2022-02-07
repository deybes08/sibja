package bo.gob.presidencia.appReloj.controllers;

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

import bo.gob.presidencia.appReloj.entities.MarcadorBiometrico;
import bo.gob.presidencia.appReloj.services.IMarcadorBiometricoService;

@RestController
@RequestMapping("/api")
public class MarcadorBiometricoRestImpl {
    
    @Autowired
    private IMarcadorBiometricoService marcadobioService;
    
    @GetMapping("/marcadorbiometrico/page/{page}")
    public Page<MarcadorBiometrico> index(@PathVariable Integer page){
        return marcadobioService.findAll(PageRequest.of(page, 10));
    }
    
    @GetMapping("/marcadorbiometrico")
    public List<MarcadorBiometrico> findByMarcadores(){
        return marcadobioService.findAllMarcadores();
    }
    
    @GetMapping("/marcadorbiometrico/page/{page}/piso/{idpiso}")
    public Page<MarcadorBiometrico> marcadoresByPiso(@PathVariable Integer page, @PathVariable Long idpiso){
        return marcadobioService.findByPisoIdPiso(idpiso, PageRequest.of(page, 10));
    }
    
    @GetMapping("marcadorbiometrico/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        MarcadorBiometrico marcadorbio = null;
        Map<String, Object> response = new HashMap<>();
        try {
            marcadorbio = marcadobioService.findById(id);
        } catch (DataAccessException e) {
            response.put("Mensaje", "Error al realizar la consulta a la Base de Datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);                        
        }
        
        if (marcadorbio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<MarcadorBiometrico>(marcadorbio, HttpStatus.OK);
    }

    @GetMapping("/marcadorbiometrico/{page}/{nombre}")
    public Page<MarcadorBiometrico> index(@PathVariable Integer page, @PathVariable String nombre){
        return marcadobioService.findByNombreMarcadorContainingIgnoreCase(nombre, PageRequest.of(page, 10));
    }

    @PostMapping("/marcadorbiometrico")
    public ResponseEntity<?> create(@RequestBody MarcadorBiometrico marcadorbio) {
        MarcadorBiometrico marcadorbionew = null;
        Map<String, Object> response = new HashMap<>();
        
        try {
            response.put("mensaje", marcadorbio);
            marcadorbionew = marcadobioService.save(marcadorbio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos.");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("Marcado Dactilar", marcadorbionew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/marcadorbiometrico/{id}")
    public ResponseEntity<?> update (@RequestBody MarcadorBiometrico marcadorbio, @PathVariable Long id){
        
        MarcadorBiometrico marcadorbioActual = marcadobioService.findById(id);
        MarcadorBiometrico marcadorbioUpdate = null;
        Map<String, Object> response = new HashMap<>();
        
        if (marcadorbioActual == null){
            response.put("mensaje", "Error: no se pudo editar el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }
        
        try {
            marcadorbioActual.setIp(marcadorbio.getIp());
            marcadorbioActual.setMarca(marcadorbio.getMarca());
            marcadorbioActual.setModelo(marcadorbio.getModelo());
            marcadorbioActual.setNfc(marcadorbio.getNfc());
            marcadorbioActual.setPin(marcadorbio.getPin());
            marcadorbioActual.setReconocimientofacial(marcadorbio.getReconocimientofacial());
            marcadorbioActual.setReconocimientodactilar(marcadorbio.getReconocimientodactilar());
            marcadorbioActual.setUbicacion(marcadorbio.getUbicacion());
            marcadorbioActual.setPuerto(marcadorbio.getPuerto());
            marcadorbioActual.setEstadoRegistro(marcadorbio.getEstadoRegistro());

            marcadorbioUpdate = marcadobioService.save(marcadorbioActual);            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("Marcador Dactilar", marcadorbioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }
    
    @DeleteMapping("/marcadorbiometrico/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            marcadobioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
