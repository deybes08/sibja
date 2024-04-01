package bo.gob.bja.suppv.daoSecondary;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entitiesSecondary.UpdateSintesis;

public interface IUpdateSintesisDao extends JpaRepository<UpdateSintesis, Long> {

    @Modifying
    @Transactional
    @Query(value = "update \n"
            + "    BJACENTRAL.dbo.updateSintesis \n"
            + "set \n"
            + "    generado = 1 \n"
            + " where \n"
            + "    fecha_registro = convert(char(10), \n"
            + "    getdate(), \n"
            + "    103)", nativeQuery = true)
    void updateGenerate();

    @Query(value = "select \n"
            + "	* \n"
            + "from \n"
            + "	BJACENTRAL.dbo.updateSintesis us \n"
            + "where \n"
            + "	us.id_beneficiaria = :id \n"
            + "	and us.generado = 0 \n"
            + "	and us.fecha_registro = convert(char(10), getdate(), 103)", nativeQuery = true)
    List<UpdateSintesis> beneficiarioActualizados(Long id);
}
