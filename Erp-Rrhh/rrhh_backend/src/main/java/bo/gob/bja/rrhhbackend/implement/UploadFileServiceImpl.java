package bo.gob.bja.rrhhbackend.implement;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import bo.gob.bja.rrhhbackend.services.IUploadFileService;

@Service
public class UploadFileServiceImpl implements IUploadFileService{
    
    private final Logger log = LoggerFactory.getLogger(UploadFileServiceImpl.class);
	
	private final static String DIRECTORIO_UPLOAD = "uploads";

	@Override
	public Resource cargar(String nombreFoto) throws MalformedURLException {
		
		Path rutaArchivo = getPath("../uploads/photo/"+nombreFoto);
		log.info(rutaArchivo.toString());
		
		Resource recurso = new UrlResource(rutaArchivo.toUri());
		
		if(!recurso.exists() && !recurso.isReadable()) {
			rutaArchivo = Paths.get("src/main/resources/static/image").resolve("user.png").toAbsolutePath();
			
			recurso = new UrlResource(rutaArchivo.toUri());
			
			log.error("Error no se pudo cargar la imagen: " + nombreFoto);
			
		}
		return recurso;
	}

	@Override
	public Resource cargarArchivo(String nombreArchivo) throws MalformedURLException {
		
		Path rutaArchivo = getPath("../uploads/archivos/"+nombreArchivo);
		log.info(rutaArchivo.toString());
		
		Resource recurso = new UrlResource(rutaArchivo.toUri());
		
		if(!recurso.exists() && !recurso.isReadable()) {
			//rutaArchivo = Paths.get("src/main/resources/static/image").resolve("user.png").toAbsolutePath();
			
			//recurso = new UrlResource(rutaArchivo.toUri());
			
			log.error("Error no se pudo cargar el archivo");
			
		}
		return recurso;
	}

	@Override
	public String copiar(MultipartFile archivo) throws IOException {
		
		String nombreArchivo = UUID.randomUUID().toString();// + "_" +  archivo.getOriginalFilename().replace(" ", "");
		
		Path rutaArchivo = getPath("../uploads/photo/"+nombreArchivo);
		log.info(rutaArchivo.toString());
		
		Files.copy(archivo.getInputStream(), rutaArchivo);
		
		return nombreArchivo;
	}

	@Override
	public String copiarArchivo(MultipartFile archivo) throws IOException {
		String nombreArchivo = UUID.randomUUID().toString();// + "_" +  archivo.getOriginalFilename().replace(" ", "");
		
		Path rutaArchivo = getPath("../uploads/archivos/"+ nombreArchivo);
		log.info(rutaArchivo.toString());		
		Files.copy(archivo.getInputStream(), rutaArchivo);
		return nombreArchivo;
	}

	@Override
	public boolean eliminar(String nombreFoto) {
		
		if(nombreFoto !=null && nombreFoto.length() >0) {
			Path rutaFotoAnterior = getPath("../uploads/photo/").resolve(nombreFoto);
			File archivoFotoAnterior = rutaFotoAnterior.toFile();
			if(archivoFotoAnterior.exists() && archivoFotoAnterior.canRead()) {
				archivoFotoAnterior.delete();
				return true;
			}
		}
		
		return false;
	}

	@Override
	public Path getPath(String nombreFoto) {
		return Paths.get(DIRECTORIO_UPLOAD).resolve(nombreFoto).toAbsolutePath();
    }

	@Override
	public boolean eliminarArchivos(String nombreFoto, String carpeta) {
		if(nombreFoto !=null && nombreFoto.length() >0) {
			Path rutaArchAnterior = getPath(carpeta + "/").resolve(nombreFoto);
			System.out.println("ruta-anterior" + rutaArchAnterior);
			File archivoAnterior = rutaArchAnterior.toFile();
			if(archivoAnterior.exists() && archivoAnterior.canRead()) {
				archivoAnterior.delete();
				return true;
			}
		}

		return false;
	}

	@Override
	public Resource cargarRecurso(String nombreArchivo, String carpeta) throws MalformedURLException {

		Path rutaArchivo = getPath(carpeta + "/").resolve(nombreArchivo);
		log.info(rutaArchivo.toString());
		System.out.println("rutaArchivo" + rutaArchivo);

		Resource recurso = new UrlResource(rutaArchivo.toUri());

		if(!recurso.exists() && !recurso.isReadable()) {
			rutaArchivo = Paths.get("src/main/resources/static/image").resolve("no-image.png").toAbsolutePath();

			recurso = new UrlResource(rutaArchivo.toUri());

			log.error("Error no se pudo cargar la imagen: " + nombreArchivo);

		}
		return recurso;
	}
}
