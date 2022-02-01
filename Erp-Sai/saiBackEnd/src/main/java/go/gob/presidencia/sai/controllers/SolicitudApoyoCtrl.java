package go.gob.presidencia.sai.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import go.gob.presidencia.sai.entities.SolicitudApoyo;
import go.gob.presidencia.sai.services.ISolicitudApoyoService;

@Controller
public class SolicitudApoyoCtrl {
    
    @Autowired
    private ISolicitudApoyoService solicitudApoyoService;

    @MessageMapping("/mensaje")
    @SendTo("/server/mensaje")
    public SolicitudApoyo recibirSolicitudApoyo(SolicitudApoyo solicitudApoyo){

        SolicitudApoyo solicitudApoyoActual = null;
        solicitudApoyoActual = solicitudApoyoService.save(solicitudApoyo);
        return solicitudApoyoActual;
    }
}
