package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.EntregaPaquete;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IEntregaPaqueteDao extends JpaRepository<EntregaPaquete, Long> {

    @Query(value = "select * from subsidio.entrega_paquete where idpaquetehabilitado = :idPaqueteHabilitado and estado_registro ", nativeQuery = true)
    public EntregaPaquete findByIdPaqueteHabilitado(Long idPaqueteHabilitado);

    @Query(value = "select e.* \n"
            + "from subsidio.entrega_paquete e\n"
            + "join subsidio.paquete_habilitado ph on e.idpaquetehabilitado = ph.id_paquete_habilitado \n"
            + "where e.idpaquetehabilitado = :idPaqueteHabilitado and e.estado_registro\n"
            + "and ph.estado = 'ENTREGADO'; ", nativeQuery = true)
    public List<EntregaPaquete> verificarPaquete(Long idPaqueteHabilitado);

    @Query(value = "select e.*\n"
            + "from subsidio.entrega_paquete e\n"
            + "join subsidio.paquete_habilitado ph on e.idpaquetehabilitado = ph.id_paquete_habilitado \n"
            + "where e.idpaquetehabilitado = :idPaqueteHabilitado and e.estado_registro\n"
            + "and extract (day from (current_timestamp - e.fecha_creacion)) >0\n"
            + "and ph.estado = 'ENTREGADO'; ", nativeQuery = true)
    public List<EntregaPaquete> verificarTiempoEntregaPaquete(Long idPaqueteHabilitado);
}
