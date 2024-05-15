package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Subsidio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface ISubsidioDao extends JpaRepository<Subsidio, Long> {

        @Query(value = "select s.*\n"
                        + "from subsidio.subsidio s join nucleo_bono.embarazo e on s.idinscripcion = e.id_inscripcion \n"
                        + "join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
                        + "where bc.idpersona = :idPersona and s.estado_registro and bc.estado_registro and estado_subsidio= 'ACTIVO'", nativeQuery = true)
        List<Subsidio> verificarSubsidiosActivos(Long idPersona);

        @Query(value = "select s.*\n"
                        + "from subsidio.subsidio s join nucleo_bono.embarazo e on s.idinscripcion = e.id_inscripcion \n"
                        + "join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
                        + "where bc.idpersona = :idPersona and bc.estado_registro and s.estado_registro and s.estado_subsidio<>'ACTIVO' and s.estado_subsidio<>'EN PROCESO' order by s.id_subsidio desc", nativeQuery = true)
        List<Subsidio> subsidiosAsignados(Long idPersona);

        @Query(value = "select s.* \n"
                        + "from subsidio.subsidio s  \n"
                        + "order by cast(numero_formulario_suppv as integer) desc\n"
                        + "limit 1", nativeQuery = true)
        Subsidio getNroUltimoFormulario();

        @Query(value = "select s.*\n"
                        + "from subsidio.subsidio s \n"
                        + "join nucleo_bono.embarazo e on e.id_inscripcion = s.idinscripcion  \n"
                        + "join nucleo_bono.inscripcion i on i.id_inscripcion = s.idinscripcion \n"
                        + "join nucleo_bono.beneficiario_condicion bc on bc.id_beneficiario_condicion = e.id_beneficiario_condicion \n"
                        + "where estado_subsidio = 'EN PROCESO' \n"
                        + "and bc.idpersona = :id ", nativeQuery = true)
        List<Subsidio> verificarSubsidioEnProceso(Long id);

        Subsidio findByIdSubsidioAndEstadoSubsidio(Long idSubsidio, String estadoSubsidio);

        @Query(value = "select *\n"
                        + "from subsidio.subsidio s \n"
                        + "where s.id_corresponsabilidad_migrado = :id and s.estado_registro", nativeQuery = true)
        List<Subsidio> findSubsidiosByCorresponsabilidad(Long id);

        @Modifying
        @Transactional
        @Query(value = "update subsidio.subsidio  set numero_formulario_suppv = :nroFormulario where id_subsidio = :idSubsidio ", nativeQuery = true)
        void updateNroFormularioSUPPV(String nroFormulario, Long idSubsidio);

        @Query(value = "select s.id_subsidio as idSuppv,np.idpersona ,np.nro_documento,e.numero_embarazo,s.numero_formulario_suppv from subsidio.subsidio s \n"
                        +
                        "left join nucleo_bono.embarazo e on s.idinscripcion = e.id_inscripcion \n" +
                        "left join nucleo_bono.beneficiario_condicion bc on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
                        +
                        "left join nucleo.persona np on bc.idpersona = np.idpersona \n" +
                        "left join subsidio.control_subsidio cs on s.id_subsidio = cs.idsubsidio \n" +
                        "left join subsidio.paquete_habilitado ph on cs.id_control_subsidio = ph.idcontrolsubsidio \n" +
                        "where np.idpersona = :idPersona and s.estado_subsidio in ('FINALIZADO','ACTIVO','EGRESO','GRADUADO') and ph.estado='ACTIVO' and ph.fecha_vigente >=current_date limit 1", nativeQuery = true)
        List<Object[]> findFormularioByIdPersona(Long idPersona);

}
