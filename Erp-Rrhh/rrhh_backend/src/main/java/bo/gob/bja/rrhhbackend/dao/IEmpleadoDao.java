package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Empleado;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

public interface IEmpleadoDao extends JpaRepository<Empleado, Long> {

    /**
     * **************************************
     * Cambio para paginacion ****************************************
     */
    @Query(value = "SELECT persona.*, empleado.*, 0 as clazz_ FROM  \n"
            + "nucleo.persona JOIN rrhh.empleado USING (idpersona) WHERE nombres like '%' || replace(?1, '*', '%')  || '%'    \n"
            + "or primer_apellido like '%' || replace(?1, '*', '%') || '%'  \n"
            + "or segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
            + "or extension like '%' || replace(?1, '*', '%') \n"
            + "order by (primer_apellido, segundo_apellido, nombres)", countQuery = "SELECT count(*) FROM  \n"
            + "nucleo.persona JOIN rrhh.empleado USING (idpersona) WHERE nombres like '%' || replace(?1, '*', '%')  || '%'    \n"
            + "or primer_apellido like '%' || replace(?1, '*', '%') || '%'  \n"
            + "or segundo_apellido like '%' || replace(?1, '*', '%') || '%' \n"
            + "or extension like '%' || replace(?1, '*', '%') \n"
            + "group by idpersona", nativeQuery = true)
    Page<Empleado> findEmpleado(String nombre, Pageable pageable);

    /**
     * *************************************
     * Fin cambio para paginacion **************************************
     */
    @Query(value = "SELECT count(*) FROM nucleo.persona WHERE persona.nro_documento=:nroDocumento", nativeQuery = true)
    Integer findByNroDocumento(String nroDocumento);

    @Query(value = "SELECT count(*) FROM nucleo.persona WHERE persona.nro_documento=:nroDocumento AND persona.complemento=:complemento", nativeQuery = true)
    Integer findByNroDocumentoAndComplemento(String nroDocumento, String complemento);

    @Query(value = "SELECT count(*) FROM nucleo.persona WHERE persona.id_tipo_documento!=1 OR persona.complemento!=''", nativeQuery = true)
    Integer findByIdTipoDocumento(Integer idTipoDocumento);

    @Query(value = "select * from  rrhh.f_generarCodigoMaximoMedico( :nroDocumento ) ", nativeQuery = true)
    Empleado codigoSiguienteEmpleadoMedico(String nroDocumento);
    
    @Query(value = "select * from  rrhh.f_generarCodigoMaximoAdministrativo( :nroDocumento ) ", nativeQuery = true)
    Empleado codigoSiguienteEmpleadoAdministrativo(String nroDocumento);
}
