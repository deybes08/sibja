package bo.gob.bja.observations.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.gob.bja.observations.entitiesDtos.HolderDto;
import bo.gob.bja.observations.services.IHolderService;

@RestController
@RequestMapping("/api")
public class HolderRestCtrl {

	@Autowired
	private IHolderService holderService;
	
    @GetMapping("/holder/listObservationBeneficiaryHistoryIEC/{ci}")
    public List<HolderDto> listObservationBeneficiaryHistoryIEC(@PathVariable String ci){
        return holderService.listObservationBeneficiaryHistoryIEC(ci);
    }
	
}
