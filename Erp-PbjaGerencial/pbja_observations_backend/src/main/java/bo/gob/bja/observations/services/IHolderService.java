package bo.gob.bja.observations.services;

import java.util.List;

import bo.gob.bja.observations.entitiesDtos.HolderDto;

public interface IHolderService{

	public List<HolderDto> listObservationBeneficiaryHistoryIEC(String  ci);
}
