package bo.gob.bja.bancarizacion.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import bo.gob.bja.bancarizacion.entitiesSecondary.ControlesBeneficiarioDTO;

public interface IControlesBeneficiarioDTODao  extends JpaRepository<ControlesBeneficiarioDTO, Long>{

    @Query(value = "WITH activados (codigoTransferencia, IdTitular, IdControl, CodigoControl, Monto, FechaSolicitud, IdActivacion)  AS \n"
    		+ " (\n"
    		+ "	select max(ab.codigoTransferencia) as codigoTransferencia, max(ab.IdTitular) as IdTitular, ab.IdControl, ab.CodigoControl, \n"
    		+ "	ab.Monto,max(a.FechaSolicitud) as FechaSolicitud, max(ab.IdActivacion) as IdActivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	inner join BJACENTRAL.dbo.ControlMadres cm on cm.Id = ab.IdControl \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = ab.IdActivacion \n"
    		+ "	where a.Tipo = 'Abono' and ab.tipo='madre' and ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000'\n"
    		+ "	and cm.EstadoRegistro != 2 and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	group by ab.IdControl, ab.CodigoControl, ab.Monto	\n"
    		+ "	union	\n"
    		+ "	select max(ab.codigoTransferencia) as codigoTransferencia, max(ab.IdTitular) as IdTitular, ab.IdControl, ab.CodigoControl, \n"
    		+ "	ab.Monto,max(a.FechaSolicitud) as FechaSolicitud, max(ab.IdActivacion) as IdActivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	inner join BJACENTRAL.dbo.ControlMenores cm on cm.Id = ab.IdControl \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = ab.IdActivacion \n"
    		+ "	where a.Tipo = 'Abono'  and ab.tipo='menor' and ab.TipoTitular='madre' and \n"
    		+ "	ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000'\n"
    		+ "	and cm.EstadoRegistro != 2 and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	group by ab.IdControl, ab.CodigoControl, ab.Monto	\n"
    		+ "	union	\n"
    		+ "	select max(ab.codigoTransferencia) as codigoTransferencia, max(ab.IdTitular) as IdTitular, ab.IdControl, ab.CodigoControl, \n"
    		+ "	ab.Monto,max(a.FechaSolicitud) as FechaSolicitud, max(ab.IdActivacion) as IdActivacion\n"
    		+ "	from BJAEnlaceSintesis.dbo.ActivacionBeneficios ab \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	inner join BJACENTRAL.dbo.ControlMenores cm on cm.Id = ab.IdControl \n"
    		+ "	inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = ab.IdActivacion \n"
    		+ "	where a.Tipo = 'Abono' and ab.tipo='menor' and ab.TipoTitular='tutor' and \n"
    		+ "	ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000'\n"
    		+ "	and cm.EstadoRegistro != 2 and ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad	\n"
    		+ "	group by ab.IdControl, ab.CodigoControl, ab.Monto\n"
    		+ "),\n"
    		+ "pagodos (codigoTransferencia, IdTitular, IdControl, CodigoControl, Monto, FechaPago, IdActivacion) as \n"
    		+ "	(\n"
    		+ "	select 	ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, convert(date,mta.FechaPago) as FechaPago, ab.IdActivacion \n"
    		+ "	from BDRetornoSintesis.dbo.MontosTotalesAbonados mta\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on mta.cuenta = cast(ati.CuentaBancaria as bigint)  and ati.IdActivacion=mta.IdActivacion\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	where  ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000' and\n"
    		+ "	ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular\n"
    		+ "		and activar = 'si' and IdActivacion = ab.IdActivacion )\n"
    		+ "	and isnull(ab.CodigoUnico,'') != ''\n"
    		+ "	and isnull(ab.CodigoBeneficiario,'') != ''	\n"
    		+ "	group by ab.codigoTransferencia, ab.IdTitular, ab.IdControl, ab.CodigoControl, ab.Monto, mta.FechaPago, ab.IdActivacion \n"
    		+ "	)\n"
    		+ "select act.codigoTransferencia, act.IdTitular, act.IdControl, act.CodigoControl, act.Monto, act.FechaSolicitud, pag.FechaPago, act.IdActivacion\n"
    		+ "from activados act\n"
    		+ "left join pagodos pag on act.codigoTransferencia = pag.codigoTransferencia\n"
    		+ "order by act.IdControl",nativeQuery = true)
    List<ControlesBeneficiarioDTO> findAllControlesActivadosPagadosAbono(Long idcorresponsabilidad);
}
