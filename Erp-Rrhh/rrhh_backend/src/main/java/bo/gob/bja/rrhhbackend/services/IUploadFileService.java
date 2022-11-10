package bo.gob.bja.rrhhbackend.services;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

public interface IUploadFileService {
    
	public Resource cargar(String nombreFoto) throws MalformedURLException;
	public Resource cargarArchivo(String rutaArchivo) throws MalformedURLException;
	public String copiar(MultipartFile archivo) throws IOException;
	public String copiarArchivo(MultipartFile archivo) throws IOException;
	public boolean eliminar(String nombreFoto);
	public Path getPath(String nombreFoto);
	public boolean eliminarArchivos(String nombreFoto, String carpeta);

	public Resource cargarRecurso(String nombreArchivo, String carpeta) throws MalformedURLException;
}
