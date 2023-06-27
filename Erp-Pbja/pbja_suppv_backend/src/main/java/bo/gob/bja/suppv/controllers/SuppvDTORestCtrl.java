package bo.gob.bja.suppv.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.suppv.configuration.Functions;
import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entitiesDtos.BeneficiarioSuppvDTO;
import bo.gob.bja.suppv.entitiesDtos.GestionSuppvDTO;
import bo.gob.bja.suppv.services.ISubsidioService;
import bo.gob.bja.suppv.services.ISuppvDTOService;

@RestController
@RequestMapping("/api")
public class SuppvDTORestCtrl {
	
    @Autowired
    private ISuppvDTOService suppvDTOService;
    
    @Autowired
    private ISubsidioService subsidioService;

    @GetMapping("/suppvDTO/gestionSuppv")
    public List<GestionSuppvDTO> gestionSuppv(){
        return gestionSuppvDTOService.getAllGestionSuppv();
    }
    
    @GetMapping("/suppvDTO/beneficiariosSuppv")
    public Object beneficiariosSuppv(){
    	
        Object response =  "{\n"
        		+ "    \"content\":[\n"
        		+ "      {\"id\":78945136,\"nombreCompleto\":\"Juliana zandoval galarza\",\"documentoIdentidad\":\"7245368\",\"nroEmbarazos\":2,\"nroFormularios\":\"25454\",\"idCentroSalud\":748,\n"
        		+ "       \"formularios\":[{\"nroFormulario\":25454,\"nroEmbarazo\":2, \"fum\": \"2021-09-18\", \"establecimiento\": \"C.S. Rumi Campana\", \"medico\": \"JuanNoza\",\n"
        		+ "                       \"detalleFormulario\":\n"
        		+ "                           [{\"nroFormulario\":25454, \"beneficiaria\": \"BJA\", \"embarazo\":2, \"departamento\": \"Oruro\", \"municipio\": \"Cercado\", \"paq1\":\"2022-01-19\", \"paq2\":\"2022-02-20\", \"paq3\":\"\", \"paq4\":\"\",\"trasferido\":\"No\",\"saneado\":\"No\", \"establecimiento\":\"San Joaquin\", \"medico\":\"Jose Quispe\"},\n"
        		+ "                            {\"nroFormulario\":25454, \"beneficiaria\": \"BJA\", \"embarazo\":2, \"departamento\": \"Oruro\", \"municipio\": \"Cercado\", \"paq1\":\"\", \"paq2\":\"\", \"paq3\":\"2022-03-21\", \"paq4\":\"2022-04-22\",\"trasferido\":\"No\",\"saneado\":\"No\", \"establecimiento\":\"San Joaquin\", \"medico\":\"Jose Quispe\"}\n"
        		+ "                           ]\n"
        		+ "                      }\n"
        		+ "                     ]\n"
        		+ "      },\n"
        		+ "      {\"id\":45678941,\"nombreCompleto\":\"Maria Choque Quispe\",\"documentoIdentidad\":\"6254125\",\"nroEmbarazos\":2,\"nroFormularios\":\"55241 - 895955 - 949957\",\"idCentroSalud\":748,\n"
        		+ "        \"formularios\":[{\"nroFormulario\":55241,\"nroEmbarazo\":5, \"fum\": \"2019-08-18\", \"establecimiento\": \"C.S.Rafael Pabon\", \"medico\": \"JosePerez\",\n"
        		+ "                        \"detalleFormulario\":\n"
        		+ "                        [{\"nroFormulario\":55241, \"beneficiaria\": \"BJA\", \"embarazo\":5, \"departamento\": \"La Paz\", \"municipio\": \"Alto Beni\", \"paq1\":\"2020-01-17\", \"paq2\":\"\", \"paq3\":\"\", \"paq4\":\"\",\"trasferido\":\"No\",\"saneado\":\"No\", \"establecimientoPaq1\":\"San Joaquin\", \"medicoPaq1\":\"Jose Quispe\",\"establecimientoPaq2\":\"\", \"medicoPaq2\":\"\", \"establecimientoPaq3\":\"\", \"medicoPaq3\":\"\", \"establecimientoPaq4\":\"\", \"medicoPaq4\":\"\"},\n"
        		+ "                        {\"nroFormulario\":55241, \"beneficiaria\": \"BJA\", \"embarazo\":5, \"departamento\": \"La Paz\", \"municipio\": \"Alto Beni\", \"paq1\":\"\", \"paq2\":\"2020-02-18\", \"paq3\":\"\", \"paq4\":\"\",\"trasferido\":\"No\",\"saneado\":\"No\", \"establecimientoPaq1\":\"\", \"medicoPaq1\":\"\",\"establecimientoPaq2\":\"San Joaquin\", \"medicoPaq2\":\"Marco Orellana\", \"establecimientoPaq3\":\"\", \"medicoPaq3\":\"\", \"establecimientoPaq4\":\"\", \"medicoPaq4\":\"\"},\n"
        		+ "                        {\"nroFormulario\":55241, \"beneficiaria\": \"BJA\", \"embarazo\":5, \"departamento\": \"La Paz\", \"municipio\": \"Alto Beni\", \"paq1\":\"\", \"paq2\":\"\", \"paq3\":\"2020-03-19\", \"paq4\":\"\",\"trasferido\":\"No\",\"saneado\":\"No\", \"establecimientoPaq1\":\"\", \"medicoPaq1\":\"\",\"establecimientoPaq2\":\"\", \"medicoPaq2\":\"\", \"establecimientoPaq3\":\"San Matias\", \"medicoPaq3\":\"Mario Cartagena\", \"establecimientoPaq4\":\"\", \"medicoPaq4\":\"\"},\n"
        		+ "                        {\"nroFormulario\":55241, \"beneficiaria\": \"BJA\", \"embarazo\":5, \"departamento\": \"La Paz\", \"municipio\": \"Alto Beni\", \"paq1\":\"\", \"paq2\":\"\", \"paq3\":\"\", \"paq4\":\"2020-04-10\",\"trasferido\":\"No\",\"saneado\":\"No\", \"establecimientoPaq1\":\"\", \"medicoPaq1\":\"\",\"establecimientoPaq2\":\"\", \"medicoPaq2\":\"\", \"establecimientoPaq3\":\"\", \"medicoPaq3\":\"\", \"establecimientoPaq4\":\"Santiago\", \"medicoPaq4\":\"Marco Yucra\"}\n"
        		+ "                        ]\n"
        		+ "                       },\n"
        		+ "                       {\"nroFormulario\":895955,\"nroEmbarazo\":6, \"fum\": \"2022-03-31\", \"establecimiento\": \"C.S.Rafael Pabon\", \"medico\": \"JosePerez\",\n"
        		+ "                        \"detalleFormulario\": []\n"
        		+ "                       }\n"
        		+ "                       ,\n"
        		+ "                       {\"nroFormulario\":949957,\"nroEmbarazo\":6, \"fum\": \"2022-03-31\", \"establecimiento\": \"C.S.San Pablo\", \"medico\": \"Federico\",\n"
        		+ "                        \"detalleFormulario\": []\n"
        		+ "                       }\n"
        		+ "                      ]\n"
        		+ "      },\n"
        		+ "      {\"id\":78949687,\"nombreCompleto\":\"Alexandra Martines helga\",\"documentoIdentidad\":\"63254\",\"nroEmbarazos\":1,\"nroFormularios\":\"54545\",\"idCentroSalud\":748},\n"
        		+ "      {\"id\":63524178,\"nombreCompleto\":\"Rosio Gonzales Soria\",\"documentoIdentidad\":\"965872\",\"nroEmbarazos\":1,\"nroFormularios\":\"56225\",\"idCentroSalud\":748},\n"
        		+ "      {\"id\":45678941,\"nombreCompleto\":\"Josefa Quispe\",\"documentoIdentidad\":\"78945\",\"nroEmbarazos\":2,\"nroFormularios\":\"9685 - 85635\",\"idCentroSalud\":749},\n"
        		+ "      {\"id\":78949687,\"nombreCompleto\":\"Yobana Aucasi Mendieta\",\"documentoIdentidad\":\"968524\",\"nroEmbarazos\":1,\"nroFormularios\":\"93352\",\"idCentroSalud\":749},\n"
        		+ "      {\"id\":63524178,\"nombreCompleto\":\"Daria  Gonzales Mendez\",\"documentoIdentidad\":\"635541\",\"nroEmbarazos\":1,\"nroFormularios\":\"45217\",\"idCentroSalud\":749}\n"
        		+ "    ],\n"
        		+ "    \"pageable\":{\"sort\":{\"sorted\":false,\"unsorted\":true,\"empty\":true},\"offset\":0,\"pageNumber\":0,\"pageSize\":10,\"paged\":true,\"unpaged\":false},\n"
        		+ "    \"last\":false,\"totalPages\":1,\"totalElements\":4,\"size\":10,\"number\":0,\"sort\":{\"sorted\":false,\"unsorted\":true,\"empty\":true},\"first\":true,\"numberOfElements\":10,\"empty\":false\n"
        		+ "  }";   
        return response;
    }
        
