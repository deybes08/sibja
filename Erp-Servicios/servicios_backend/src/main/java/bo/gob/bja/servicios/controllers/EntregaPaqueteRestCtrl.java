package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class EntregaPaqueteRestCtrl {

    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;

    @PostMapping("/entregaPaquete")
    public ResponseEntity<?> create(@RequestBody EntregaPaqueteDTO entregaPaquete) {

        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();
        Map<String, Object> response = new HashMap<>();
        
        //todos los campos fueron enviados ??
        
        //la fecha tiene formato correcto
        
        //la hora tiene formato correcto
        
        //el nro de paquete ya fue entregado?
        
        //existe el punto distribucion?
        
        
        try {
            PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.findById(entregaPaquete.getIdPaqueteHabilitado());
            PuntoDistribucionSedem puntoDistribucionSedem = puntoDistribucionSedemService.findById(entregaPaquete.getIdPuntoDistribucionSedem());

            entregaPaqueteCast.setFechaEntrega(entregaPaquete.getFechaEntrega());
            entregaPaqueteCast.setHoraEntrega(entregaPaquete.getHoraEntrega());
            entregaPaqueteCast.setNroDistribucion(entregaPaquete.getNroDistribucion());
            entregaPaqueteCast.setEntregadoBrigada(entregaPaquete.getEntregadoBrigada());
            entregaPaqueteCast.setPaqueteHabilitado(paqueteHabilitado);
            entregaPaqueteCast.setPuntoDistribucionSedem(puntoDistribucionSedem);

            entregaPaqueteNew = entregaPaqueteService.save(entregaPaqueteCast);
            
            paqueteHabilitado.setEstado("ENTREGADO");
            paqueteHabilitadoService.save(paqueteHabilitado);
            
        } catch (DataAccessException e) {
            response.put("mensaje", "Error, el proceso no puedo completarse");
            response.put("codigo", 0);
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("mensaje", "Proceso completado");
        response.put("codigo", 1);
        response.put("entregaPaquete", entregaPaqueteNew);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
