package bo.gob.bja.rrhhbackend.controllers;

import bo.gob.bja.rrhhbackend.entities.CronogramaReposicionPermiso;
import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import bo.gob.bja.rrhhbackend.services.ICronogramaReposicionPermisoService;
import bo.gob.bja.rrhhbackend.services.IPermisoEspecialService;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CronogramaPermisoReposicionRestCtrl {

    @Autowired
    private IPermisoEspecialService permisoEspecialService;

    @Autowired
    private ICronogramaReposicionPermisoService cronogramaPermisoReposicionService;

    @GetMapping("/cronogramaReposicionPermiso/{id}")
    public List<CronogramaReposicionPermiso> index(@PathVariable Long id) {
        return cronogramaPermisoReposicionService.findByIdJustificacion(id);
    }

    @PostMapping("/cronogramaReposicionPermiso")
    public ResponseEntity<?> create(@RequestBody CronogramaReposicionPermiso crogramaReposicion) throws ParseException {
              
        Map<String, Object> response = new HashMap<>();
        Long idJustificacion = crogramaReposicion.getPermisoEspecial().getIdJustificacion();
        PermisoEspecial permisoSolicitado = permisoEspecialService.findById(idJustificacion);
               
        System.out.println("fecha sol: "+ permisoSolicitado.getFechaInicio());
        System.out.println("fecha que repondra: "+ crogramaReposicion.getFecha());
        
        LocalDate fechaSol = permisoSolicitado.getFechaInicio();        
        LocalDate fecRep = LocalDate.ofInstant(crogramaReposicion.getFecha().toInstant(), ZoneId.systemDefault());
                
        if ( verificaMismaFecha(idJustificacion, crogramaReposicion.getFecha())) {            
            
            if( fechaSol.compareTo(fecRep)==0 ){
                response.put("mensaje", "No puede agregar la misma fecha de solicitud.");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }else{
                CronogramaReposicionPermiso croogramaNew;
                try {
                    crogramaReposicion.setEstadoRegistro(Boolean.TRUE);
                    croogramaNew = cronogramaPermisoReposicionService.save(crogramaReposicion);

                } catch (DataAccessException e) {
                    response.put("mensaje", "Error al realizar la consulta en la base de datos");
                    response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                }
                if (verificaCompletado(idJustificacion)) {
                    PermisoEspecial permisoEspecialUpdate = permisoEspecialService.findById(idJustificacion);
                    permisoEspecialUpdate.setCompletado(Boolean.TRUE);
                    permisoEspecialService.save(permisoEspecialUpdate);
                }
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("permisoEspecial", croogramaNew);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            }            
        } else {            
            response.put("mensaje", "No puede agregar la misma fecha al cronograma.");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }   
    }

    @DeleteMapping("/cronogramaReposicionPermiso/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {

        CronogramaReposicionPermiso cronograma = cronogramaPermisoReposicionService.findById(id);

        Map<String, Object> response = new HashMap<>();
        try {
            cronogramaPermisoReposicionService.delete(id);

            PermisoEspecial permisoEspecialUpdate = permisoEspecialService.findById(cronograma.getPermisoEspecial().getIdJustificacion());
            permisoEspecialUpdate.setCompletado(Boolean.FALSE);
            permisoEspecialService.save(permisoEspecialUpdate);

        } catch (DataAccessException e) {
            response.put("mensaje", "Error al eliminar en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
    
    public Boolean verificaCompletado(Long id){
        PermisoEspecial permiso = permisoEspecialService.findById(id);
        List<CronogramaReposicionPermiso> cronograma = cronogramaPermisoReposicionService.findByIdJustificacion(id);
                
        int totalHorasAlmacenadas = 0;
        for (int i = 0; i < cronograma.size(); i++) {    
            totalHorasAlmacenadas += cronograma.get(i).getCantidadHora();      
        }
        if( totalHorasAlmacenadas < permiso.getCantidadHoras()){
            return false;
        }else{
            return true;
        }
        
    }
    
    public Boolean verificaMismaFecha(Long id, Date fecha){
        List<CronogramaReposicionPermiso> cronograma = cronogramaPermisoReposicionService.findByIdJustificacion(id);
        
        String pattern = "yyyy-MM-dd";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        String date = simpleDateFormat.format(fecha);
        
        for (int i = 0; i < cronograma.size(); i++) {            
            
            if( date.equals(cronograma.get(i).getFecha().toString())){
                return false;
            }
        }
        return true;
    }
}