    @GetMapping("/suppvDTO/beneficiariosSuppvVerificados")
    public Object beneficiariosSuppvVerificados(){
    	
        Object response =  "[\n"
        		+ "    {\"nroFormulario\":55241,\"embarazo\":5, \"fum\": \"2019-09-10\", \"departamento\": \"La Paz\", \"municipio\": \"Alto Beni\", \"tipoArea\": \"Urbana\",\n"
        		+ "    \"detalleFormulario\":\n"
        		+ "    [{\"paquete\":\"Paq1\",\"fechaControl\":\"2020-01-17\", \"establecimiento\":\"San Joaquin\", \"medico\":\"Jose Quispe\", \"tipoCalculo\":\"Mensual\"},\n"
        		+ "    {\"paquete\":\"Paq2\",\"fechaControl\":\"2020-02-18\", \"establecimiento\":\"San Joaquin\", \"medico\":\"Alejandro Sanz\", \"tipoCalculo\":\"Mensual\"},\n"
        		+ "    {\"paquete\":\"Paq3\",\"fechaControl\":\"2020-03-19\", \"establecimiento\":\"San Ramon\", \"medico\":\"Hernan Melendres\", \"tipoCalculo\":\"Semanal\"},\n"
        		+ "    {\"paquete\":\"Paq4\",\"fechaControl\":\"2020-04-10\", \"establecimiento\":\"San Ramon\", \"medico\":\"Hernan Melendres\", \"tipoCalculo\":\"Semanal\"}\n"
        		+ "    ]\n"
        		+ "    }\n"
        		+ "  ]";   
        return response;
    }
    
    
	@PutMapping("/suppvDTO/updateFormularioSuppv/{idformulario}/{estado}")
	public ResponseEntity<?> update(@RequestBody Subsidio subsidio,@PathVariable Long idformulario, @PathVariable String estado) {	
		Map<String, Object> response = new HashMap<>();

		if (subsidio == null) {
			response.put("mensaje", "Error: los datos del subsidio no puede ser Nulos");
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		try {				
			suppvDTOService.updateFormularioSUPPV(idformulario, estado);
			subsidioService.updateNroFormularioSUPPV(subsidio.getNumeroFormularioSuppv() , subsidio.getIdSubsidio());
			
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
    
    
        
}
