package bo.gob.bja.suppv.controllers;

import bo.gob.bja.suppv.entitiesDtos.PaqueteHabilitadoDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.nio.file.Files;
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
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class FirmaDigitalRestCtrl {

    @Value("${url.restTemplate}")
    private String urlSuppv;

    private final static String token = "eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJVc3VhcmlvIjoiZGV5YmVzLmNvbmRvcmk0IiwiRW1haWwiOiJkZXliZXMwOEBnbWFpbC5jb20iLCJ1c2VyX25hbWUiOiJkZXliZXMuY29uZG9yaTQiLCJTZWd1bmRvQXBlbGxpZG8iOiJDT05ET1JJIiwiUHJpbWVyQXBlbGxpZG8iOiJDT05ET1JJIiwiYXV0aG9yaXRpZXMiOlsiUk9MX0FQUFJSSEhfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9FU1RBRElTVElDTyIsIlJPTF9SRUdJU1RSQVJTSVNURU1BX0FETUlOIiwiUk9MX0FQUFBCSkFHRVJFTkNJQUxfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9BRE1JTiIsIlJPTF9BUFAtUEJKQV9BRE1JTiIsIlJPTF9NQl9ST0xfQlVaT04iLCJST0xfQVBQRU9fQURNSU4iLCJST0xfQVBQUkVMT0pfQURNSU4iLCJST0xfQkFOQ0FSSVpBQ0lPTl9JTkZPUk1BVElDTyJdLCJjbGllbnRfaWQiOiJzc29hZG1pbiIsIk5vbWJyZXMiOiJERVlCRVMgUklDSEFSRCIsImlkcCI6NCwiZm90byI6IjQ3Y2FmMDFjLTg2MmItNGFkMC1iNDFjLTU0MWU5NWIwY2U0YSIsInNjb3BlIjpbInJlYWQiLCJ3cml0ZSJdLCJpZHUiOjMsImV4cCI6MTY5OTcxMzgxOSwianRpIjoiNDU4NjllY2MtY2RiNS00YmUzLTlkNWItZDUwMGU3YTFkMTBlIn0.a3-nBr8adA2MucqQq_uLWqR2h_Xs_h7Z8vxU_HqY9xNza0ZuyD-NGaRKDM6hAyYjkldYlABiXG15ev2LfQ01MXDTlX44CLG0e6dyabvST0vy5GHREl2jKU8H-iU3qUCDj_SxKk_GPPouU-iPT6K9ZN1WpVWFaVt1mxoFP9EuzaVv3XPQju9uQY53e8ZHsllq8sFl69AcP-3oVFWLT8KspHLB4avDbQ56aXhJU7CtVvi43LvtDUPPG6j81hNJ_hsdC0uz2e0LyhyyZ3JopyA7yTpI96tmH9OIjWxRHpaBk_27dUIvYpeSPEnZV2vQ-zTCTLhY98WG41NvNnGIMQQkYQ";

    private final ObjectMapper objectMapper = new ObjectMapper();

    @PostMapping("/firmaDigital")
    public ResponseEntity<?> firmaDigital(@RequestBody PaqueteHabilitadoDTO paqueteHabilitadoDTO) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException, IOException {

        Map<String, Object> response = new HashMap<>();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_PDF, MediaType.APPLICATION_OCTET_STREAM));
        HttpEntity entity = new HttpEntity<>(headers);

        Integer id = 1119572;
        Integer idSubsidio = 369244;

        String request = urlSuppv + "ticketSubsidio/" + id + "/" + idSubsidio;

        String urlFirmar = "https://127.0.0.1:9000/api/token/firmar_pdf";

        RestTemplate restTemplate = restTemplateNoSSL();
        try {
            ResponseEntity result = restTemplate.exchange(request, HttpMethod.GET, entity, byte[].class);
            byte[] content = (byte[]) result.getBody();

            Files.write(Paths.get("/home/ariel/123.pdf"), content, StandardOpenOption.CREATE);

            String base64 = Base64.getEncoder().encodeToString(content);

            ///////
            RestTemplate restTemplateFirmar = restTemplateNoSSL();
            HttpHeaders headersFirma = new HttpHeaders();
            headersFirma.setContentType(MediaType.APPLICATION_JSON);

            Map<String, String> bodyParamMap = new HashMap<>();

            bodyParamMap.put("pin", "Zaq12wsx.");
            bodyParamMap.put("alias", "ADSIB");
            bodyParamMap.put("pdf", base64);

            HttpEntity<Object> requestEntity = new HttpEntity<>(bodyParamMap, headersFirma);

            Object res = (restTemplateFirmar.exchange(urlFirmar, HttpMethod.POST, requestEntity, Object.class)).getBody();

            //////
            response.put("codigo", 1);
            response.put("mensaje", res);

            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (KeyManagementException | KeyStoreException | NoSuchAlgorithmException | RestClientException e) {
            response.put("codigo", 0);
            response.put("mensaje", e.toString());
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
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
