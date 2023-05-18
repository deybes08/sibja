package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Subsidio;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ISubsidioDao extends JpaRepository<Subsidio, Long> {

    @Query(
            value = "select s.*\n"
            + "from subsidio.subsidio s join nucleo_bono.embarazo e on s.idinscripcion = e.id_inscripcion \n"
            + "join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
            + "where bc.idpersona = :idPersona and s.estado and bc.estado and estado_subsidio= 'ACTIVO'",
            nativeQuery = true)
    List<Subsidio> verificarSubsidiosActivos(Long idPersona);

    @Query(
            value = "select s.*\n"
            + "from subsidio.subsidio s join nucleo_bono.embarazo e on s.idinscripcion = e.id_inscripcion \n"
            + "join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
            + "where bc.idpersona = :idPersona and s.estado and s.estado_subsidio<>'ACTIVO' and s.estado_subsidio<>'EN PROCESO' order by s.id_subsidio desc",
            nativeQuery = true)
    List<Subsidio> subsidiosAsignados(Long idPersona);

    @Query(
            value = "select s.* \n"
            + "from subsidio.subsidio s  \n"
            + "order by numero_formulario_suppv desc\n"
            + "limit 1",
            nativeQuery = true)
    Subsidio getNroUltimoFormulario();

}
