package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Embarazo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IEmbarazoDao extends JpaRepository<Embarazo, Long> {

    @Query(
            value = "select e.*\n"
            + "from nucleo_bono.embarazo e \n"
            + "join nucleo_bono.beneficiario_condicion bc using(id_beneficiario_condicion)\n"
            + "where bc.idpersona = :idPersona and e.estado_registro and bc.estado_registro",
            nativeQuery = true)
    List<Embarazo> findEmbarazoByIdPersona(Long idPersona);

    @Query(
            value = "select e.*, i.*\n"
            + "from nucleo_bono.embarazo e join nucleo_bono.inscripcion i using(id_inscripcion) \n"
            + "join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion \n"
            + "where s.id_subsidio = :id and i.estado_registro and s.estado_registro and e.estado_registro\n"
            + "limit 1",
            nativeQuery = true)
    Embarazo findEmbarazoByIdSubsidio(Long id);

    @Query(
            value = "select e.*, bc.*, i.* \n"
            + "from nucleo_bono.embarazo e\n"
            + "join nucleo_bono.beneficiario_condicion bc on e.id_beneficiario_condicion = bc.id_beneficiario_condicion \n"
            + "join subsidio.subsidio s on s.idinscripcion = e.id_inscripcion join nucleo_bono.inscripcion i on i.id_inscripcion = e.id_inscripcion \n"                    
            + "where e.numero_embarazo = :nroEmbarazo and bc.idpersona = :idPersona \n"
            + "and bc.estado_registro and s.estado_registro and e.estado_registro and i.estado_registro",
            nativeQuery = true)
    List<Embarazo> verificarNroEmbarazo(Long idPersona, Integer nroEmbarazo);
}
