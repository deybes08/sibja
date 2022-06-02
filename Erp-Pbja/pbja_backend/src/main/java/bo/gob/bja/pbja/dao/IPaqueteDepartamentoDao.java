
package bo.gob.bja.pbja.dao;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;
import bo.gob.bja.pbja.entities.PaqueteDepartamento;
import org.springframework.data.jpa.repository.Query;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.Departamento;

public interface IPaqueteDepartamentoDao extends JpaRepository<PaqueteDepartamento, Long>{
    
    @Query(value = "SELECT paquete_departamento.*, 0 as clazz_ \n" 
    + "FROM subsidio.paquete_departamento \n" 
    + "WHERE idpaquete in \n" 
    + "(select id_paquete from subsidio.paquete \n"
    + "WHERE descripcion_paquete like '%' || replace(:descripcion, '*', '%') || '%') \n" 
    + "group by id_paquete_departamento \n"
    + "order by (id_paquete_departamento)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.paquete_departamento \n" 
    + "WHERE idpaquete in \n"  
    + "(select id_paquete from subsidio.paquete \n"
    + "WHERE descripcion_paquete like '%' || replace(:descripcion, '*', '%') || '%') \n" 
    + "group by id_paquete_departamento \n"
    + "order by (id_paquete_departamento)",nativeQuery = true)
    Page<PaqueteDepartamento> findPaqueteDepartamentos(String descripcion, Pageable pageable);

    List<PaqueteDepartamento> findByPaquete(Paquete paquete); 

    List<PaqueteDepartamento> findByDepartamentoIdDepartamento(Long idDepartamento); 
}
