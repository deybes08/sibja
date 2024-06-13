package bo.gob.bja.observation.services;

import java.util.List;

import bo.gob.bja.observation.entitiesDtos.HolderDto;

public interface IHolderServices {

	public List<HolderDto> listObservationBeneficiaryHistoryIEC(String  ci);
}
