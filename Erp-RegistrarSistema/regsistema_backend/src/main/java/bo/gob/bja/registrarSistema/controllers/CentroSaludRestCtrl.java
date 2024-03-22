package bo.gob.bja.registrarSistema.controllers;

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

import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;
import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.services.ICentroSaludService;
import bo.gob.bja.registrarSistema.services.IUsuarioService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api")
public class CentroSaludRestCtrl {

    @Autowired
    private ICentroSaludService centroSaludService;
    
    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/centroSalud")
    public List<CentroSalud> index() {
        return centroSaludService.findAll();
    }

    @GetMapping("/centroSalud/centrosSaludDisponible/{municipio}")
    public List<CentroSalud> findByPersonas(@PathVariable Municipio municipio) {
        return centroSaludService.findCentroSaludDisponiblesByMunicipio(municipio);
    }

    @GetMapping("/centroSalud/centrosSaludDisponibleByMunicipioAsignacion/{idMunicipio}/{idPersona}")
    public List<CentroSalud> findCentroSaludLibresSinAsignar(@PathVariable Long idMunicipio, @PathVariable Long idPersona) {
        return centroSaludService.findCentroSaludByMunicipioAndAsignacionMedico(idMunicipio, idPersona);
    }

    @GetMapping("/centroSalud/departamento/{idDepartamento}")
    public List<CentroSalud> findByDepartamento(@PathVariable Long idDepartamento) {
        return centroSaludService.findCentroSaludByDepartamento(idDepartamento);
    }

    @GetMapping("/centroSalud/asignadosByRed/page/{page}/{descripcion}/{redSalud}")
    public Page<CentroSalud> findByDescripcionAndRedSaludAsignados(@PathVariable Integer page, @PathVariable String descripcion,
            @PathVariable RedSalud redSalud) {
        if (descripcion.isEmpty()) {
            descripcion = "";
        }
        return centroSaludService.findByDescripcionAndRedSaludAsignados(descripcion, redSalud, PageRequest.of(page, 10));
    }

    @GetMapping("/centroSalud/page/{page}/{descripcion}/{municipio}")
    public Page<CentroSalud> findByMunicipio(@PathVariable Integer page, @PathVariable String descripcion,
            @PathVariable Municipio municipio) {
        if (descripcion.isEmpty()) {
            descripcion = "";
        }
        return centroSaludService.findByDescripcionAndMunicipioOrderByCodigoDesc(descripcion, municipio, PageRequest.of(page, 10));
    }

    @GetMapping("/centroSalud/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        CentroSalud centroSalud = null;
        Map<String, Object> response = new HashMap<>();

        try {
            centroSalud = centroSaludService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (centroSalud == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<CentroSalud>(centroSalud, HttpStatus.OK);
    }

    @PostMapping("/centroSalud")
    public ResponseEntity<?> create(@RequestBody CentroSalud centroSalud) {

        CentroSalud centroSaludNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            centroSaludNew = centroSaludService.save(centroSalud);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("centroSalud", centroSaludNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/centroSalud/{id}")
    public ResponseEntity<?> update(@RequestBody CentroSalud centroSalud, @PathVariable Long id) {

        CentroSalud centroSaludActual = centroSaludService.findById(id);
        CentroSalud centroSaludUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (centroSaludActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            centroSaludActual.setCodigo(centroSalud.getCodigo());
            centroSaludActual.setDireccion(centroSalud.getDireccion());
            centroSaludActual.setMunicipio(centroSalud.getMunicipio());
            centroSaludActual.setNombreCentroSalud(centroSalud.getNombreCentroSalud());
            centroSaludActual.setTelefono(centroSalud.getTelefono());
            centroSaludActual.setEstado(centroSalud.getEstado());
            centroSaludActual.setLatitud(centroSalud.getLatitud());
            centroSaludActual.setLongitud(centroSalud.getLongitud());

            centroSaludUpdate = centroSaludService.save(centroSaludActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("centroSalud", centroSaludUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/centroSalud/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            centroSaludService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }
    
    @GetMapping("/centroSalud/centrosSaludAsignadosMedico/{idpersona}")
    public List<CentroSalud> findAllCentrosSaludAsignadosMedico(@PathVariable Long idpersona){
        return centroSaludService.findAllCentrosSaludAsignadosMedico(idpersona);
    }

    @GetMapping("/centroSalud/todos/centrosSaludAsignadosMedico")
    public List<CentroSalud> findAllCentrosSaludAsignadosMedicoReporte(){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        List<CentroSalud> listCentroSalud = centroSaludService.findAllCentrosSaludAsignadosMedico(usuario.getPersona().getIdpersona());
        CentroSalud centroSalud = new CentroSalud();

        if(!listCentroSalud.isEmpty()) {
            centroSalud.setCodigo("0");
            centroSalud.setIdCentroSalud(0L);
            centroSalud.setNombreCentroSalud("Todos");
            listCentroSalud.add(0, centroSalud);
        } 

        return listCentroSalud;
    }

    @GetMapping("/centroSalud/municipio/centrosSaludAsignadosMedico/{idMunicipio}")
    public List<CentroSalud> findAllCentrosSaludMunicipioAsignadosMedicoReporte(@PathVariable Long idMunicipio){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        List<CentroSalud> listCentroSalud = centroSaludService.findAllCentrosSaludAsignadosMedicoMunicipio(idMunicipio ,usuario.getPersona().getIdpersona());
        CentroSalud centroSalud = new CentroSalud();

        if(!listCentroSalud.isEmpty()) {
            centroSalud.setCodigo("0");
            centroSalud.setIdCentroSalud(0L);
            centroSalud.setNombreCentroSalud("Todos");
            listCentroSalud.add(0, centroSalud);
        } 

        return listCentroSalud;
    }
    
    @GetMapping("/centroSalud/centrosAsignadosMedico")
    public List<CentroSalud> centrosAsignadosMedico() {        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());        
        return centroSaludService.centrosAsignadosMedico(usuario.getPersona().getIdpersona());
    }
    
    @GetMapping("/centroSalud/healthCenterAssignedDepartment/{idDepartment}")
    public List<CentroSalud> healthCenterAssignedDepartment(@PathVariable Long idDepartment) {
        return centroSaludService.findAllHealthCenterAssignedDepartment(idDepartment);
    }   
        
    @GetMapping("/centroSalud/searchByDescripcion/{descripcion}")
    public List<CentroSalud> searchByDescripcion(@PathVariable String descripcion) {
        return centroSaludService.searchByDescripcion(descripcion);
    }
    
    @GetMapping("/centroSalud/findById/{id}")
    public List<CentroSalud> findById(@PathVariable Long id) {
        return centroSaludService.findByIdList(id);
    }
    
    @GetMapping("/centroSalud/healthCenterAssignedRedHealth/{idRedSalud}")
    public List<CentroSalud> healthCenterAssignedRedHealth(@PathVariable Long idRedSalud) {
        return centroSaludService.findAllHealthCenterAssignedRedHealth(idRedSalud);
    }   
    
    @GetMapping("/centroSalud/healthCenterAssignedByCodeHealthNetwork/{codeHealthNetwork}")
    public List<CentroSalud> findAllHealthCenterAssignedByCodeHealthNetwork(@PathVariable List<String> codeHealthNetwork) {
        return centroSaludService.findAllHealthCenterAssignedByCodeHealthNetwork(codeHealthNetwork);
    }   
    
}
