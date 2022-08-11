package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.Beneficiario;
import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Paquete;
import bo.gob.bja.pbja.entities.PaqueteHabilitado;

public interface IPaqueteHabilitadoDao extends JpaRepository<PaqueteHabilitado, Long>{
    
    public List<Paquete> findByPaquete(Paquete paquete);

    public List<ControlSubsidio> findByControlSubsidio(ControlSubsidio controlSubsidio);

    @Query(value = "select * \n"
    + "from subsidio.paquete_habilitado ph inner join subsidio.control_subsidio cs \n"
    + "on ph.idcontrolsubsidio = cs.id_control_subsidio inner join subsidio.subsidio s \n"
    + "on cs.idsubsidio = s.id_subsidio inner join nucleo_bono.embarazo e \n"
    + "on s.idinscripcion = e.id_inscripcion inner join nucleo_bono.beneficiario_condicion bc \n"
    + "on e.id_beneficiario_condicion = bc.id_beneficiario_condicion inner join nucleo_bono.beneficiario b \n"
    + "on bc.idpersona = b.idpersona \n"
    + "where bc.idpersona = :idBeneficiario", nativeQuery = true)
    public List<PaqueteHabilitado> devPaqueteHabilitado(Long idBeneficiario);
}
