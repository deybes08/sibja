package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Medico;

public interface IMedicoDao extends JpaRepository<Medico, Long>{
    
    @Query(value = "select Id, Nombres, PrimerApellido, SegundoApellido, TercerApellido, DocumentoIdentidad  \n"
    + "from Medicos \n"
    + "where EstadoRegistro <> 2", nativeQuery = true)
    List<Medico> listMedicosActivos();

    @Query(value = "select Id, Nombres, PrimerApellido, SegundoApellido, TercerApellido, DocumentoIdentidad  \n"
    + "from Medicos \n"
    + "where EstadoRegistro <> 2 \n"
    + "and Id = :IdMedico", nativeQuery = true)
    Medico medicoById(Long IdMedico);
    
    @Query(value = "select Id, Nombres, PrimerApellido, SegundoApellido, TercerApellido, DocumentoIdentidad \n"
    + "from Medicos ", nativeQuery = true)
    List<Medico> listMedicos();
}
