package bo.gob.bja.observations.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.observations.entitiesDtos.DoublePaymentsDto;
import bo.gob.bja.observations.entitiesDtos.PaymentsDto;
import bo.gob.bja.observations.services.IPaymentsService;

@RestController
@RequestMapping("/api")
public class PaymentsRestCtrl {
	
	@Autowired
	private IPaymentsService paymentsService ;
	
    @GetMapping("/payments/listObservationBeneficiaryHistoryIEC/{ci}")
    public List<PaymentsDto> listBeneficiaryPayments(@PathVariable String ci){
        return paymentsService.listBeneficiaryPayments(ci);
    }
    
    @GetMapping("/payments/listDoubleBeneficiaryPayments/{ci}")
    public List<DoublePaymentsDto> listDoubleBeneficiaryPayments(@PathVariable String ci){
        return paymentsService.listDoubleBeneficiaryPayments(ci);
    }    
    
}
