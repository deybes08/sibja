package bo.gob.bja.bancarizacion.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.bancarizacion.entities.Beneficiario;
import bo.gob.bja.bancarizacion.entities.Seguimiento;
import bo.gob.bja.bancarizacion.entitiesDtos.DataDesbancarizacionDTO;
import bo.gob.bja.bancarizacion.entitiesDtos.DataDesbancarizadosDTO;
import bo.gob.bja.bancarizacion.services.IBeneficiarioService;
import bo.gob.bja.bancarizacion.services.IPersonaService;
import bo.gob.bja.bancarizacion.services.ISeguimientoService;

@RestController
@RequestMapping("/api")
public class DesbancarizarRestCtrl {
    
    @Autowired
    private IPersonaService personaService;

    @Autowired
    private ISeguimientoService seguimientoService;

    @Autowired
    private IBeneficiarioService beneficiarioService;

    @PostMapping("/desbancarizar")
    public ResponseEntity<?> create(@RequestBody DataDesbancarizacionDTO data) {

        Beneficiario beneficiario = beneficiarioService.findBeneficiaria(data.getNroDocumento());

        
        Map<String, Object> response = new HashMap<>();
        
        
        try {
            if(beneficiario != null) {
                
                List<Seguimiento> seguimientoList = new ArrayList<Seguimiento>();

                seguimientoList = beneficiario.getSeguimientos();
                Seguimiento seguimientoNew = new Seguimiento();
                
                seguimientoNew.setObservacion("Desbancarizacion de Beneficiario de a cuerdo a Hoja de Ruta : " + data.getHojaDeRuta());
                
                seguimientoList.add(seguimientoNew);

                beneficiario.setSeguimientos(seguimientoList);
                beneficiarioService.save(beneficiario);


                response.put("seguimiento", seguimientoNew);
            }

            if(data.getTipo().equals("MADRE")) {
                personaService.updateMadre(data.getNroDocumento());
            } else {
                personaService.updateTutor(data.getNroDocumento());
            }
            
        } catch (DataAccessException e) {
            response.put("status", 500);
            response.put("mensaje", "Error al realizar la consulta en la base de datos");
            response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<Map<String, Object>>(response,HttpStatus.INTERNAL_SERVER_ERROR);
        }
        response.put("status", 201);
        response.put("mensaje", "Se desbancarizo correctamente");
        return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
    }

    @GetMapping("/desbancarizadas")
    public List<DataDesbancarizadosDTO> index(){
        return seguimientoService.desbancarizados();
    }
}
