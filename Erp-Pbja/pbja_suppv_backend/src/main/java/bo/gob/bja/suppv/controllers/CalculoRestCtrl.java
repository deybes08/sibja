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

    private final static RestTemplate restTemplate = new RestTemplate();
    private final static String token = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJVc3VhcmlvIjoiZGV5YmVzLmNvbmRvcmk0IiwiRW1haWwiOiJkZXliZXMwOEBnbWFpbC5jb20iLCJ1c2VyX25hbWUiOiJkZXliZXMuY29uZG9yaTQiLCJTZWd1bmRvQXBlbGxpZG8iOiJDT05ET1JJIiwiUHJpbWVyQXBlbGxpZG8iOiJDT05ET1JJIiwiYXV0aG9yaXRpZXMiOlsiUk9MX0FQUFJSSEhfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9FU1RBRElTVElDTyIsIlJPTF9SRUdJU1RSQVJTSVNURU1BX0FETUlOIiwiUk9MX0FQUFBCSkFHRVJFTkNJQUxfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9BRE1JTiIsIlJPTF9BUFAtUEJKQV9BRE1JTiIsIlJPTF9NQl9ST0xfQlVaT04iLCJST0xfQVBQRU9fQURNSU4iLCJST0xfQVBQUkVMT0pfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9JTkZPUk1BVElDTyJdLCJjbGllbnRfaWQiOiJzc29hZG1pbiIsIk5vbWJyZXMiOiJERVlCRVMgUklDSEFSRCIsImlkcCI6NCwiZm90byI6IjQ3Y2FmMDFjLTg2MmItNGFkMC1iNDFjLTU0MWU5NWIwY2U0YSIsInNjb3BlIjpbInJlYWQiLCJ3cml0ZSJdLCJpZHUiOjMsImV4cCI6MTY5OTcxMzgxOSwianRpIjoiYjE1YTY3OWQtMmE4NC00ZDVhLTgwZDYtMjNkMzM4Njk2ODRlIn0.bg-Y2ettyapUQfglw1qF6gXO771dKWF5nzG2pJPg3owq3tm5e9VusAHLoOn7Y0us4JPxJj8SWU9uwOCGJuGJxqdIhLdDLcbzoDqNi4cvvRjs0ERJzC1U5VXUedPM6a31aTvM_Z6gGGoe5TFLVk19C50GpcMkprCWlvTJojdYgF4Iw1IRNboQRNOMJIC6jcq3uu_WTMdqKGlsHbMZrlga30ggLgvFHp7AOBhrWbTg-NTOoYA9WqMSfFK8Ddu3iJ0GUiOZaVtUgJt-LOGaslhcM_x7FzBSrASScgwDkYynAwxAAiWQ6wWBkIo2XGw9QZi0ST8flXuq7RzTaE9vgYdBXQ";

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
