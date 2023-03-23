package bo.gob.bja.rrhhbackend.dao;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Administrativo;

public interface IAdministrativoDao extends JpaRepository<Administrativo, Long> {
    
    @Query(value = "select * from rrhh.f_buscador_administrativos(?1) ",
    countQuery =  "select count(*) from rrhh.f_buscador_administrativos(?1) ",
    nativeQuery = true)
    Page<Administrativo> findEmpleadoAdministrativo(String nombre, Pageable pageable);
}
