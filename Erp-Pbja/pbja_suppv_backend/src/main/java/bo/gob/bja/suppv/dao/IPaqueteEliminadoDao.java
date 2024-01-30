package bo.gob.bja.suppv.dao;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.PaqueteEliminado;

public interface IPaqueteEliminadoDao  extends JpaRepository<PaqueteEliminado, Long> {
	
    @Query(value = "select pe* "
            + "from subsidio.paquete_eliminado pe \n"
            + "where concat(pe.beneficiario_documento_identidad, pe.beneficiario_complemento) = :nroDocumento \n"
            + "and pe.beneficiario_fecha_nacimiento = :fechaNacimiento \n"
            + "order by pe.numero_paquete", nativeQuery = true)
	public List<PaqueteEliminado> getAllPaqueteEliminado(String nroDocumento, LocalDate fechaNacimiento);
}
