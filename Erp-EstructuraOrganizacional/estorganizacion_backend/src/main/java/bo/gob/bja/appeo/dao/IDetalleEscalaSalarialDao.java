package bo.gob.bja.appeo.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appeo.entities.DetalleEscalaSalarial;
import bo.gob.bja.appeo.entities.EscalaSalarial;

public interface IDetalleEscalaSalarialDao extends JpaRepository<DetalleEscalaSalarial, Long> {
    
    Page<DetalleEscalaSalarial> findByEscalaSalarialOrderByIdDetalleEscalaSalarialDesc(EscalaSalarial escalaSalarial, Pageable pageable); 

    @Query(value = "select * \n"
    +"from estructura_organizacional.detalle_escala_salarial as des \n"
    +"where id_escala_salarial=:idEscalaSalarial \n"
    +"and des.cantidad_item > \n"
    +"(select count(*) \n"
    +"from estructura_organizacional.organigrama_detalle \n" 
    +"join estructura_organizacional.detalle_escala_salarial using(id_detalle_escala_salarial) \n"
    +"where id_escala_salarial=:idEscalaSalarial \n"
    +"and detalle_escala_salarial.id_detalle_escala_salarial = des.id_detalle_escala_salarial and organigrama_detalle.estado_registro=true)", nativeQuery = true)
    List<DetalleEscalaSalarial> findByDetalleEscalaSalarialDisponible(Long idEscalaSalarial);
    
}
