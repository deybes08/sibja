package bo.gob.bja.migrador.controllers;

import java.util.List;

import org.json.simple.parser.ParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.migrador.entities.Beneficiario;
import bo.gob.bja.migrador.entitiesDtos.BeneficiariosDtos;
import bo.gob.bja.migrador.entitiesDtos.DetalleFormularioSuppvDTO;
import bo.gob.bja.migrador.entitiesDtos.FormularioSuppvDTO;

@RestController
@RequestMapping("/api")
public class MigradorRestCtrl {
	   
    @Autowired
    private GestanteSuppvRestCtrl gestanteSuppvRestCtrl;
    
    @Autowired
    private SuppvDTORestCtrl suppvDTORestCtrl;
    
	private static final Logger log = LoggerFactory.getLogger(MigradorRestCtrl.class);
	
    @GetMapping("/iniciarMigracion")
	public Object  iniciar() throws ParseException {		
    	
		   log.warn("Iniciando proceso de Migracion");	   
		   BeneficiariosDtos datosBeneficiarios = new BeneficiariosDtos();
		try {
			
			log.warn("Realizando lectura de los beneficiarios a migrar");	   
			datosBeneficiarios = gestanteSuppvRestCtrl.buscaGestanteSuppvPostgres("7561946", "1984-08-07");			
			Beneficiario beneficiario = datosBeneficiarios.getBeneficiario().get(0);
			
			 log.warn("Obteniendo el detalle del formularion del beneficiario");
			 FormularioSuppvDTO formulario = new FormularioSuppvDTO();
			 List<DetalleFormularioSuppvDTO>   detalleformulario = suppvDTORestCtrl.findAllDetalleFormulariosSuppv("2023", beneficiario.getIdBeneficiarioMigrado());
			 log.warn("cargando al formulario de detalle suppv");
			 formulario.setDetalleFormulario(detalleformulario);
			 
			 
		} catch (DataAccessException e) {
			log.error("Errores Capturados", e.toString());
		} 
		   log.warn("repuesta capturada".concat("-").concat(datosBeneficiarios.getEdadCadena()));
		   return datosBeneficiarios;
	}
    
	
}
