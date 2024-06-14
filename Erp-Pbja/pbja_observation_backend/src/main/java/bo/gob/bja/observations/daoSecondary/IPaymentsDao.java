package bo.gob.bja.observations.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.observations.entitiesSecondary.Payments;

public interface IPaymentsDao extends JpaRepository<Payments, Long>{

    @Query(value = "select [Codigo Transferencia] as codigoTransferencia, [Codigo Unico] as codigoUnico, [Codigo de Documento] as codigoDocumento, [Fecha de Nacimiento] as fechaNacimiento, \n"
    		+ "[Nombre completo beneficiario] as nombreCompleto, [codigo de beneficiario] as codigoBeneficiario, [Codigo de Observacion] as codigoObservacion, [Codigo de Control] as codigoControl,\n"
    		+ "[Fecha de Pago] as fechaPago, [Hora de Pago] as horaPago, [Monto] as monto, ep.entidadFinanciera, [Numero de transaccion] as numeroTransaccion , [Transacción] as transaccion, \n"
    		+ "codben, dev = BDRetornoSintesis.dbo.[fn_CY_SintesisObtieneBoletas]([Codigo Transferencia])\n"
    		+ "from BDRetornoSintesis.dbo.BDBJAPagos rpd WITH (NOLOCK)  \n"
    		+ "inner join BDRetornoSintesis.dbo.EntidadPagadora ep on ep.CodEF = rpd.Entidad\n"
    		+ "where  [Codigo de Documento] = :ci\n"
    		+ "order by rpd.[Nombre completo beneficiario], rpd.[Codigo de Control], rpd.[Fecha de Pago]"  ,nativeQuery = true)
    List<Object[]> listBeneficiaryPayments(String  ci); 
    
    @Query(value = "select [Codigo Transferencia] as codigoTransferencia, [Codigo Unico] as codigoUnico, [Codigo de Documento] as codigoDocumento, [Fecha de Nacimiento] as fechaNacimiento, \n"
    		+ "[Nombre completo beneficiario] as nombreCompleto, [Codigo de Beneficiario] as codigoBeneficiario, [Codigo de Observacion] as codigoObservacion, [Codigo de Control] as codigoControl, \n"
    		+ "[Fecha de Pago] as fechaPago, [Hora de Pago] as horaPago, Monto as monto, ep.entidadFinanciera, [Numero de transaccion] as numeroTransaccion,[Transacción] as transaccion,\n"
    		+ "codben, Tipo_Validacion as tipoValidacion, F2_Isallavi1 as f2Isallavi1, F4_Devoluciones as f4Devoluciones, F3_Sibja as f3Sibja, idfamilia, tipo_validacion_inicial as tipoValidacionInicial \n"
    		+ "from BDRetornoSintesis.dbo.R_PagosDobles  rpd\n"
    		+ "inner join BDRetornoSintesis.dbo.EntidadPagadora ep on ep.CodEF = rpd.Entidad\n"
    		+ "where [Codigo de Documento] = :ci\n"
    		+ "order by rpd.[Nombre completo beneficiario], rpd.[Codigo de Control], rpd.[Fecha de Pago]"  ,nativeQuery = true)
    List<Object[]> listDoubleBeneficiaryPayments(String  ci); 
	
}
