package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Departamento;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.services.IDepartamentoService;
import bo.gob.bja.suppv.services.IUsuarioService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class DepartamentoRestCtrl {

    @Autowired
    private IDepartamentoService departamentoService;

    @Autowired
    private IUsuarioService usuarioService;

    @GetMapping("/departamento/departamentosUsuario")
    public ResponseEntity<?> departamentosUsuario() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        List<Departamento> departamentos = null;
        Departamento departamentoBase = null;

        Map<String, Object> response = new HashMap<>();

        try {
            departamentos = departamentoService.departamentosAsignados(usuario.getIdusuario());
            departamentoBase = departamentoService.departamentosBaseTrabajo(usuario.getIdusuario());
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        if (departamentoBase == null) {
            response.put("mensaje", "El ID: ".concat(usuario.getIdusuario().toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        response.put("mensaje", "Se ha obtenido correctamente los datos");
        response.put("departamentos", departamentos);
        response.put("departamento", departamentoBase);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
