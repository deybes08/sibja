package bo.gob.bja.rrhhbackend.controllers;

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

import bo.gob.bja.rrhhbackend.entities.Curso;
import bo.gob.bja.rrhhbackend.services.ICursoService;

@RestController
@RequestMapping("/api")
public class CursoRestCtrl {
    
    @Autowired
    private ICursoService cursoService;
    
    @GetMapping("/curso")
    public List<Curso> index(){
        return cursoService.findAll();
    }

    @GetMapping("/curso/{page}/{tematica}/{idFilePersonal}")
    public Page<Curso> index(@PathVariable Integer page, @PathVariable String tematica, @PathVariable Long idFilePersonal){
        return cursoService.findByCursoAndFilePersonal(tematica, idFilePersonal, PageRequest.of(page, 10));
    }

    @GetMapping("/curso/{id}")
    public ResponseEntity<?> show(@PathVariable Long id){
        
        Curso curso = null;
        Map<String, Object> response = new HashMap<>();

        try {
            curso = cursoService.findById(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        if (curso==null) {
            response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        return new ResponseEntity<Curso>(curso, HttpStatus.OK);
    }

    @PostMapping("/curso")
    public ResponseEntity<?> create(@RequestBody Curso curso) {
        Curso cursonew = null;
        Map<String, Object> response = new HashMap<>();

        try {
            cursonew = cursoService.save(curso);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
        response.put("curso", cursonew);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @PutMapping("/curso/{id}")
    public ResponseEntity<?> update(@RequestBody Curso curso, @PathVariable Long id) {
        
        Curso cursoActual = cursoService.findById(id);
        Curso cursoUpdate = null;
        Map<String, Object> response = new HashMap<>();

        if (cursoActual==null) {
            response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
            return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
        } 

        try {
            cursoActual.setInstitucion(curso.getInstitucion());
            cursoActual.setTematica(curso.getTematica());
            cursoActual.setTipoCurso(curso.getTipoCurso());
            cursoActual.setEstado(curso.getEstado());
            cursoActual.setModalidad(curso.getModalidad());
            cursoActual.setCargaHoraria(curso.getCargaHoraria());
            cursoActual.setFechaRealizada(curso.getFechaRealizada());
            cursoActual.setPais(curso.getPais());

            cursoUpdate = cursoService.save(cursoActual);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al actualizar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
        response.put("curso", cursoUpdate);
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @DeleteMapping("/curso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            cursoService.delete(id);
        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
        
    }
}
