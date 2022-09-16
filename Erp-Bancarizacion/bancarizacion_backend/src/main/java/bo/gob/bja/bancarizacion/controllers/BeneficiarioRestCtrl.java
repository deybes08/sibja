package bo.gob.bja.bancarizacion.controllers;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import bo.gob.bja.bancarizacion.entities.Beneficiario;
import bo.gob.bja.bancarizacion.services.IBeneficiarioService;
import bo.gob.bja.bancarizacion.services.IPersonaService;

@RestController
@RequestMapping("/api")
public class BeneficiarioRestCtrl {

    @Autowired
    private IBeneficiarioService beneficiarioService;
    
    @Autowired
    private IPersonaService personaService;
    
    @Value("${ruta.archivos}")
    private String rutaarchivos;
    
    final static Logger logger = LoggerFactory.getLogger(BeneficiarioRestCtrl.class);

    @GetMapping("/beneficiario/findAllBeneficiarios/{page}/{busqueda}/{verificado}/{departamento}/{idusuario}")
    public Page<Beneficiario> findAllBeneficiarios(@PathVariable Integer page, @PathVariable String busqueda, @PathVariable Boolean verificado, @PathVariable String departamento,@PathVariable String idusuario){
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        return beneficiarioService.findAllBeneficiarios(PageRequest.of(page, 10),busqueda,verificado,departamento,Long.valueOf(idusuario));
    }
    
    @GetMapping("/beneficiario/findAllBeneficiariosObservados/{page}/{busqueda}")
    public Page<Beneficiario> findAllBeneficiariosObservados(@PathVariable Integer page, @PathVariable String busqueda){
        if(busqueda.isEmpty()){
        	busqueda="";
        }
        return beneficiarioService.findAllBeneficiariosObservados(PageRequest.of(page, 10),busqueda);
    } 
    
