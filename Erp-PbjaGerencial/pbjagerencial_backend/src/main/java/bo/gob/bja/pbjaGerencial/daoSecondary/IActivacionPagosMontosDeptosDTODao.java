package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.GestionDeptosActivados;


public interface IActivacionPagosMontosDeptosDTODao  extends JpaRepository<GestionDeptosActivados, Integer> {
    
    @Query(value = "SELECT ROW_NUMBER() OVER(ORDER BY label ASC) AS id, a.label as departamento, a.Activado, \n"+ 
      " a.cobrado, a.Porcentaje, a.Activado-a.Cobrado PorCobrar ,  COALESCE (NULL, CAST(CONVERT(numeric(16, 2), (a.Activado-a.Cobrado)) * 100 / (a.Activado) AS numeric(16, 2)), 0) AS PorcentajePorCobrar \n"+
     " FROM [BJAEnlaceSintesis].[dbo].[vRankingDep] a where a.gestion=:gestion ORDER BY 4 desc ", nativeQuery = true)
	List<GestionDeptosActivados> listGestionDepto(Integer gestion);

}
