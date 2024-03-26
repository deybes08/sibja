package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Persona;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface IPersonaDao extends IPersonaBaseDao<Persona> {

        @Query(value = "select p.*, 0 as clazz_, 0 as codigo_unico_migrado, false as defuncion, \n"
                        + "0 as id_beneficiario_migrado, 23 as id_pais, false as pioc, '' as tipo_migrado \n"
                        + "from subsidio.subsidio s \n"
                        + "join subsidio.asignacion_titular_suppv ats using(id_subsidio)\n"
                        + "join nucleo_bono.titular t using(id_titular)\n"
                        + "join nucleo.persona p on t.idpersona = p.idpersona \n"
                        + "where s.id_subsidio = :id and ats.estado_registro and s.estado_registro", nativeQuery = true)
        Persona getTitularSubsidio(Long id);

        @Query(value = "select p.*, 0 as clazz_\n"
                        + "from nucleo.persona p \n"
                        + "where p.idpersona = :id limit 1", nativeQuery = true)
        Persona findPersona(Long id);

        @Query(value = "select p.*,0 as clazz_\n" + 
                                "from nucleo.persona p\n" + 
                                "join nucleo_bono.beneficiario b using(idpersona)\n" + 
                                "join nucleo_bono.beneficiario_condicion bc using(idpersona)\n" + 
                                "join nucleo_bono.embarazo e using(id_beneficiario_condicion)\n" + 
                                "join subsidio.subsidio s on e.id_inscripcion = s.idinscripcion\n" + 
                                "join subsidio.control_subsidio cs on cs.idsubsidio = s.id_subsidio\n" + 
                                "join subsidio.paquete_habilitado ph on ph.idcontrolsubsidio = cs.id_control_subsidio\n" + 
                                "where p.nro_documento = :nroDocumento and type_class = 'BENEFICIARIO'\n" + 
                                "and ph.estado = 'ACTIVO'and s.estado_subsidio in('ACTIVO','GRADUADO','FINALIZADO','EGRESO')\n" + 
                                "and s.estado_registro and ph.estado = 'ACTIVO'and p.idpersona not in (\n" + 
                                "select ab.id_persona from subsidio.actividad_beneficiaria ab\n" + 
                                "inner join subsidio.actividad a on\n" + 
                                "a.id_actividad = ab.id_actividad\n" + 
                                "where ab.estado_registro and a.estado_actividad != 'ANULADO'and a.hasta >= current_date)\n" + 
                                "limit 1", nativeQuery = true)
        List<Persona> findBeneficiarioDisponible(String nroDocumento);
}
