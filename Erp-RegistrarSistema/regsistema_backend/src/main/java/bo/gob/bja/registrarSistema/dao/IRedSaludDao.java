package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludDao extends JpaRepository<RedSalud, Long> {

        @Query(value = "select * \n"
                        + "from nucleo.red_salud \n"
                        + "where nombre_red_salud like concat('%', :descripcion, '%') \n"
                        + "and id_departamento = :idDepartamento \n"
                        + "order by codigo desc", countQuery = "select count(*) \n"
                                        + "from nucleo.red_salud \n"
                                        + "where nombre_red_salud like concat('%', :descripcion, '%') \n"
                                        + "and id_departamento = :idDepartamento", nativeQuery = true)
        Page<RedSalud> findByNombreRedSaludAndDepartamento(String descripcion,Long idDepartamento, Pageable pageable);

        @Query(value = "select red_salud.* \n"
                        + "from nucleo.red_salud \n"
                        + "where not exists (select asignacion_redsalud_centrosalud.* \n"
                        + "                from nucleo.asignacion_redsalud_centrosalud \n"
                        + "                where asignacion_redsalud_centrosalud.id_red_salud = red_salud.id_red_salud \n"
                        + "                and asignacion_redsalud_centrosalud.id_centro_salud = :idCentroSalud) \n"
                        + "and id_departamento = :idDepartamento", nativeQuery = true)
        List<RedSalud> findNoAsignados(Long idDepartamento, Long idCentroSalud);
        
        @Query(value = "select rs.* \n"
        		+ "from nucleo.red_salud rs\n"
        		+ "where rs.id_departamento = :idDepartamento and estado \n"
        		+ "order by id_red_salud  asc", nativeQuery = true)	
        List<RedSalud> findAllHealthRedAssignedDepartamento(Long idDepartamento);

}
