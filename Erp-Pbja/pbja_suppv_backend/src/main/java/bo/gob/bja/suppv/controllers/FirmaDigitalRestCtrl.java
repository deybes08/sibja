package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entities.PaqueteHabilitado;
import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadoDTO;
import bo.gob.bja.suppv.services.IPaqueteHabilitadoService;
import bo.gob.bja.suppv.utils.RespuestaFirmaDigital;
import bo.gob.bja.suppv.utils.RespuestaPaqueteDetalle;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Base64;
import javax.net.ssl.SSLContext;
import javax.servlet.http.HttpServletResponse;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.util.ResourceUtils;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class FirmaDigitalRestCtrl {

    @Value("${url.restTemplate}")
    private String urlSuppv;

    private final static String token = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJVc3VhcmlvIjoiZXJpa2EuY29jYTI4MSIsIkVtYWlsIjoiaGFtdWtpMjAxMUBob3RtYWlsLmNvbSIsInVzZXJfbmFtZSI6ImVyaWthLmNvY2EyODEiLCJTZWd1bmRvQXBlbGxpZG8iOiJIVVJUQURPIiwiUHJpbWVyQXBlbGxpZG8iOiJDT0NBIiwiYXV0aG9yaXRpZXMiOlsiUk9MX0FQUC1SUkhIX0ZVTkNJT05BUklPIiwiUk9MX0FQUC1CQU5DQVJJWkFDSU9OX01FRElDT19CT05PIiwiUk9MX0FQUC1QQkpBR0VSRU5DSUFMX01FRElDT19CT05PIiwiUk9MX0FQUC1QQkpBX01FRElDTyJdLCJjbGllbnRfaWQiOiJzc29hZG1pbiIsIk5vbWJyZXMiOiJFUklLQSBORUlWQSIsImlkcCI6MjgxLCJmb3RvIjpudWxsLCJzY29wZSI6WyJyZWFkIiwid3JpdGUiXSwiaWR1IjozNDEsImV4cCI6MTcwMzUzODcxOCwianRpIjoiZTllZDg3NjYtMjc3YS00ODg4LTk1NjUtYzU1NGMyZDVlNmIzIn0.HEV5vbFkgKIass8EoK8m-lzmXSLMIKRfIu2_RNHmPtNOlnQ8mJR6q4nMqt27noTlQUHm4sGTBQSU0xBc55WPch0DkAOIRAG00L-CZ621tIDmx-HlNl0BGlveHmxgDPfjt8eeA6Ca0D_A1_y7d_6onrdRR5_oyg-5vI4Gmj_vVAj7P5KS4-XoSadGDpzwb8bJB0ROr7cgIwFjanHufzEuWCoGjImoSkKfgHpTs51VvkhLqzA20BbP7ker8pFxCAKqzXxnkNjaI_V5oPp8f05kJzZWTBliRkidP3zOMqOyz4nOTAAdbDZIoIQn-trJ6OVKkh0Y6-_LnTB-eY-l58HClw";

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("${ruta.pdf_firmados}")
    private String rutaFirmas;

    @Autowired
    private IPaqueteHabilitadoService paquetehabilitadoService;

    @PostMapping("/firmaDigital")
    public ResponseEntity<?> firmaDigital(@RequestBody PaqueteHabilitadoDTO paqueteHabilitadoDTO) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IOException {
      
        Map<String, Object> response = new HashMap<>();
        PaqueteHabilitado paqueteHabilitado = null;

        //guarda detalle paquete
        RestTemplate restTemplatePaquete = restTemplateNoSSL();
        String urlGuardarPaquete = urlSuppv + "/paqueteHabilitado/detalleSubsidio";

        HttpHeaders headersPaquete = new HttpHeaders();
        headersPaquete.setBearerAuth(token);
        headersPaquete.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> bodyParamMapPaqueteHabilitado = new HashMap<>();

        bodyParamMapPaqueteHabilitado.put("numeroPaquete", paqueteHabilitadoDTO.getNumeroPaquete().toString());
        bodyParamMapPaqueteHabilitado.put("idCentroSalud", paqueteHabilitadoDTO.getIdCentroSalud().toString());
        bodyParamMapPaqueteHabilitado.put("fechaVigente", paqueteHabilitadoDTO.getFechaVigente().toString());
        bodyParamMapPaqueteHabilitado.put("idPersona", paqueteHabilitadoDTO.getIdPersona().toString());
        bodyParamMapPaqueteHabilitado.put("idSubsidio", paqueteHabilitadoDTO.getIdSubsidio().toString());
        bodyParamMapPaqueteHabilitado.put("idParametrica", paqueteHabilitadoDTO.getIdParametrica().toString());
        bodyParamMapPaqueteHabilitado.put("fechaControl", paqueteHabilitadoDTO.getFechaControl().toString());
        bodyParamMapPaqueteHabilitado.put("idCentroSaludExterno", paqueteHabilitadoDTO.getIdCentroSaludExterno().toString());
        bodyParamMapPaqueteHabilitado.put("firmado", Boolean.TRUE.toString());             
        
        HttpEntity<Object> payload = new HttpEntity<>(bodyParamMapPaqueteHabilitado, headersPaquete);
      
        RespuestaPaqueteDetalle respuestaPaquetehabilitado = (restTemplatePaquete.exchange(urlGuardarPaquete, HttpMethod.POST, payload, RespuestaPaqueteDetalle.class)).getBody();
                
        if (null == respuestaPaquetehabilitado) {
            response.put("mensaje", "El registro no es permitido, YYY");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } else {
            switch (respuestaPaquetehabilitado.getCodigo()) {
                case 1:
                    //System.out.println("respuesta X " + respuestaPaquetehabilitado);
                    paqueteHabilitado = paquetehabilitadoService.findByid(respuestaPaquetehabilitado.getPaqueteHabilitado().getIdPaqueteHabilitado());

                    HttpHeaders headers = new HttpHeaders();
                    headers.setBearerAuth(token);
                    headers.setAccept(Arrays.asList(MediaType.APPLICATION_PDF, MediaType.APPLICATION_OCTET_STREAM));
                    HttpEntity entity = new HttpEntity<>(headers);

                    Integer id = paqueteHabilitado.getIdPaqueteHabilitado().intValue();
                    Integer idSubsidio = paqueteHabilitado.getControlSubsidio().getSubsidio().getIdSubsidio().intValue();

                    String request = urlSuppv + "ticketSubsidio/" + id + "/" + idSubsidio;

                    String urlFirmar = "https://localhost:9000/api/token/firmar_pdf";

                    RestTemplate restTemplate = restTemplateNoSSL();
                    try {
                        ResponseEntity result = restTemplate.exchange(request, HttpMethod.GET, entity, byte[].class);
                        byte[] content = (byte[]) result.getBody();

                        String base64 = Base64.getEncoder().encodeToString(content);
                        
                        /////// peticion de firma
                        RestTemplate restTemplateFirmar = restTemplateNoSSL();
                        HttpHeaders headersFirma = new HttpHeaders();
                        headersFirma.setContentType(MediaType.APPLICATION_JSON);

                        Map<String, String> bodyParamMap = new HashMap<>();

                        bodyParamMap.put("pin", paqueteHabilitadoDTO.getPin());
                        bodyParamMap.put("alias", "ADSIB");
                        bodyParamMap.put("pdf", base64);
                        System.out.println("params" +bodyParamMap);
                        HttpEntity<Object> requestEntity = new HttpEntity<>(bodyParamMap, headersFirma);
                        RespuestaFirmaDigital res = (restTemplateFirmar.exchange(urlFirmar, HttpMethod.POST, requestEntity, RespuestaFirmaDigital.class)).getBody();
                       
                        //////
                        byte[] decodedBytes = Base64.getDecoder().decode(res.getDatos().getPdf_firmado());
                        Files.write(Paths.get(rutaFirmas + id + ".pdf"), decodedBytes, StandardOpenOption.CREATE);

                        response.put("codigo", 1);
                        response.put("mensaje", "Se firmó correctamente");
                        response.put("pdfFirmado", res.getDatos().getPdf_firmado());
                        return new ResponseEntity<>(response, HttpStatus.OK);

                    } catch (KeyManagementException | KeyStoreException | NoSuchAlgorithmException | RestClientException e) {
                        response.put("codigo", 0);
                        response.put("mensaje", e.toString());
                        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
                    }
                case 0:
                    response.put("mensaje", "Error al realizar la consulta en la base de datos");
                    return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
                default:                    
                    response.put("mensaje", "El registro no es permitido");
                    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
            }
        }

    }

    @GetMapping("/firmaDigital/verificarServicio")
    public ResponseEntity<?> verificarServicio() throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {

        RestTemplate restTemplate = restTemplateNoSSL();

        ////////////////////
        Map<String, Object> response = new HashMap<>();
        try {
            String url = "https://localhost:9000/api/status";
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity entity = new HttpEntity<>(headers);
            ResponseEntity result = restTemplate.exchange(url, HttpMethod.GET, entity, Object.class);

            Object objects = result.getBody();

            response.put("codigo", 1);
            response.put("resultado", objects);
        } catch (RestClientException e) {
            response.put("codigo", 0);
            response.put("resultado", "Servicio no disponible");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/firmaDigital/obtenerPDF/{id}")
    public ResponseEntity<?> obtenerPDF(HttpServletResponse res, @PathVariable Long id) throws FileNotFoundException, IOException {
        Map<String, Object> response = new HashMap<>();
        try {
            Path pdfFirmado = Paths.get(rutaFirmas).resolve(id+".pdf").toAbsolutePath();
            File file = ResourceUtils.getFile(pdfFirmado.toString());
            byte[] fileContent = Files.readAllBytes(file.toPath());
            String b64 = Base64.getEncoder().encodeToString(fileContent);

            response.put("codigo", 1);
            response.put("mensaje", "PDF generado");
            response.put("pdf_firmado", b64);
        } catch (Exception e) {
            response.put("codigo", 0);
            response.put("mensaje", "Error generando PDF");
        }    
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    public RestTemplate restTemplateNoSSL() throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain, String authType) -> true;

        SSLContext sslContext = org.apache.http.ssl.SSLContexts.custom()
                .loadTrustMaterial(null, acceptingTrustStrategy)
                .build();

        SSLConnectionSocketFactory csf = new SSLConnectionSocketFactory(sslContext);

        CloseableHttpClient httpClient = HttpClients.custom()
                .setSSLSocketFactory(csf)
                .build();

        HttpComponentsClientHttpRequestFactory requestFactory = new HttpComponentsClientHttpRequestFactory();
        requestFactory.setHttpClient(httpClient);
        RestTemplate restTemplate = new RestTemplate(requestFactory);
        return restTemplate;
    }

}
