package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.entities.PermisoHora;
import bo.gob.bja.rrhhbackend.entities.Usuario;
import bo.gob.bja.rrhhbackend.services.IFilePersonalService;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import bo.gob.bja.rrhhbackend.services.IPermisoHoraService;
import bo.gob.bja.rrhhbackend.services.IUsuarioService;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class PermisoHoraRestCtrl {

    @Autowired
    private IPermisoHoraService permisHoraService;

    @Autowired
    private IPermisoEspecialService permisoEspecialService;
    
    @Autowired
    private IUsuarioService usuarioService;
    
    @Autowired
    private IFilePersonalService fllePersonalService;

    @GetMapping("/permisoHora/{id}")
    public List<PermisoHora> index(@PathVariable Long id) {
        return permisHoraService.findByIdJustificacion(id);
    }

    @PostMapping("/permisoHora")
    public ResponseEntity<?> create(@RequestBody PermisoHora permisoHora) {
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());
        
        FilePersonal filePersonal = fllePersonalService.findbyIdUsuario(usuario.getIdusuario());
        
        PermisoHora permisoHoraNew = null;
        Map<String, Object> response = new HashMap<>();

        LocalDate now = LocalDate.now();

        try {
            if (permisoHora.getPermisoEspecial().getIdJustificacion() == 0) {
                //registro de permiso especial
                PermisoEspecial permisoEspecial = new PermisoEspecial();
                PermisoEspecial permisoEspecialNew = null;
                permisoEspecial.setEstadoJustificacion("PENDIENTE");
                permisoEspecial.setFechaSolicitud(now);
                permisoEspecial.setAprobadoRrhh(Boolean.FALSE);
                permisoEspecial.setAprobadoSuperior(Boolean.FALSE);
                permisoEspecial.setFechaInicio(permisoHora.getPermisoEspecial().getFechaInicio());
                permisoEspecial.setFechaTermino(permisoHora.getPermisoEspecial().getFechaTermino());
                //
                permisoEspecial.setFilePersonal(filePersonal);
                //
                permisoEspecialNew = permisoEspecialService.save(permisoEspecial);

                permisoHora.setPermisoEspecial(permisoEspecialNew);
                permisoHoraNew = permisHoraService.save(permisoHora);
            } else {
                permisoHoraNew = permisHoraService.save(permisoHora);
            }

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("permisoEspecial", permisoHoraNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/permisoHora/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            permisHoraService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
}
