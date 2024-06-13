package bo.gob.bja.observation.services;

import java.util.List;

import bo.gob.bja.observation.entitiesDtos.DoublePaymentsDto;
import bo.gob.bja.observation.entitiesDtos.PaymentsDto;

public interface IPaymentsService {
	
	public List<PaymentsDto> listBeneficiaryPayments(String  ci);
	
	public List<DoublePaymentsDto> listDoubleBeneficiaryPayments(String  ci);
}
