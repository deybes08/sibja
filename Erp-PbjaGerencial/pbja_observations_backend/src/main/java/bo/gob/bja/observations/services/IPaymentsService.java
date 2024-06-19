package bo.gob.bja.observations.services;

import java.util.List;

import bo.gob.bja.observations.entitiesDtos.DoublePaymentsDto;
import bo.gob.bja.observations.entitiesDtos.PaymentsDto;

public interface IPaymentsService {
	
	public List<PaymentsDto> listBeneficiaryPayments(String  ci);
	
	public List<DoublePaymentsDto> listDoubleBeneficiaryPayments(String  ci);
}
