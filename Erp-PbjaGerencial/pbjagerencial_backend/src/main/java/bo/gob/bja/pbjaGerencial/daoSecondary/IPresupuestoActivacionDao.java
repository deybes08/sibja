package bo.gob.bja.pbjaGerencial.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.PresupuestoActivacion;

public interface IPresupuestoActivacionDao  extends JpaRepository<PresupuestoActivacion, Integer> {
	
    @Query(value = "select * \n"
    + "from BJACENTRAL.dbo.PresupuestoActivacion pa  \n"
    + "where cast(pa.IdDepartamento as varchar) = :depto and year(GETDATE()) = pa.Gestion", nativeQuery = true)
    PresupuestoActivacion findbyPresupuestoDepartamento(String depto);
}
