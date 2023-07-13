package bo.gob.bja.servicios.controllers;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import bo.gob.bja.servicios.entities.PaqueteHabilitado;
import bo.gob.bja.servicios.entities.PuntoDistribucionSedem;
import bo.gob.bja.servicios.entitiesDtos.EntregaPaqueteDTO;
import bo.gob.bja.servicios.services.IEntregaPaqueteService;
import bo.gob.bja.servicios.services.IPaqueteHabilitadoService;
import bo.gob.bja.servicios.services.IPuntoDistribucionSedemService;
import com.fasterxml.jackson.annotation.Nulls;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import org.springframework.boot.configurationprocessor.json.JSONException;
import org.springframework.stereotype.Component;
import com.google.gson.JsonObject;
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

        EntregaPaquete entregaPaqueteNew;
        EntregaPaquete entregaPaqueteCast = new EntregaPaquete();

        String msgNet = new String(message, StandardCharsets.UTF_8);
        JsonObject node = new Gson().fromJson(msgNet, JsonObject.class);

        System.out.println("mensaje recibido: " + node);

        //**//        
        //todos los campos fueron enviados ?
        if (node.get("IdPuntoDistribucionSedem") == null || node.get("IdPuntoDistribucionSedem").equals("")) {
            System.out.println("El campo idPuntoDistribucionSedem es requerido");
            return;
        }
        if (node.get("IdPaqueteHabilitado") == null || node.get("IdPaqueteHabilitado").equals("")) {
            System.out.println("El campo IdPaqueteHabilitado es requerido");
            return;
        }
        if (node.get("NroDistribucion") == null || node.get("NroDistribucion").equals("")) {
            System.out.println("El campo NroDistribucion es requerido");
            return;
        }
        if (node.get("EntregadoBrigada") == null || node.get("EntregadoBrigada").equals("")) {
            System.out.println("El campo EntregadoBrigada es requerido");
            return;
        }

        //la fecha tiene formato correcto
        try {
            Date.valueOf(node.get("FechaEntrega").getAsString());
        } catch (Exception e) {
            System.out.println("La FechaEntrega es requerida y debe tener el formato yyyy-MM-dd, ej: 1990-01-01");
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
        Long idPaqueteHabilitado = node.get("IdPaqueteHabilitado").getAsLong();
        if (verificarPaqueteEntregado(idPaqueteHabilitado)) {
            System.out.println("El paquete con ID: " + idPaqueteHabilitado + " ya fue entregado.");
            return;
        }
        //existe el punto distribucion?
        Long idPuntoDistribucionSedem = node.get("IdPuntoDistribucionSedem").getAsLong();
        if (puntoDistribucionSedemService.findById(idPuntoDistribucionSedem) == null) {
            System.out.println("El punto de distribución SEDEM con ID: " + idPuntoDistribucionSedem + " no existe.");
            return;
        }
        //existe id paquete a entregar?
        if (paqueteHabilitadoService.findById(idPaqueteHabilitado) == null) {
            System.out.println("El paquete con ID: " + idPaqueteHabilitado + " no existe.");
            return;
        }

        //**//
        String fechaEntrega = node.get("FechaEntrega").getAsString();
        String horaEntrega = node.get("HoraEntrega").getAsString();
        Boolean entregadoBrigada = node.get("EntregadoBrigada").getAsBoolean();
        Long nroDistribucion = node.get("NroDistribucion").getAsLong();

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
            entregaPaqueteCast.setHostCreacion("queue1-spring");
            entregaPaqueteCast.setUsuarioCreacion("bja.service|SendSEDEM");
            
            entregaPaqueteNew = entregaPaqueteService.save(entregaPaqueteCast);

            paqueteHabilitado.setEstado("ENTREGADO");
            paqueteHabilitado.setUsuarioModificacion("bja.service|SendSEDEM");
            paqueteHabilitado.setHostModificacion("queue1-spring");
            paqueteHabilitadoService.save(paqueteHabilitado);

            System.out.println("Recepción Correcta");
        } catch (Exception e) {
            System.out.println("error... " + e);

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
