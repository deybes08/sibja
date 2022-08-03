package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Departamento;

public interface IDepartamentoDao extends JpaRepository<Departamento, Long>{
    
    @Query(value = "SELECT departamento.* \n"
    + "FROM nucleo.departamento \n" 
    + "WHERE descripcion like '%' || replace(?1, '*', '%') || '%' \n"   
    + "order by (descripcion)", nativeQuery = true)
    List<Departamento> findByDepartamentos(String buscarDepartamento);

    List<Departamento> findByEstadoTrue();
    
    @Query(value = "select d.*\n"
	+ "from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
	+ "where ud.idusuario = :idusuario", nativeQuery = true)
    List<Departamento> departamentosAsignados(Long idusuario);
    
    @Query(value = "select d.*\n"
	+ "from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
	+ "where ud.idusuario = :idusuario and base_trabajo = true", nativeQuery = true)
    Departamento departamentosBaseTrabajo(Long idusuario);
}