    @GetMapping("/beneficiario/CodigoUnico/{id}/{codigoUnico}")
	public ResponseEntity<?> show(@PathVariable Long id,@PathVariable Long codigoUnico) {

		Beneficiario Beneficiario = null;
		Map<String, Object> response = new HashMap<>();

		try {
			Beneficiario = beneficiarioService.findByIdAndCodigoUnico(id, codigoUnico);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (Beneficiario == null) {
			response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}
		response.put("Beneficiario", Beneficiario);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);
	}
    
        
    @GetMapping("/beneficiario/{id}")
	public ResponseEntity<?> show(@PathVariable Long id) {

		Beneficiario Beneficiario = null;
		Map<String, Object> response = new HashMap<>();

		try {
			Beneficiario = beneficiarioService.findById(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		if (Beneficiario == null) {
			response.put("mensaje", "El ID: ".concat(id.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<Beneficiario>(Beneficiario, HttpStatus.OK);
	}

	@PostMapping("/beneficiario")
	public ResponseEntity<?> create(@RequestBody Beneficiario beneficiario) {

		Beneficiario BeneficiarioNew = null;
		Map<String, Object> response = new HashMap<>();
		
		try {

			personaService.updatePersonaAbonoCuenta(beneficiario.getId(),beneficiario.getCodigoUnico(),"EP",beneficiario.getDepartamento());
			beneficiario.setNombreCompleto(beneficiario.getPrimerApellido().concat(" ").concat(beneficiario.getSegundoApellido()).concat(" ").concat(beneficiario.getTercerApellido())
					.concat(" ").concat(beneficiario.getPrimerNombre()).concat(" ").concat(beneficiario.getSegundoNombre()).concat(" ").concat(beneficiario.getTercerNombre()));
			
			beneficiario.setVerificado(Boolean.FALSE);
			BeneficiarioNew = beneficiarioService.save(beneficiario);

		} catch (DataAccessException e) {
			response.put("mensaje", "Error al realizar la consulta en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		response.put("mensaje", "Se ha creado correctamente en la Base de Datos");
		response.put("Beneficiario", BeneficiarioNew);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}

	@PutMapping("/beneficiario/{idbeneficiario}")
	public ResponseEntity<?> update(@RequestBody Beneficiario beneficiario, @PathVariable Long idbeneficiario) {

		Beneficiario BeneficiarioActual = beneficiarioService.findById(idbeneficiario);
		Beneficiario BeneficiarioUpdate = null;
		
		Map<String, Object> response = new HashMap<>();

		if (BeneficiarioActual == null) {
			response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idbeneficiario.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}

		try {	
			BeneficiarioActual.setCorreoElectronico(beneficiario.getCorreoElectronico()); 
			BeneficiarioActual.setCelular(beneficiario.getCelular());
			BeneficiarioActual.setCuentaBanco(beneficiario.getCuentaBanco());
			BeneficiarioActual.setCuentaBancoInformatico(beneficiario.getCuentaBancoInformatico());
			BeneficiarioActual.setCuentaBancoEstadistico(beneficiario.getCuentaBancoEstadistico());
			BeneficiarioActual.setVerificado(beneficiario.getVerificado());			
			BeneficiarioActual.setUsuarioInformatico(beneficiario.getUsuarioInformatico());
			BeneficiarioActual.setUsuarioEstadistico(beneficiario.getUsuarioEstadistico());
			BeneficiarioActual.setTipoCuenta(beneficiario.getTipoCuenta());
			BeneficiarioActual.setId(beneficiario.getId());
			BeneficiarioActual.setCodigoUnico(beneficiario.getCodigoUnico());	
			BeneficiarioActual.setUsuarioUpdate(beneficiario.getUsuarioUpdate());
			BeneficiarioActual.setObservado(beneficiario.getObservado());
			
			BeneficiarioActual.setSeguimientos(beneficiario.getSeguimientos());
			BeneficiarioUpdate = beneficiarioService.save(BeneficiarioActual);
						
			if(beneficiario.getUsuarioEstadistico() != null && beneficiario.getVerificado() == true ) {
				logger.info("ingreso a verificacion estadistico");
				personaService.updatePersonaAbonoCuenta(beneficiario.getId(), beneficiario.getCodigoUnico(),"SI",BeneficiarioActual.getDepartamento());
				personaService.updatePersonaDatosCuenta(beneficiario.getId(), beneficiario.getCodigoUnico(), beneficiario.getCuentaBancoEstadistico().toString(), 
				beneficiario.getCorreoElectronico(), beneficiario.getCelular().toString(), beneficiario.getTipoCuenta().toString(),LocalDate.now());
			}
			
			if(beneficiario.getUsuarioEstadistico() != null && beneficiario.getVerificado() == false && beneficiario.getObservado() == true) {
				logger.info("ingreso a observacion estadistico");
				personaService.updatePersonaAbonoCuenta(beneficiario.getId(), beneficiario.getCodigoUnico(),"OBS",BeneficiarioActual.getDepartamento());
				
			}
			
			if(beneficiario.getUsuarioEstadistico() != null && beneficiario.getVerificado() == false && beneficiario.getObservado() == false) {
				logger.info("ingreso a en proceso informatico");
				personaService.updatePersonaAbonoCuenta(beneficiario.getId(), beneficiario.getCodigoUnico(),"EP",BeneficiarioActual.getDepartamento());
				
			}
			
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("Beneficiario", BeneficiarioUpdate);
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
	
	
	@PutMapping("/beneficiario/documentos")
	public ResponseEntity<?> update(@RequestParam("extractobancario") MultipartFile extractobancario, @RequestParam("cartadesolicitud") MultipartFile cartadesolicitud,
			@RequestParam("idbeneficiario") Long idbeneficiario) {
		
		Beneficiario BeneficiarioActual = beneficiarioService.findById(idbeneficiario);
		Beneficiario BeneficiarioUpdate = null;
		Map<String, Object> response = new HashMap<>();
		
		if (BeneficiarioActual == null) {
			response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idbeneficiario.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}
		 
		if (!extractobancario.isEmpty()) {
			String nombreArchivoAnterior = BeneficiarioActual.getExtractoBancario();
			
			if (nombreArchivoAnterior != null && nombreArchivoAnterior.length() > 0) {
				Path rutaArchivoAnterior = Paths.get(rutaarchivos).resolve(nombreArchivoAnterior).toAbsolutePath();
				File archivoAnterior = rutaArchivoAnterior.toFile();
				if (archivoAnterior.exists() && archivoAnterior.canRead()) {
					archivoAnterior.delete();
				}
			}
			
			String extractobancarioruta = UUID.randomUUID().toString()+".jpg";
			Path rutaArchivo = Paths.get(rutaarchivos).resolve(extractobancarioruta).toAbsolutePath();
			
			try {
				//Files.copy(extractobancario.getInputStream(), rutaArchivo);
								
				BufferedImage imagen = ImageIO.read(extractobancario.getInputStream());					
				BufferedImage imagenRedimensionada = beneficiarioService.redimension(imagen, 1024, 768);
				ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo.toString()));
				
			} catch (IOException e) {
				response.put("mensaje", "Error al subir las imagenes");
				response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}	
			
			BeneficiarioActual.setExtractoBancario(extractobancarioruta);
		}		

		if (!cartadesolicitud.isEmpty()) {			
			String nombreArchivoAnterior1 = BeneficiarioActual.getCartaSolicitud();
						
			if (nombreArchivoAnterior1 != null && nombreArchivoAnterior1.length() > 0) {
				Path rutaArchivoAnterior1 = Paths.get(rutaarchivos).resolve(nombreArchivoAnterior1).toAbsolutePath();
				File archivoAnterior1 = rutaArchivoAnterior1.toFile();
				if (archivoAnterior1.exists() && archivoAnterior1.canRead()) {
					archivoAnterior1.delete();
				}
			}			
			
			String cartadesolicitudruta = UUID.randomUUID().toString()+".jpg";
			Path rutaArchivo1 = Paths.get(rutaarchivos).resolve(cartadesolicitudruta).toAbsolutePath();
			
			try {				
				//Files.copy(cartadesolicitud.getInputStream(), rutaArchivo1);	
				
				BufferedImage imagen = ImageIO.read(cartadesolicitud.getInputStream());				
				BufferedImage imagenRedimensionada = beneficiarioService.redimension(imagen, 1024, 768);
				ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo1.toString()));
			} catch (IOException e) {
				response.put("mensaje", "Error al cargar los archivos");
				response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
			BeneficiarioActual.setCartaSolicitud(cartadesolicitudruta);
		}
		
		try {	
			BeneficiarioUpdate = beneficiarioService.save(BeneficiarioActual);			
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("beneficiario", BeneficiarioUpdate);	
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
	
	@PutMapping("/beneficiario/documentosModEstadistico")
	public ResponseEntity<?> updatedocumentosModEstadistico(@RequestParam("extractobancario") MultipartFile extractobancario, @RequestParam("cartadesolicitud") MultipartFile cartadesolicitud,
			@RequestParam("idbeneficiario") Long idbeneficiario) {
		
		Beneficiario BeneficiarioActual = beneficiarioService.findById(idbeneficiario);
		Beneficiario BeneficiarioUpdate = null;
		Map<String, Object> response = new HashMap<>();
		
		if (BeneficiarioActual == null) {
			response.put("mensaje", "Error: no se pudo editar, el ID: ".concat(idbeneficiario.toString()).concat(" no existe en la Base de Datos"));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.NOT_FOUND);
		}
		 
		if (!extractobancario.isEmpty()) {
			
			String extractobancarioruta = UUID.randomUUID().toString()+".jpg";
			Path rutaArchivo = Paths.get(rutaarchivos).resolve(extractobancarioruta).toAbsolutePath();
			
			try {
				BufferedImage imagen = ImageIO.read(extractobancario.getInputStream());					
				BufferedImage imagenRedimensionada = beneficiarioService.redimension(imagen, 1024, 768);
				ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo.toString()));
				
			} catch (IOException e) {
				response.put("mensaje", "Error al subir las imagenes");
				response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}	
			
			BeneficiarioActual.setExtractoBancario(extractobancarioruta);
		}		

		if (!cartadesolicitud.isEmpty()) {			
			
			String cartadesolicitudruta = UUID.randomUUID().toString()+".jpg";
			Path rutaArchivo1 = Paths.get(rutaarchivos).resolve(cartadesolicitudruta).toAbsolutePath();
			
			try {				
				BufferedImage imagen = ImageIO.read(cartadesolicitud.getInputStream());				
				BufferedImage imagenRedimensionada = beneficiarioService.redimension(imagen, 1024, 768);
				ImageIO.write(imagenRedimensionada, "jpg", new File(rutaArchivo1.toString()));
			} catch (IOException e) {
				response.put("mensaje", "Error al cargar los archivos");
				response.put("error", e.getMessage().concat(": ").concat(e.getCause().getMessage()));
				return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
			BeneficiarioActual.setCartaSolicitud(cartadesolicitudruta);
		}
		
		try {	
			BeneficiarioUpdate = beneficiarioService.save(BeneficiarioActual);			
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al actualizar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
		response.put("mensaje", "Se ha actualizado correctamente en la Base de Datos");
		response.put("beneficiario", BeneficiarioUpdate);	
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.CREATED);
	}
	
	
	@DeleteMapping("/beneficiario/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		
		Beneficiario BeneficiarioActual = beneficiarioService.findById(id);
		Map<String, Object> response = new HashMap<>();
		try {
	        String extractoBancarioAnterior = BeneficiarioActual.getExtractoBancario();
	        String cartaSolicitudAnterior = BeneficiarioActual.getCartaSolicitud();
	        
	        if(extractoBancarioAnterior != null && extractoBancarioAnterior.length() > 0){
	            Path rutaArchivoAnterior = Paths.get(rutaarchivos).resolve(extractoBancarioAnterior).toAbsolutePath();  
	            File archivoAnterior = rutaArchivoAnterior.toFile();
	            if(archivoAnterior.exists() && archivoAnterior.canRead()){
	                archivoAnterior.delete();
	            }
	        }
	        
	        if(cartaSolicitudAnterior != null && cartaSolicitudAnterior.length() > 0){
	            Path rutaArchivoAnterior = Paths.get(rutaarchivos).resolve(cartaSolicitudAnterior).toAbsolutePath();  
	            File archivoAnterior = rutaArchivoAnterior.toFile();
	            if(archivoAnterior.exists() && archivoAnterior.canRead()){
	                archivoAnterior.delete();
	            }
	        }	        
	        
			beneficiarioService.delete(id);
		} catch (DataAccessException e) {
			response.put("mensaje", "Error al eliminar en la base de datos");
			response.put("error", e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
			return new ResponseEntity<Map<String, Object>>(response, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		response.put("mensaje", "Se ha eliminado correctamente en la Base de Datos");
		return new ResponseEntity<Map<String, Object>>(response, HttpStatus.OK);

	}
	
	@GetMapping({"/beneficiario/mostrararchivo/{nombreArchivo:.+}"})
    public ResponseEntity<Resource> verDocumentos(@PathVariable String nombreArchivo) {
        UrlResource urlResource= null;
        Path rutaArchivo = Paths.get(rutaarchivos , new String[0]).resolve(nombreArchivo).toAbsolutePath();
        Resource recurso = null;
        try {
            urlResource = new UrlResource(rutaArchivo.toUri());
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        if ( !urlResource.exists() && !urlResource.isReadable()) {
            throw new RuntimeException("Error no se pudo cargar la imagen: " + nombreArchivo);
        }
        HttpHeaders cabecera = new HttpHeaders();
        String extension = nombreArchivo.substring(nombreArchivo.length() - 3, nombreArchivo.length());
        if (extension.equals("pdf")) {
            cabecera.add("Content-Disposition", "inline; filename=\"" + urlResource.getFilename() + "\"");
            cabecera.add("Content-Type", "application/pdf");
        } else {
            cabecera.add("Content-Disposition", "attachment; filename=\"" + urlResource.getFilename() + "\"");
        }
        return new ResponseEntity(urlResource, (MultiValueMap) cabecera, HttpStatus.OK);
    }

    
}
