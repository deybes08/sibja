package bo.gob.bja.servicios.controllers;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class PruebaRestCtrl {

    @GetMapping("/mensaje")
    public ResponseEntity<?> m1() {
        Gson g = new Gson();

        Map<String, Object> response = new HashMap<>();

        String msgNet = "{\"fechaEntrega\":\"2023-05-01\",\"horaEntrega\":\"10:00:00\",\"nroDistribucion\":\"1\",\"entregadoBrigada\":\"false\",\"idPaqueteHabilitado\":\"89\",\"idPuntoDistribucionSedem\":\"1\"}";

//        msgNet = msgNet.replace("\n", "");
//        msgNet = msgNet.replace(" ", "");
        String array = g.toJson(msgNet);
        
        response.put("mensaje", "");
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    @GetMapping("/mensajeGSON")
    public ResponseEntity<?> m2() {
       
        Map<String, Object> response = new HashMap<>();

        String msgNet = "{\"fechaEntrega\":\"2023-05-01\",\"horaEntrega\":\"10:00:00\",\"nroDistribucion\":\"1\",\"entregadoBrigada\":\"false\",\"idPaqueteHabilitado\":\"89\",\"idPuntoDistribucionSedem\":\"1\"}";
                 
        JsonObject jobj = new Gson().fromJson(msgNet, JsonObject.class);
                       
        String fechaEntrega = jobj.get("fechaEntrega").toString();
        fechaEntrega = fechaEntrega.replace("\\\"", "");
        
        response.put("mensaje", fechaEntrega);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
