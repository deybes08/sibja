package bo.gob.bja.observations.implement;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.observations.daoSecondary.IPaymentsDao;
import bo.gob.bja.observations.entitiesDtos.DoublePaymentsDto;
import bo.gob.bja.observations.entitiesDtos.PaymentsDto;
import bo.gob.bja.observations.services.IPaymentsService;

@Service
public class PaymentsServiceImpl implements IPaymentsService{

	@Autowired
	private IPaymentsDao paymentsDao;

	@Override
    @Transactional(readOnly = true)
	public List<PaymentsDto> listBeneficiaryPayments(String ci) {

		List<Object[]> listBeneficiaryPayments = paymentsDao.listBeneficiaryPayments(ci);
		List<PaymentsDto> paymentsDto = new ArrayList<PaymentsDto>();
		
		for(Object[] listPayments : listBeneficiaryPayments) {			
			PaymentsDto payment = new PaymentsDto();	
			
			payment.setCodigoTransferencia(Integer.parseInt(listPayments[0].toString()));        
			payment.setCodigoUnico(Integer.parseInt(listPayments[1].toString()));                
			payment.setCodigoDocumento(listPayments[2].toString());         
			payment.setFechaNacimiento(listPayments[3].toString());         
			payment.setNombreCompleto(listPayments[4].toString());
			payment.setCodigoBeneficiario(listPayments[5].toString());      
			payment.setCodigoObservacion(listPayments[6].toString());
			payment.setCodigoControl(listPayments[7].toString());           
			payment.setFechaPago(LocalDate.parse(listPayments[8].toString()));               
			payment.setHoraPago(LocalTime.parse(listPayments[9].toString()));                
			payment.setMonto(Integer.parseInt(listPayments[10].toString()));                       
			payment.setEntidadFinanciera(listPayments[11].toString());           
			payment.setNumeroTransaccion(Integer.parseInt(listPayments[12].toString()));       
			payment.setTransaccion(listPayments[13].toString());                 
			payment.setCodben(listPayments[14].toString());                      
			payment.setDev(listPayments[15].toString());         
			paymentsDto.add(payment);
		}
		return paymentsDto;		
	}

	@Override
    @Transactional(readOnly = true)
	public List<DoublePaymentsDto> listDoubleBeneficiaryPayments(String ci) {

		List<Object[]> listDoubleBeneficiaryPayments = paymentsDao.listDoubleBeneficiaryPayments(ci);
		List<DoublePaymentsDto> doublePaymentsDto = new ArrayList<DoublePaymentsDto>();
		
		for(Object[] listDoublePayments : listDoubleBeneficiaryPayments) {			
			DoublePaymentsDto doublePayment = new DoublePaymentsDto();	
			
		    doublePayment.setCodigoTransferencia(Integer.parseInt(listDoublePayments[0].toString()));  
		    doublePayment.setCodigoUnico(Integer.parseInt(listDoublePayments[1].toString()));          
		    doublePayment.setCodigoDocumento(listDoublePayments[2].toString());      
		    doublePayment.setFechaNacimiento(listDoublePayments[3].toString());      
		    doublePayment.setNombreCompleto(listDoublePayments[4].toString());       
		    doublePayment.setCodigoBeneficiario(listDoublePayments[5].toString());   
		    doublePayment.setCodigoObservacion(listDoublePayments[6].toString());    
		    doublePayment.setCodigoControl(listDoublePayments[7].toString());        
		    doublePayment.setFechaPago(LocalDate.parse(listDoublePayments[8].toString()));            
		    doublePayment.setHoraPago(LocalTime.parse(listDoublePayments[9].toString()));             
		    doublePayment.setMonto(Integer.parseInt(listDoublePayments[10].toString()));                
		    doublePayment.setEntidadFinanciera(listDoublePayments[11].toString());    
		   doublePayment.setNumeroTransaccion(Integer.parseInt(listDoublePayments[12].toString()));    
		    doublePayment.setTransaccion(listDoublePayments[13].toString());          
		    doublePayment.setCodben(listDoublePayments[14].toString());               
		    /*doublePayment.setTipoValidacion(listDoublePayments[15].toString());       
		    doublePayment.setF2Isallavi1(listDoublePayments[16].toString());          
		    doublePayment.setF4Devoluciones(listDoublePayments[17].toString());       
		    doublePayment.setF3Sibja(listDoublePayments[18].toString());              
		    doublePayment.setIdfamilia(Integer.parseInt(listDoublePayments[19].toString()));            
		    doublePayment.setTipoValidacionInicial(listDoublePayments[20].toString());			*/
			doublePaymentsDto.add(doublePayment);
		}
		return doublePaymentsDto;		
	}
	
	
}
