package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Calculo;
import bo.gob.bja.suppv.entitiesDtos.ResponseDTO;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class CalculoRestCtrl {
    
    private final static RestTemplate restTemplate = new RestTemplate();
    private final static String urlSuppv = "http://localhost:8789/app-suppv/api/cronogramaGestacional/";
    private final static String token = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJVc3VhcmlvIjoiZGV5YmVzLmNvbmRvcmk0IiwiRW1haWwiOiJkZXliZXMwOEBnbWFpbC5jb20iLCJ1c2VyX25hbWUiOiJkZXliZXMuY29uZG9yaTQiLCJTZWd1bmRvQXBlbGxpZG8iOiJDT05ET1JJIiwiUHJpbWVyQXBlbGxpZG8iOiJDT05ET1JJIiwiYXV0aG9yaXRpZXMiOlsiUk9MX0FQUFJSSEhfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9FU1RBRElTVElDTyIsIlJPTF9SRUdJU1RSQVJTSVNURU1BX0FETUlOIiwiUk9MX0FQUFBCSkFHRVJFTkNJQUxfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9BRE1JTiIsIlJPTF9BUFAtUEJKQV9BRE1JTiIsIlJPTF9NQl9ST0xfQlVaT04iLCJST0xfQVBQRU9fQURNSU4iLCJST0xfQVBQUkVMT0pfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9JTkZPUk1BVElDTyJdLCJjbGllbnRfaWQiOiJzc29hZG1pbiIsIk5vbWJyZXMiOiJERVlCRVMgUklDSEFSRCIsImlkcCI6NCwiZm90byI6IjQ3Y2FmMDFjLTg2MmItNGFkMC1iNDFjLTU0MWU5NWIwY2U0YSIsInNjb3BlIjpbInJlYWQiLCJ3cml0ZSJdLCJpZHUiOjMsImV4cCI6MTY5NDI2ODAwMCwianRpIjoiODEyM2ZkZGYtMjJlZC00ODE3LTliZjMtYzM3MjMwZjczZWIyIn0.iEaTO2SMLkhsQZ33aK39nh5ONUyBrNmNffVKYZLWuVWdzV55Amja5ms2ua2DqCbTh0QTxSIGz09hQtc-QJ6GzRt7DT8EEHazQPi_t8P54rJGuKseTEohU_SmRep4K6-ASw0Zq31x51r9AvqBHQnXwa319ORqLV4nBs__Gx_-Ic-_Wtg19VL9PvICOTkJ5itcjeiEGG1GrNTGVGfNh44xzi6yHCtzqRgMD1VQPUZOKd-oapbo9NUmn4HyG9oAt25DQYkw_5CjfUHRUUPGdYFwOtKlCinWXHMq_kmta3Q3O5jChfxFMKX1gTZvsHMEkgtTFrpFEDz39EpJNSR40HlCAA";
    
    @PostMapping("/calculo")
    public ResponseEntity<?> creates(@RequestBody Calculo calculo) {

        Map<String, Object> response = new HashMap<>();
            
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);
        HttpEntity<String> entity = new HttpEntity<>("body", headers);
        
        String request = urlSuppv+calculo.getPrimerControl()+"/"+calculo.getFum();
        
        try {
            ResponseEntity<ResponseDTO> respuestaServicioRest =  restTemplate.exchange(request, HttpMethod.GET, entity, ResponseDTO.class);
            response.put("codigo", 1);
            response.put("mensaje", "Se ha creado correctamente en la Base de Datos");                            
            response.put("cronogramaGestacional", respuestaServicioRest.getBody().getCronogramaGestacional());
            
        } catch (Exception e) {
            response.put("codigo", 0);
            response.put("mensaje", e.toString());
        }        
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }    

 
}
