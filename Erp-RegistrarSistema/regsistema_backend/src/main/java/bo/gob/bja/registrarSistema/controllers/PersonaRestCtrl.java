package bo.gob.bja.registrarSistema.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.registrarSistema.entities.Persona;
import bo.gob.bja.registrarSistema.entities.Usuario;
import bo.gob.bja.registrarSistema.services.IPersonaService;
import bo.gob.bja.registrarSistema.services.IUsuarioService;
import java.sql.Date;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

@RestController
@RequestMapping("/api")
public class PersonaRestCtrl {
    
    @Autowired
    private IPersonaService personaService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    
    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
    
    @GetMapping("/persona")
    public List<Persona> index(){
        return personaService.findAll();
    }

    @GetMapping("/persona/page/{page}/{nombre}")
    public Page<Persona> index(@PathVariable Integer page, @PathVariable String nombre){

        if( nombre.equals("*") ){
            nombre = "%";
        }

        Page<Persona> persona = personaService.findPersona(nombre, PageRequest.of(page, 10));

        if (persona.isEmpty() && page != 0) {
            persona = personaService.findPersona(nombre, PageRequest.of(0, 10));
        }
        return persona;
    }



    @GetMapping("/persona/buscar/{buscar}")
    public List<Persona> findByPersonas(@PathVariable String buscar){
        return personaService.findByPersonas(buscar);
    }

    @PostMapping("/persona/usuario")
    public ResponseEntity<?> createUsuario(@RequestBody Usuario usuario) {
        Usuario usuairoNew = null;
        Map<String, Object> response = new HashMap<>();

        usuario.setPersona(personaService.findById(usuario.getPersona().getIdpersona()));
        usuario.setUsuario(usuario.getUsuario().replaceAll("\\s",""));
        usuario.setClave(passwordEncoder.encode(usuario.getUsuario().replaceAll("\\s","")));

        try {
            usuairoNew = usuarioService.save(usuario);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("usuario", usuairoNew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/persona/usuario/{id}")
    public ResponseEntity<?> updateUsuario(@RequestBody Usuario usuario, @PathVariable Long id) {
        
        Usuario usuarioActual = usuarioService.findById(id);
        Usuario usuarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (usuarioActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            usuarioActual.setClave(passwordEncoder.encode(usuario.getClave()));
            usuarioActual.setActivo(usuario.getActivo());
            usuarioUpdate = usuarioService.save(usuarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("usuario", usuarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/persona/restablecerPassword/{id}")
    public ResponseEntity<?> restablecierPasswordUsuario(@RequestBody Usuario usuario, @PathVariable Long id) {
        
        Usuario usuarioActual = usuarioService.findById(id);
        Usuario usuarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (usuarioActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            usuarioActual.setClave(passwordEncoder.encode(usuario.getUsuario()));
            usuarioUpdate = usuarioService.save(usuarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("usuario", usuarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/persona/usuariopermiso/{id}")
    public ResponseEntity<?> updateUsuarioPermiso(@RequestBody Usuario usuario, @PathVariable Long id) {
        
        Usuario usuarioActual = usuarioService.findById(id);
        Usuario usuarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (usuarioActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            usuarioActual.setPermisos(usuario.getPermisos());
            usuarioUpdate = usuarioService.save(usuarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("usuario", usuarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    
    @PutMapping("/persona/usuarioestado/{id}")
    public ResponseEntity<?> updateUsuarioEstado(@RequestBody Usuario usuario, @PathVariable Long id) {
        
        Usuario usuarioActual = usuarioService.findById(id);
        Usuario usuarioUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (usuarioActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            usuarioActual.setActivo(usuario.getActivo());
            usuarioUpdate = usuarioService.save(usuarioActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("usuario", usuarioUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @GetMapping("/persona/getusuario/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Usuario usuario = null;
        Map<String, Object> response = new HashMap<>();

        try {
            usuario = usuarioService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        if (usuario==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(usuario, HttpStatus.OK);
    }
    
    @GetMapping("/persona/buscarPersonaAutorizada/{nroDocumento}/{fechaNacimiento}")
    public ResponseEntity<?> buscarPersonaAutorizada(@PathVariable String nroDocumento, @PathVariable String fechaNacimiento) {  
        Map<String, Object> response = new HashMap<>();     
        try {
            Date.valueOf(fechaNacimiento);
        } catch (Exception e) {
            response.put("mensaje", "La fecha de nacimiento no es válida");
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }
        if(nroDocumento==null || "".equals(nroDocumento)){
            response.put("mensaje", "El nro de documento y la fecha de nacimiento son requeridos");
            return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
        }else{
            response.put("persona", personaService.buscarPersonaAutorizada(nroDocumento, Date.valueOf(fechaNacimiento)));
            return new ResponseEntity<>(response,HttpStatus.OK);
        }    
        
    }
}

