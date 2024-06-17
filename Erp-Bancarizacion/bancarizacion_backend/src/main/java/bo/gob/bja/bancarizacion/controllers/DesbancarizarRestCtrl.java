package bo.gob.bja.bancarizacion.controllers;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.bancarizacion.entities.Beneficiario;
import bo.gob.bja.bancarizacion.entities.DetalleDesbancarizacion;
import bo.gob.bja.bancarizacion.entities.Seguimiento;
import bo.gob.bja.bancarizacion.entities.Usuario;
import bo.gob.bja.bancarizacion.entitiesDtos.DataDesbancarizacionDTO;
import bo.gob.bja.bancarizacion.entitiesDtos.DataDesbancarizadosDTO;
import bo.gob.bja.bancarizacion.services.IBeneficiarioService;
import bo.gob.bja.bancarizacion.services.IDetalleDesbancarizacionService;
import bo.gob.bja.bancarizacion.services.IPersonaService;
import bo.gob.bja.bancarizacion.services.ISeguimientoService;
import bo.gob.bja.bancarizacion.services.IUsuarioService;

@RestController
@RequestMapping("/api")
public class DesbancarizarRestCtrl {
    
    @Autowired
    private IPersonaService personaService;

    @Autowired
    private ISeguimientoService seguimientoService;

    @Autowired
    private IBeneficiarioService beneficiarioService;

    @Autowired
    private IDetalleDesbancarizacionService detalleDesbancarizacionService;

    @Autowired
    private IUsuarioService usuarioService;

    @PostMapping("/desbancarizar")
    public ResponseEntity<?> create(@RequestBody DataDesbancarizacionDTO data) {

        Beneficiario beneficiario = beneficiarioService.findBeneficiaria(data.getNroDocumento());
        LocalDate fechaSistema = LocalDate.now();

        System.out.println("Dataaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa: " + data.getMotivo());
        
        Map<String, Object> response = new HashMap<>();        
        
        try {

            if(data.getFechaSolicitud().compareTo(fechaSistema) > 0) {
                response.put("status", 400);
                response.put("mensaje", "La fecha no puede ser superior a la fecha actual");
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }

            if(beneficiario != null) {
                
                List<Seguimiento> seguimientoList = new ArrayList<Seguimiento>();

                seguimientoList = beneficiario.getSeguimientos();
                Seguimiento seguimientoNew = new Seguimiento();
                
                seguimientoNew.setObservacion("Desbancarizacion de Beneficiario de a cuerdo a Hoja de Ruta : " + data.getHojaDeRuta());
                
                seguimientoList.add(seguimientoNew);

                beneficiario.setSeguimientos(seguimientoList);
                beneficiarioService.save(beneficiario);

                Seguimiento seguimiento = seguimientoService.findByObservacion(seguimientoNew.getObservacion());

                DetalleDesbancarizacion detalleDesbancarizacion = new DetalleDesbancarizacion();

                detalleDesbancarizacion.setDepartamento(data.getDepartamento());
                detalleDesbancarizacion.setFechaSolicitud(data.getFechaSolicitud());
                detalleDesbancarizacion.setSeguimiento(seguimiento);
                detalleDesbancarizacion.setMotivoDesbancarizacion(data.getMotivo());

                detalleDesbancarizacionService.save(detalleDesbancarizacion);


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
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        return seguimientoService.desbancarizados(usuario.getUsuario());
    }
}
