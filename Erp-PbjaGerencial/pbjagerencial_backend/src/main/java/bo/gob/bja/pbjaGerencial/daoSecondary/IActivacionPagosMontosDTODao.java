package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ActivacionPagosMontosDTO;

public interface IActivacionPagosMontosDTODao extends JpaRepository<ActivacionPagosMontosDTO, Integer>{

	@Query(value = "WITH pagosSintesis (gestion , montoPagado)  AS  \n"
			+ "(select  year(pago.[Fecha de Pago]) as gestion ,sum(pago.Monto) as monto \n"
			+ "	from BDRetornoSintesis..BDBJAPagos pago\n"
			+ "	where pago.[Fecha de Pago] between :fechaInicio and :fechaFin \n"
			+ "	group by year(pago.[Fecha de Pago])\n"
			+ "),\n"
			+ "pagoAbono (gestion, montoPagadoAbono)\n"
			+ "as (\n"
			+ "   select year(mta.FechaPago), sum(mta.Monto) \n"
			+ "   from BDRetornoSintesis..MontosTotalesAbonados mta\n"
			+ "   where convert(date, mta.FechaPago) between :fechaInicio and :fechaFin \n"
			+ "   group by year(mta.FechaPago)\n"
			+ "),"
			+ "activacionSintesis (gestion, montoActivado)  AS  \n"
			+ "(select  year(act.FechaMigracion) as gestion , sum(ab.Monto) as montoActivado\n"
			+ "	FROM  BJAEnlaceSintesis.dbo.[ActivacionBeneficios] ab \n"
			+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on at.IdTitular = ab.IdTitular and ab.IdActivacion=at.IdActivacion and at.activar = 'si'\n"
			+ "	inner join (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act \n"
			+ "	    where act.Gestion='2022') act on act.idactivacion=ab.idactivacion\n"
			+ "	where ab.activar='si' and ab.observacion='000'\n"
			+ "		  and isnull(ab.[CodigoUnico],'') != ''\n"
			+ "		  and isnull(ab.CodigoBeneficiario,'') != ''		\n"
			+ "		  and ab.CodigoTransferencia>0\n"
			+ "	      and act.FechaMigracion between :fechaInicio and :fechaFin \n"
			+ "	GROUP BY year(act.FechaMigracion)	\n"
			+ "),"
			+ "activacionabono (gestion, montoActivadoAbono) AS  \n"
			+ "(SELECT  year(act.FechaMigracion) as gestion , sum(ab.Monto) as montoActivadoAbono\n"
			+ "	FROM  BJAEnlaceSintesis.dbo.[ActivacionBeneficios] ab \n"
			+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares at on at.IdTitular = ab.IdTitular and ab.IdActivacion=at.IdActivacion and at.activar = 'si'\n"
			+ "	inner join (Select act.IdActivacion, act.FechaMigracion from BJAEnlaceSintesis..Activacion act \n"
			+ "	    where act.Gestion='2022' and tipo='Abono') act on act.idactivacion=ab.idactivacion\n"
			+ "	where ab.activar='si' and ab.observacion='000'\n"
			+ "		  and isnull(ab.[CodigoUnico],'') != ''\n"
			+ "		  and isnull(ab.CodigoBeneficiario,'') != ''		\n"
			+ "		  and ab.CodigoTransferencia>0\n"
			+ "	      and act.FechaMigracion between :fechaInicio and :fechaFin \n"
			+ "	GROUP BY year(act.FechaMigracion)	\n"
			+ ")"
			+ "Select ap.gestion, ap.montoActivado as totalActivado	, (ps.montoPagado + pa.montoPagadoAbono) as totalPagado,\n"
			+ "(aa.montoActivadoAbono - pa.montoPagadoAbono) as montoRevertidoAbono\n"
			+ "from activacionSintesis ap\n"
			+ "inner join pagosSintesis ps on ps.gestion=ap.gestion\n"
			+ "inner join pagoAbono pa on pa.gestion=ap.gestion\n"
			+ "inner join activacionabono aa on aa.gestion=ap.gestion\n"
			+ "group by ap.gestion, ap.montoActivado, ps.montoPagado, aa.montoActivadoAbono, pa.montoPagadoAbono ", nativeQuery = true)
	List<ActivacionPagosMontosDTO> listActivacionPagosMontos(Date fechaInicio, Date fechaFin);
}
