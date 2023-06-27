package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Empleado;

import java.util.List;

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

    @Query(value = "select \n"
            + "	concat(p.nombres, ' ', p.primer_apellido, ' ', p.segundo_apellido, ' ', p.tercer_apellido) as nombreCompleto, \n"
            + "	p.fecha_nacimiento, \n"
            + "	p.nro_documento, \n"
            + "	p.type_class as tipo_empleado, \n"
            + "	concat(i.descripcion, ' - ', uo.descripcion) as lugar, \n"
            + "	p.foto \n"
            + "from \n"
            + "	nucleo.persona p \n"
            + "inner join rrhh.empleado e on \n"
            + "	p.idpersona = e.idpersona \n"
            + "inner join rrhh.file_personal fp on \n"
            + "	fp.idpersona = e.idpersona \n"
            + "inner join rrhh.condicion_laboral cl on \n"
            + "	cl.id_file_personal = fp.id_file_personal \n"
            + "inner join estructura_organizacional.organigrama_detalle od on \n"
            + "	od.idorganigramadetalle = cl.idorganigramadetalle \n"
            + "inner join estructura_organizacional.unidad_organizacional uo  on \n"
            + "	uo.iduo = od.iduo \n"
            + "inner join rrhh.infraestructura i on \n"
            + "	i.id_infraestructura = uo.id_infraestructura \n"
            + "where \n"
            + "	cl.estado \n"
            + "	and \n"
            + "	extract (month from current_date) = extract(month from p.fecha_nacimiento) \n"
            + "	and  \n"
            + "	uo.id_infraestructura  = :idInfraestructura", nativeQuery = true)
    public List<Object[]> birtDayEmpleado(Long idInfraestructura);
}
