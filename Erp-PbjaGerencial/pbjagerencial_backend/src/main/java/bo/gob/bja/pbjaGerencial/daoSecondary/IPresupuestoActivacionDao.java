package bo.gob.bja.pbjaGerencial.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.PresupuestoActivacion;

public interface IPresupuestoActivacionDao  extends JpaRepository<PresupuestoActivacion, Integer> {
	
    @Query(value = "select pa.* \n"
    + "from BJACENTRAL.dbo.PresupuestoActivacion pa  \n"
    + "left join BJACENTRAL.dbo.Departamentos d on d.Id =pa.IdDepartamento \n"
    + "where coalesce(d.Codigo,null,'0') = :depto and year(GETDATE()) = pa.Gestion", nativeQuery = true)
    PresupuestoActivacion findbyPresupuestoDepartamento(String depto);
    
    @Query(value = "select pa.* \n"
    + "from BJACENTRAL.dbo.PresupuestoActivacion pa  \n"
    + "left join BJACENTRAL.dbo.Departamentos d on d.Id =pa.IdDepartamento \n"
    + "where coalesce(d.Codigo,null,'0') = :depto and pa.Gestion = :gestion", nativeQuery = true)
    PresupuestoActivacion findbyPresupuestoDepartamentoGestion(String depto, String gestion);
}
