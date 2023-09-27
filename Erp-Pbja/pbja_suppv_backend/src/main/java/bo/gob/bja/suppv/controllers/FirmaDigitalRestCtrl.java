package bo.gob.bja.suppv.controllers;

import com.fasterxml.jackson.databind.JsonNode;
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
import static junit.framework.Assert.assertNotNull;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.conn.ssl.TrustStrategy;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.springframework.boot.configurationprocessor.json.JSONException;
import org.springframework.boot.configurationprocessor.json.JSONObject;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.bind.annotation.PostMapping;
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
    public ResponseEntity<?> firmaDigital() throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException{

        Map<String, Object> response = new HashMap<>();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setAccept(Arrays.asList(MediaType.APPLICATION_PDF, MediaType.APPLICATION_OCTET_STREAM));
        HttpEntity entity = new HttpEntity<>(headers);
        
        Integer id = 804085;
        Integer idSubsidio = 90427;
        
        String request = urlSuppv + "ticketSubsidio/" + id + "/" + idSubsidio;
        
        String urlFirmar = "https://127.0.0.1:9000/api/token/firmar_pdf";
        
        RestTemplate restTemplate = restTemplateNoSSL();    
        try {           
            ResponseEntity result = restTemplate.exchange(request, HttpMethod.GET, entity, byte[].class);
            byte[] content = (byte[]) result.getBody();
            
            //Files.write(Paths.get("/home/ariel/123.pdf"), content, StandardOpenOption.CREATE );
            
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
            
    @PostMapping("/firmaDigital/test")
    public ResponseEntity<?> firmaDigitalTest() throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
                        
        RestTemplate restTemplate = restTemplateNoSSL();        
        
        ////////////////////
        Map<String, Object> response = new HashMap<>();
        try {
            String url = "https://localhost:9000/api/token/firmar_pdf";
            
            Map<String, String> bodyParamMap = new HashMap<>();
            
            String pdf = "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";
            
            bodyParamMap.put("pin", "Zaq12wsx.");
            bodyParamMap.put("alias", "ADSIB");
            bodyParamMap.put("pdf", pdf);
                       
                    
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Object> requestEntity = new HttpEntity<>(bodyParamMap, headers);
            Object res = (restTemplate.exchange(url, HttpMethod.POST, requestEntity, Object.class)).getBody();
                                    
            response.put("codigo", 1);
            response.put("resultado", res);
        } catch (RestClientException e) {
            response.put("codigo", 0);
            response.put("resultado", e);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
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
    
    public RestTemplate restTemplateNoSSL () throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException{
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
