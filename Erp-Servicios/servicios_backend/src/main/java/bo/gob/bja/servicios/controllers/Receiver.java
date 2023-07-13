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
 