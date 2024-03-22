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
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;
import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.services.IMunicipioService;
import bo.gob.bja.registrarSistema.services.IUsuarioService;

@RestController
@RequestMapping("/api")
public class MunicipioRestCtrl {

    @Autowired
    private IMunicipioService municipioService;

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/municipio")
    public List<Municipio> index() {
        return municipioService.findAll();
    }

    @GetMapping("/municipio/activos")
    public List<Municipio> findAllMunicipiosActivos() {
        return municipioService.findAllMunicipiosActivos();
    }

    @GetMapping("/municipio/reporte/{idDepartamento}")
    public List<Municipio> findMunicipiosByDepartamento(@PathVariable Long idDepartamento) {
        
        List<Municipio> municipios = municipioService.findMunicipiosByDepartamento(idDepartamento);

        Municipio municipio = new Municipio();
        municipio.setCodigo("0");
        municipio.setDescripcion("Todos");
        municipio.setEstado(true);
        municipio.setIdMunicipio(0L);
        municipio.setProvincia(null);

        municipios.add(0, municipio);

        return municipios;
    }

    @GetMapping("/municipio/sinAsignar/{idDepartamento}/{idOrganigramaDetalle}")
    public List<Municipio> municipiosSinAsignar(@PathVariable Long idDepartamento, @PathVariable Long idOrganigramaDetalle) {
        return municipioService.findMunicipiosSinAsignar(idDepartamento, idOrganigramaDetalle);
    }

    @GetMapping("/municipio/activos/{provincia}")
    public List<Municipio> municipiosActivosPorProvincia(@PathVariable Provincia provincia) {
        return municipioService.findByProvinciaAndEstadoTrue(provincia);
    }

    @GetMapping("/municipio/asignados/{idPersona}")
    public List<Municipio> municipiosAsignadosMedico(@PathVariable Long idPersona) {
        return municipioService.findMunicipiosAsignadosAllMedico(idPersona);
    }

    @GetMapping("/municipio/asignados/medico")
    public List<Municipio> municipiosAsignadosMedicoReporte() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        List<Municipio> municipios = municipioService.findMunicipiosAsignadosAllMedico(usuario.getPersona().getIdpersona());
        Municipio municipio = new Municipio();

        if(!municipios.isEmpty()) {
            municipio.setIdMunicipio(0L);
            municipio.setCodigo("0");
            municipio.setDescripcion("Todos");

            municipios.add(0, municipio);
        }

        return municipios;
    }

    @GetMapping("/municipio/libres/{idProvincia}/{idRedSalud}")
    public List<Municipio> municipiosLibres(@PathVariable Long idProvincia, @PathVariable Long idRedSalud) {
        return municipioService.findMunicipiosLibresByRedSaludAndProvincia(idProvincia, idRedSalud);
    }

    @GetMapping("/municipio/asignadosByMemorandum/{idMemorandum}/{idProvincia}")
    public List<Municipio> municipiosAsignadosByMemorandum(@PathVariable Long idMemorandum, @PathVariable Long idProvincia) {
        return municipioService.findMunicipiosLibrePorMemorandumAndProvincia(idMemorandum, idProvincia);
    }

    @GetMapping("/municipio/page/{page}/{descripcion}/{provincia}")
    public Page<Municipio> findByDescripcionAndDepartamento(@PathVariable Integer page, @PathVariable String descripcion,
            @PathVariable Provincia provincia) {
        if (descripcion.isEmpty()) {
            descripcion = "";
        }
        return municipioService.findByDescripcionAndProvinciaOrderByDescripcionDesc(descripcion, provincia, PageRequest.of(page, 10));
    }

    @GetMapping("/municipio/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {

        Municipio municipio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            municipio = municipioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (municipio == null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<Municipio>(municipio, HttpStatus.OK);
    }

    @PostMapping("/municipio")
    public ResponseEntity<?> create(@RequestBody Municipio municipio) {

        Municipio municipioNew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            municipioNew = municipioService.save(municipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("municipio", municipioNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/municipio/{id}")
    public ResponseEntity<?> update(@RequestBody Municipio municipio, @PathVariable Long id) {

        Municipio municipioActual = municipioService.findById(id);
        Municipio municipioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (municipioActual == null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        }

        try {
            municipioActual.setCodigo(municipio.getCodigo());
            municipioActual.setDescripcion(municipio.getDescripcion());
            municipioActual.setEstado(municipio.getEstado());
            municipioActual.setProvincia(municipio.getProvincia());

            municipioUpdate = municipioService.save(municipioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("municipio", municipioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/municipio/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            municipioService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

    }

    @GetMapping("/municipio/codigo/{codigoMunicipio}")
    public ResponseEntity<?> findByCodigoAndEstadoTrue(@PathVariable String codigoMunicipio){

        Municipio municipio = null;
        Map<String, Object> response = new HashMap<>();

        try {
            municipio = municipioService.findByCodigoAndEstadoTrue(codigoMunicipio);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (municipio == null) {
            response.put("mensaje", "El Código: ".concat(codigoMunicipio.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Municipio>(municipio, HttpStatus.OK);
    }
    
    
    @GetMapping("/municipio/departamento/{id}")
    public List<Municipio> municipiosActivosPorDepartamento(@PathVariable Long id) {
        return municipioService.findMunicipiosPorDepartamento(id);
    }
    
    @GetMapping("/municipio/municipalityAssignedByCodeDepartamento/{codeDepartment}")
    public List<Municipio> findAllMunicipalityAssignedByCodeDepartamento(@PathVariable List<String> codeDepartment){
        return municipioService.findAllMunicipalityAssignedByCodeDepartamento(codeDepartment);
    }    
    
}
