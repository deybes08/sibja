package bo.gob.bja.observations.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.observations.entitiesSecondary.Payments;

public interface IPaymentsDao extends JpaRepository<Payments, Long>{

    @Query(value = "select [Codigo Transferencia] as codigoTransferencia, [Codigo Unico] as codigoUnico, [Codigo de Documento] as codigoDocumento, [Fecha de Nacimiento] as fechaNacimiento, \n"
    		+ "[Nombre completo beneficiario] as nombreCompleto, [codigo de beneficiario] as codigoBeneficiario, [Codigo de Observacion] as codigoObservacion, [Codigo de Control] as codigoControl,\n"
    		+ "[Fecha de Pago] as fechaPago, [Hora de Pago] as horaPago, [Monto] as monto, ep.entidadFinanciera, [Numero de transaccion] as numeroTransaccion , [Transacción] as transaccion, \n"
    		+ "coalesce(codben,null,'')  as codben, dev = BDRetornoSintesis.dbo.[fn_CY_SintesisObtieneBoletas]([Codigo Transferencia]) \n"
    		+ "from BDRetornoSintesis.dbo.BDBJAPagos  WITH (NOLOCK)  \n"
    		+ "inner join BDRetornoSintesis.dbo.EntidadPagadora ep on ep.CodEF = Entidad \n"
    		+ "where  [Codigo de Documento] = :ci \n"
    		+ "order by [Nombre completo beneficiario], [Codigo de Control], [Fecha de Pago]"  ,nativeQuery = true)
    List<Object[]> listBeneficiaryPayments(String  ci); 
    
    @Query(value = "select [Codigo Transferencia] as codigoTransferencia, [Codigo Unico] as codigoUnico, [Codigo de Documento] as codigoDocumento, [Fecha de Nacimiento] as fechaNacimiento, \n"
    		+ "[Nombre completo beneficiario] as nombreCompleto, [Codigo de Beneficiario] as codigoBeneficiario, [Codigo de Observacion] as codigoObservacion, [Codigo de Control] as codigoControl, \n"
    		+ "[Fecha de Pago] as fechaPago, [Hora de Pago] as horaPago, Monto as monto, ep.entidadFinanciera, [Numero de transaccion] as numeroTransaccion, [Transacción] as transaccion, \n"
    		+ "coalesce(codben,null,'')  as codben,  cast(Tipo_Validacion as varchar) as tipoValidacion, cast(F2_Isallavi1 as varchar) as f2Isallavi1, cast(F4_Devoluciones as varchar) as f4Devoluciones, \n"
    		+ "cast(F3_Sibja as varchar) as f3Sibja, idfamilia, cast(tipo_validacion_inicial as varchar) as tipoValidacionInicial  \n"
    		+ "from BDRetornoSintesis.dbo.R_PagosDobles \n"
    		+ "inner join BDRetornoSintesis.dbo.EntidadPagadora ep on ep.CodEF = Entidad \n"
    		+ "where [Codigo de Documento] = :ci \n"
    		+ "order by [Nombre completo beneficiario], [Codigo de Control], [Fecha de Pago]"  ,nativeQuery = true)
    List<Object[]> listDoubleBeneficiaryPayments(String  ci); 
	
}
