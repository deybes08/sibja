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
import java.sql.Date;

@Component
public class Receiver {

    @Autowired
    private IEntregaPaqueteService entregaPaqueteService;

    @Autowired
    private IPaqueteHabilitadoService paqueteHabilitadoService;

    @Autowired
    private IPuntoDistribucionSedemService puntoDistribucionSedemService;

    public void receiveMessage(byte[] message) throws JSONException, JsonProcessingException, ParseException {
        
        Integer flag = 0;
        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();

        String msgNet = new String(message, StandardCharsets.UTF_8);
        JsonPrimitive jobj = new Gson().fromJson(msgNet, JsonPrimitive.class);
        String json = jobj.getAsString();
        jobj.getAsJsonPrimitive();

        ObjectMapper mapper = new ObjectMapper();
        JsonNode node = mapper.readTree(json);
        
        System.out.println("mensaje recibido: "+node);
        
        //**//        
        //todos los campos fueron enviados ?
        if (node.get("idPuntoDistribucionSedem") == null || node.get("idPuntoDistribucionSedem").equals("")) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");   
            return;
        }
        if (node.get("idPaqueteHabilitado") == null || node.get("idPaqueteHabilitado").equals("")) {
            System.out.println("El campo idPaqueteHabilitado es requerido");  
            return;
        }
        if (node.get("nroDistribucion") == null || node.get("nroDistribucion").equals("")) {
            System.out.println("El campo nroDistribucion es requerido");  
            return;
        }
        if (node.get("entregadoBrigada") == null || node.get("entregadoBrigada").equals("")) {
            System.out.println("El campo entregadoBrigada es requerido");  
            return;
        }       

        //la fecha tiene formato correcto
        try {
            Date.valueOf(node.get("fechaEntrega").asText());
        } catch (Exception e) {
            System.out.println("La fecha es requerida y debe tener el formato yyyy-MM-dd, ej: 1990-01-01");  
            return;
        }
        //la hora tiene formato correcto
        /*try {
            LocalTime.of(entregaPaquete.getHoraEntrega().getHour(), entregaPaquete.getHoraEntrega().getMinute());
        } catch (Exception e) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");  
            response.put("mensaje", "La hora es requerida y debe tener el formato HH:mm, ej: 21:30");
            response.put("codigo", 0);
        }*/
        
        //el nro de paquete ya fue entregado?
        Long idPaqueteHabilitado = node.get("idPaqueteHabilitado").asLong();
        if (verificarPaqueteEntregado(idPaqueteHabilitado)) {            
            System.out.println("El paquete con ID: " + idPaqueteHabilitado + " ya fue entregado.");  
            return;
        }
        //existe el punto distribucion?
        Long idPuntoDistribucionSedem = node.get("idPuntoDistribucionSedem").asLong();
        if (puntoDistribucionSedemService.findById(idPuntoDistribucionSedem) == null) {
            System.out.println("El punto de distribución SEDEM con ID: " + idPuntoDistribucionSedem + " no existe.");            
            return;
        }
        //existe id paquete a entregar?
        if (paqueteHabilitadoService.findById(idPaqueteHabilitado) == null) {
            System.out.println( "El paquete con ID: " + idPaqueteHabilitado + " no existe.");
            return;
        }
        
        //**//
        
        String fechaEntrega = node.get("fechaEntrega").asText();
        String horaEntrega = node.get("horaEntrega").asText();
        Boolean entregadoBrigada = node.get("entregadoBrigada").asBoolean();        
        Long nroDistribucion = node.get("nroDistribucion").asLong();        

        EntregaPaqueteDTO entregaPaqueteDTO = new EntregaPaqueteDTO();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(fechaEntrega, formatter);
        
        entregaPaqueteDTO.setFechaEntrega(localDate);
        entregaPaqueteDTO.setHoraEntrega(LocalTime.parse(horaEntrega));
        entregaPaqueteDTO.setNroDistribucion(nroDistribucion);
        entregaPaqueteDTO.setEntregadoBrigada(entregadoBrigada);
        entregaPaqueteDTO.setIdPaqueteHabilitado(idPaqueteHabilitado);
        entregaPaqueteDTO.setIdPuntoDistribucionSedem(idPuntoDistribucionSedem);
        
        if(flag==0){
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
                
                System.out.println("Recepción Correcta");
            } catch (Exception e) {
                System.out.println("error... "+e);

            }     
        }else{
            System.out.println("error de validación");
        }
           
        
    }
    
    public Boolean verificarPaqueteEntregado(Long id) {
        PaqueteHabilitado paqueteHabilitado = paqueteHabilitadoService.verificarPaqueteEntregado(id);
        if (paqueteHabilitado != null) {
            return true;
        }
        return false;
    }
}
 