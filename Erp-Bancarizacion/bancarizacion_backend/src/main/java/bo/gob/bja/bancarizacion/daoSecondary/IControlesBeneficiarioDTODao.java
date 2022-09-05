package bo.gob.bja.bancarizacion.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesBeneficiarioDTO;

public interface IControlesBeneficiarioDTODao  extends JpaRepository<ControlesBeneficiarioDTO, Long>{

    @Query(value = "select activacion.codigoTransferencia, activacion.IdTitular, activacion.IdControl, activacion.CodigoControl, a.FechaSolicitud as fecha, activacion.Monto  \n"
    		+ "from (\n"
    		+ "	select ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, ab.IdActivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on ati.IdTitular = ab.IdTitular and ab.IdActivacion = ati.IdActivacion  \n"
    		+ "	inner join BJACENTRAL.dbo.ControlMadres cm on cm.Id = ab.IdControl \n"
    		+ "	where ab.tipo='madre' and ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000'\n"
    		+ "	and cm.EstadoRegistro != 2 and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad	\n"
    		+ "	union	\n"
    		+ "	select ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, ab.IdActivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on ati.IdTitular = ab.IdTitular and ab.IdActivacion = ati.IdActivacion  \n"
    		+ "	inner join BJACENTRAL.dbo.ControlMenores cm on cm.Id = ab.IdControl \n"
    		+ "	where ab.tipo='menor' and ab.TipoTitular='madre' and \n"
    		+ "	ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000'\n"
    		+ "	and cm.EstadoRegistro != 2 	and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad	\n"
    		+ "	union	\n"
    		+ "	select ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, ab.IdActivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on ati.IdTitular = ab.IdTitular and ab.IdActivacion = ati.IdActivacion  \n"
    		+ "	inner join BJACENTRAL.dbo.ControlMenores cm on cm.Id = ab.IdControl \n"
    		+ "	where ab.tipo='menor' and ab.TipoTitular='tutor' and \n"
    		+ "	ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000'\n"
    		+ "	and cm.EstadoRegistro != 2 	and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad	\n"
    		+ ") activacion\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = activacion.IdActivacion \n"
    		+ "where activacion.IdActivacion in (SELECT IdActivacion from BJAEnlaceSintesis.dbo.Activacion where Tipo = 'Abono' ) \n"
    		+ "order by activacion.IdControl",nativeQuery = true)
    List<ControlesBeneficiarioDTO> findAllControlesActivadosAbono(Long idcorresponsabilidad);
    
    @Query(value = "select 	ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, convert(date,[FechaPago]) as Fecha, ab.Monto\n"
    		+ "from BDRetornoSintesis.dbo.MontosTotalesAbonados mta\n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on mta.cuenta =cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=mta.IdActivacion\n"
    		+ "inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico=ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "where  ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000' \n"
    		+ "	and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad \n"
    		+ "order by ab.IdCorresponsabilidad, ab.CodigoControl" ,nativeQuery = true)
    List<ControlesBeneficiarioDTO> findAllControlesPagadosAbono(Long idcorresponsabilidad);
}
