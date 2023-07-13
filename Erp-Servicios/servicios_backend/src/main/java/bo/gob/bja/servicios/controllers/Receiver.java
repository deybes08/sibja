package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.gson.Gson;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.configurationprocessor.json.JSONException;
import org.springframework.stereotype.Component;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.format.DateTimeFormatter;

@Component
public class Receiver {

    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;

    public void receiveMessage(byte[] message) throws JSONException, JsonProcessingException, ParseException {
        
        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();

        String msgNet = new String(message, StandardCharsets.UTF_8);
        JsonPrimitive jobj = new Gson().fromJson(msgNet, JsonPrimitive.class);
        String json = jobj.getAsString();
        jobj.getAsJsonPrimitive();

        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(json);
        
        //**//
        
        //todos los campos fueron enviados ?
        if (node.get("idPuntoDistribucionSedem") == null || node.get("idPuntoDistribucionSedem").equals("")) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");            
        }
        if (entregaPaquete.getIdPaqueteHabilitado() == null || entregaPaquete.getIdPaqueteHabilitado().equals("")) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El campo idPaqueteHabilitado es requerido");
            response.put("codigo", 0);
        }
        if (entregaPaquete.getNroDistribucion() == null || entregaPaquete.getNroDistribucion().equals("")) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El campo nroDistribucion es requerido");
            response.put("codigo", 0);
        }
        if (entregaPaquete.getEntregadoBrigada() == null || entregaPaquete.getEntregadoBrigada().equals("")) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El campo entregadoBrigada es requerido");
            response.put("codigo", 0);
        }
        //valida tipo de campo
        if (!(entregaPaquete.getEntregadoBrigada() instanceof Boolean)) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El campo entregadoBrigada debe ser de tipo Boolean");
            response.put("codigo", 0);
        }
        if (!(entregaPaquete.getNroDistribucion() instanceof Long)) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El campo nroDistribucion debe ser de tipo Integer");
            response.put("codigo", 0);
        }

        //la fecha tiene formato correcto
        try {
            Date.valueOf(entregaPaquete.getFechaEntrega());
        } catch (Exception e) {
            response.put("mensaje", "La fecha es requerida y debe tener el formato yyyy-MM-dd, ej: 1990-01-01");
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("codigo", 0);
        }
        //la hora tiene formato correcto
        try {
            LocalTime.of(entregaPaquete.getHoraEntrega().getHour(), entregaPaquete.getHoraEntrega().getMinute());
        } catch (Exception e) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "La hora es requerida y debe tener el formato HH:mm, ej: 21:30");
            response.put("codigo", 0);
        }
        //el nro de paquete ya fue entregado?
        if (verificarPaqueteEntregado(entregaPaquete.getIdPaqueteHabilitado())) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " ya fue entregado.");
            response.put("codigo", 0);
        }
        //existe el punto distribucion?
        if (puntoDistribucionSedemService.findById(entregaPaquete.getIdPuntoDistribucionSedem()) == null) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El punto de distribución SEDEM con ID: " + entregaPaquete.getIdPuntoDistribucionSedem() + " no existe.");
            response.put("codigo", 0);
        }
        //existe id paquete a entregar?
        if (paqueteHabilitadoService.findById(entregaPaquete.getIdPaqueteHabilitado()) == null) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "El paquete con ID: " + entregaPaquete.getIdPaqueteHabilitado() + " no existe.");
            response.put("codigo", 0);
        }
        
        //**//
        
        String fechaEntrega = node.get("fechaEntrega").asText();
        String horaEntrega = node.get("horaEntrega").asText();
        Boolean entregadoBrigada = node.get("entregadoBrigada").asBoolean();
        Long idPaqueteHabilitado = node.get("idPaqueteHabilitado").asLong();
        Long nroDistribucion = node.get("nroDistribucion").asLong();
        Long idPuntoDistribucionSedem = node.get("idPuntoDistribucionSedem").asLong();

        EntregaPaqueteDTO entregaPaqueteDTO = new EntregaPaqueteDTO();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(fechaEntrega, formatter);
        
        entregaPaqueteDTO.setFechaEntrega(localDate);
        entregaPaqueteDTO.setHoraEntrega(LocalTime.parse(horaEntrega));
        entregaPaqueteDTO.setNroDistribucion(nroDistribucion);
        entregaPaqueteDTO.setEntregadoBrigada(entregadoBrigada);
        entregaPaqueteDTO.setIdPaqueteHabilitado(idPaqueteHabilitado);
        entregaPaqueteDTO.setIdPuntoDistribucionSedem(idPuntoDistribucionSedem);
        
        try {
            PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.findById(entregaPaqueteDTO.getIdPaqueteHabilitado());
            PuntoDistribucionSedem puntoDistribucionSedem = puntoDistribucionSedemService.findById(entregaPaqueteDTO.getIdPuntoDistribucionSedem());
 
            entregaPaqueteCast.setFechaEntrega(entregaPaqueteDTO.getFechaEntrega());
            entregaPaqueteCast.setHoraEntrega(entregaPaqueteDTO.getHoraEntrega());
            entregaPaqueteCast.setNroDistribucion(entregaPaqueteDTO.getNroDistribucion());
            entregaPaqueteCast.setEntregadoBrigada(entregaPaqueteDTO.getEntregadoBrigada());
            entregaPaqueteCast.setPaqueteHabilitado(paqueteHabilitado);
            entregaPaqueteCast.setPuntoDistribucionSedem(puntoDistribucionSedem);

            entregaPaqueteNew = entregaPaqueteService.save(entregaPaqueteCast);

            paqueteHabilitado.setEstado("ENTREGADO");
            paqueteHabilitadoService.save(paqueteHabilitado);
        } catch (Exception e) {
            System.out.println("error... "+e);
        }
        

        System.out.println("mensaje: "+ "Registro Correcto");
    }
}
 