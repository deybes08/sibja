package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.ControlesObservadosDTO;

public interface IControlesObservadosDTODao extends JpaRepository<ControlesObservadosDTO, Long>{

    @Query(value = "select 	max(ab.codigoTransferencia) as codigoTransferencia, ab.IdTitular, ab.CodigoControl, ab.Monto,  max(ab.IdActivacion)  as IdActivacion, max(a.FechaSolicitud) as FechaSolicitud, max(obs.observacion) as observacion, max(obs.Descripcion) as Descripcion\n"
    		+ "	from BDRetornoSintesis.dbo.observacion obs\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionTitulares ati on obs.num_cuenta  = cast(ati.CuentaBancaria as bigint) and ati.IdActivacion=obs.IdActivacion\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.ActivacionBeneficios ab  on ab.CodigoUnico= ati.CodigoUnico and ati.IdTitular=ab.IdTitular and ab.IdActivacion=ati.IdActivacion\n"
    		+ "	inner join BJAEnlaceSintesis.dbo.Activacion a on a.IdActivacion = obs.IdActivacion \n"
    		+ "	where  ab.activar = 'SI' and ab.observacion = '000' and ati.activar = 'SI' and ati.observacion = '000' and\n"
    		+ "	ab.CodigoTransferencia > 0 and ab.IdCorresponsabilidad = :idcorresponsabilidad\n"
    		+ "	and exists(select 1 from BJAEnlaceSintesis..ActivacionTitulares where IdTitular = ab.IdTitular\n"
    		+ "		and activar = 'si' and IdActivacion = ab.IdActivacion )\n"
    		+ "	and isnull(ab.CodigoUnico,'') != ''\n"
    		+ "	and isnull(ab.CodigoBeneficiario,'') != ''	\n"
    		+ "	group by ab.IdTitular, ab.CodigoControl, ab.Monto" ,nativeQuery = true)
    List<ControlesObservadosDTO> findAllControlesObservadosAbono(Long idcorresponsabilidad);
}
