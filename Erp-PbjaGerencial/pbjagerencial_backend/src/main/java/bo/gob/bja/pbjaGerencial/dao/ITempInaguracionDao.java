package bo.gob.bja.pbjaGerencial.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entities.TempInaguracion;

public interface ITempInaguracionDao extends JpaRepository<TempInaguracion, Long> {
    
    @Transactional
    @Modifying
    @Query(value = "update \n"
	+ "public.tmp_inaguracion \n"
    + "set \n"
	+ "estado = :estado \n"
    + "where \n"
	+ "id_tmp_temporal = :idTempInaguracion", nativeQuery = true)
    void actulaizaInaguracion(Boolean estado, Long idTempInaguracion);

    List<TempInaguracion> findByGestionAndEstadoTrue(String gestion);
}
