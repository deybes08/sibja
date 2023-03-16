package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.EntregaPaquete;

public interface IEntregaPaqueteDao extends JpaRepository<EntregaPaquete, Long>{
    
    @Query(value = "select ep.* \n"
            + "from subsidio.entrega_paquete ep \n"
            + "where ep.idpaquetehabilitado = :idPaqueteHabilitado"
            , nativeQuery = true)
    public EntregaPaquete findByPaqueteHabilitado(Long idPaqueteHabilitado);
}
