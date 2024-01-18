package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.Calculo;
import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.DetalleCalculo;
import bo.gob.bja.suppv.entities.Usuario;
import bo.gob.bja.suppv.entitiesDtos.ResponseDTO;
import bo.gob.bja.suppv.services.ICalculoService;
import bo.gob.bja.suppv.services.IDetalleCalculoService;
import bo.gob.bja.suppv.services.IUsuarioService;
import static java.time.temporal.ChronoUnit.DAYS;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class CalculoRestCtrl {

    @Value("${url.restTemplate}")
    private String urlSuppv;

    Authentication auth = SecurityContextHolder.getContext().getAuthentication();

    private final static RestTemplate restTemplate = new RestTemplate();
    private final static String token = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJVc3VhcmlvIjoia2FyZW4uc2FsdmF0aWVycmE2MDkiLCJFbWFpbCI6ImthcmVuc2FsdmF0aWVycmFrZWxsZXJAaG90bWFpbC5jb20iLCJ1c2VyX25hbWUiOiJrYXJlbi5zYWx2YXRpZXJyYTYwOSIsIlNlZ3VuZG9BcGVsbGlkbyI6IktFTExFUiIsIlByaW1lckFwZWxsaWRvIjoiU0FMVkFUSUVSUkEiLCJhdXRob3JpdGllcyI6WyJST0xfQVBQLVJSSEhfRlVOQ0lPTkFSSU8iLCJST0xfQVBQLUJBTkNBUklaQUNJT05fTUVESUNPX0JPTk8iLCJST0xfQVBQLVBCSkFHRVJFTkNJQUxfTUVESUNPX0JPTk8iLCJST0xfQVBQLVBCSkFfTUVESUNPIl0sImNsaWVudF9pZCI6InNzb2FkbWluIiwiTm9tYnJlcyI6IktBUkVOIEZBVElNQSIsImlkcCI6NjA5LCJmb3RvIjpudWxsLCJzY29wZSI6WyJyZWFkIiwid3JpdGUiXSwiaWR1Ijo0ODcsImV4cCI6MTcxMTk0Mzk1MywianRpIjoiMmRkM2JhMjUtNGU5Yi00YWE3LTg0YTYtNjZkZTdhOGUyY2ZmIn0.IozfBcak2aJOK-5IyiCK4LedvFy56zTtJb0igUnch_BcsQBon2GxYZDw7z36enzOXBL1ok9H1nBHQ8OsZdWO6XI_MlV1D6aZwdafus2hFPaCYc7yyLLNUtV25v5Ud2B5PePcZSborZN58kEo1lpFu61-ulfWVCbRlm7WGIuyZfLCc14oERgDw20ic5UsEnN3Qr33clCkNGWMq53Y61nhAqU9dsBDuga3SDkXr9IfsQ8AvlBsBYJSvjaCr71J3GqG_4hbhedsAqh241jnE7XalD2-afCjQG6KqEyuRTzpDPig4aeJX3K2RzdPQUUIOj4ZYl5mpPG6aOrvpA2i-nCGzQ";

    @Autowired
    private ICalculoService calculoService;

    @Autowired
    private IUsuarioService usuarioService;

    @Autowired
    private IDetalleCalculoService detalleCalculoService;

    @GetMapping("calculo/page/{page}/{fum}")
    public Page<Calculo> index(@PathVariable Integer page, @PathVariable String fum) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Usuario usuario = usuarioService.findByUsuario(auth.getName());

        if (fum.isEmpty()) {
            fum = "";
        }
        return calculoService.findCalculos(fum, PageRequest.of(page, 10), usuario.getUsuario());
    }

    @GetMapping("/calculo/detalleCalculo/{id}")
    public List<DetalleCalculo> findDetalleByIdCalculo(@PathVariable Long id) {
        return detalleCalculoService.findDetalleByIdCalculo(id);
    }

    @PostMapping("/calculo")
    public ResponseEntity<?> creates(@RequestBody Calculo calculo) {

        Map<String, Object> response = new HashMap<>();

        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.setBearerAuth(token);
        HttpEntity<String> entity = new HttpEntity<>("body", headers);

        String request = urlSuppv + "cronogramaGestacional/" + calculo.getPrimerControl() + "/" + calculo.getFum();

        System.out.println("token" + auth);

        try {
            ResponseEntity<ResponseDTO> respuestaServicioRest = restTemplate.exchange(request, HttpMethod.GET, entity, ResponseDTO.class);

            //validacion de respuesta
            if (respuestaServicioRest.getBody().getCodigo() == 0) {
                response.put("codigo", 1);
                response.put("mensaje", respuestaServicioRest.getBody().getMensaje());
                return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            } else {
                //lógica para registrar resultados por médico            
                Calculo calculoRegistrado = RegistrarCalculo(respuestaServicioRest, calculo);
                //
                //lógica para armar el response tipo detalleCalculo
                List<DetalleCalculo> detalleCalculo = detalleCalculoService.findDetalleByIdCalculo(calculoRegistrado.getIdCalculo());
                //
                response.put("codigo", 1);
                response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
                response.put("calculo", calculoRegistrado);
                response.put("detalleCalculo", detalleCalculo);
                return new ResponseEntity<>(response, HttpStatus.CREATED);
            }
            //       
        } catch (Exception e) {
            response.put("codigo", 0);
            response.put("mensaje", e.toString());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

    }

    private Calculo RegistrarCalculo(ResponseEntity<ResponseDTO> respuesta, Calculo calculo) {

        Calculo calculoNew = new Calculo();

        try {

            Long diff = DAYS.between(calculo.getFum(), calculo.getPrimerControl());

            Integer semanas = diff.intValue() / 7;
            Integer dias = diff.intValue() % 7;

            if(dias > 0) { semanas++; }

            calculo.setSemanaActual(semanas);
            calculoNew = calculoService.save(calculo);

            Integer total = respuesta.getBody().getCronogramaGestacional().size();

            Integer paqueteValido = 0;
            Integer totalPaquetes = 0;

            for (int i = 0; i < total; i++) {

                DetalleCalculo detalleCalculoNew = new DetalleCalculo();

                CronogramaGestacional cronograma = respuesta.getBody().getCronogramaGestacional().get(i);

                detalleCalculoNew.setPrimerPaquete(Boolean.FALSE);
                if (cronograma.getFechaControl() != null) {
                    paqueteValido = 1;
                    detalleCalculoNew.setPrimerPaquete(Boolean.TRUE);
                    calculoNew.setPrimerPaquete(i + 1);
                }
                if (paqueteValido > 0) {
                    totalPaquetes++;
                }
                detalleCalculoNew.setDesde(cronograma.getDesde());
                detalleCalculoNew.setHasta(cronograma.getHasta());
                detalleCalculoNew.setCalculo(calculoNew);
                detalleCalculoNew.setCantidad(paqueteValido);

                detalleCalculoService.save(detalleCalculoNew);
            }

            calculoNew.setCantidadPaquetes(totalPaquetes);
            calculoService.save(calculoNew);

        } catch (Exception e) {
            System.out.println("error " + e);
        }

        return calculoNew;
    }

}
